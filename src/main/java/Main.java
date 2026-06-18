import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class Main {

  public static void main(String[] args) throws Exception {

    Boolean running = true;

    Scanner scanner = new Scanner(System.in);

    while (running) {
      System.out.print("$ ");

      String input = scanner.nextLine();

      List<String> builtinsList = List.of("exit", "echo", "type");

      Map<String, List<String>> typesMap = new HashMap();
      typesMap.put("builtins", builtinsList);

      // System.out.println(System.getenv("PATH"));

      String pathSepartor = File.pathSeparator;

      // System.out.println(pathSepartor);

      String[] separatedPathValues = System.getenv("PATH").split(pathSepartor);

      // for (String path : separatedPathValues) {
      //   System.out.println(path);
      // }

      String[] commandSubStrings = input.split(" ");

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
            boolean fileExists = false;

            // System.out.println("file exists: " + fileExists);
            boolean fileIsExecutable = false;
            // System.out.println("file is executable: " + fileExists);
            String pathToCommand = "";

            for (String pathValue : separatedPathValues) {

              try {
                // System.out.println(commandSubStrings[1]);
                Path pathCandidate = Path.of(pathValue, commandSubStrings[1]);

                if (Files.isRegularFile(pathCandidate) && Files.isExecutable(pathCandidate)) {

                  fileExists = true;
                  fileIsExecutable = true;
                  // System.out.println("Path Candidate: " + pathCandidate.toString());
                  pathToCommand = pathCandidate.toString();
                  break;
                }

              } catch (Exception e) {
                // TODO: handle exception
              }
            }
            if (fileExists && fileIsExecutable) {
              // System.out.println("Path To Command is : " + pathToCommand);
              System.out.println(commandSubStrings[1] + " is " + pathToCommand);
            } else {
              System.out.println(input.substring(5) + ": not found");
            }
          }
        }
      } else {

        // System.out.println(commandSubStrings[0]);
        System.out.println(commandSubStrings[0] + ": command not found");
      }
    }
  }
}
