import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

  public static class CommandMetadata {
    private boolean fileExists;
    private boolean fileIsExecutable;
    private String input;
    private String pathToCommand;

    CommandMetadata() {}

    CommandMetadata(String input, String pathToCommand) {
      this.fileExists = false;
      this.fileIsExecutable = false;
      this.input = input;
      this.pathToCommand = pathToCommand;
    }

    public boolean getFileExists() {
      return this.fileExists;
    }

    public void setFileExists(boolean exists) {
      this.fileExists = exists;
    }

    public boolean getFileIsExecutable() {
      return this.fileIsExecutable;
    }

    public void setFileIsExecutable(boolean executable) {
      this.fileIsExecutable = executable;
    }

    public String getInput() {
      return this.input;
    }

    public void setInput(String inputFromUser) {
      this.input = inputFromUser;
    }

    public String getPathToCommand() {
      return this.pathToCommand;
    }

    public void setPathToCommand(String path) {
      this.pathToCommand = path;
    }
  }

  public static void main(String[] args) throws Exception {

    Boolean running = true;

    Scanner scanner = new Scanner(System.in);

    CommandMetadata commandData = new CommandMetadata();

    List<String> builtinsList = List.of("exit", "echo", "type");

    Map<String, List<String>> typesMap = new HashMap();
    typesMap.put("builtins", builtinsList);

    String pathSepartor = File.pathSeparator;

    String[] separatedPathValues = System.getenv("PATH").split(pathSepartor);

    while (running) {

      System.out.print("$ ");

      String input = scanner.nextLine();
      commandData.setInput(input);
      commandData.setFileExists(false);
      commandData.setFileIsExecutable(false);

      String[] commandSubStrings = commandData.getInput().split(" ");
      // testing for exit command
      if (input.equals("exit")) {

        // changing running state to false if exit command given
        running = false;

        // testing to for echo command
      } else if (input.startsWith("echo ")) {

        // printing out everything following the echo command if input starts with echo
        System.out.println(input.substring(5));

        // testing if input string starts with 'type'
      } else if (input.startsWith("type ")) {
        if (typesMap.containsKey("builtins")) {

          List<String> builtInsList = typesMap.get("builtins");

          if (builtInsList.contains(commandSubStrings[1])) {

            // System.out.println("I made it to the builtins! Weeeeeeeeeeeeeeeeeeee!");
            System.out.println(input.substring(5) + " is a shell builtin");

          } else {

            // System.out.println("command sub string: " + commandSubStrings[1]);
            // System.out.println("path candidate: " + pathCandidate);

            // System.out.println("file exists: " + fileExists);
            // System.out.println("file is executable: " + fileExists);

            isExecutable(commandData, separatedPathValues, commandSubStrings[1]);

            if (commandData.getFileExists() && commandData.getFileIsExecutable()) {
              // INFO: command was found and is executeable
              System.out.println(commandSubStrings[1] + " is " + commandData.getPathToCommand());
            } else {
              // INFO: command not executable or not found
              System.out.println(input.substring(5) + ": not found");
            }
          }
        }
      } else if (commandSubStrings[0]) {

      } else {

        isExecutable(commandData, separatedPathValues, commandSubStrings[0]);

        if (commandData.getFileIsExecutable()) {

          ProcessBuilder process = new ProcessBuilder(commandSubStrings);

        } else {

          // INFO: first argument isn't a command [ type, exit, echo ] (for now). printing result
          System.out.println(commandSubStrings[0] + ": command not found");
        }
      }
    }
  }

  // method for testing whether file is executeable
  private static void isExecutable(
      CommandMetadata commandInfo, String[] pathValues, String commandString) {
    for (String pathValue : pathValues) {

      try {
        // System.out.println(commandSubStrings[1]);
        Path pathCandidate = Path.of(pathValue, commandString);

        if (Files.isRegularFile(pathCandidate) && Files.isExecutable(pathCandidate)) {

          commandInfo.setFileExists(true);
          commandInfo.setFileIsExecutable(true);
          // System.out.println("Path Candidate: " + pathCandidate.toString());
          commandInfo.setPathToCommand(pathCandidate.toString());
          break;
        }
      } catch (Exception e) {
        // TODO: handle exception
      }
    }
  }
}
