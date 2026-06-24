import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.Set;

public class Main {

  public static void main(final String[] args) throws Exception {

    Boolean running = true;

    final Scanner scanner = new Scanner(System.in);

    final CommandMetaData commandData = new CommandMetaData();

    // Map<String, List<String>> typesMap = new HashMap<>();
    //
    // typesMap.computeIfAbsent("builtins", k -> new ArrayList<>()).add("type");
    // typesMap.computeIfAbsent("builtins", k -> new ArrayList<>()).add("type");
    // typesMap.computeIfAbsent("builtins", k -> new ArrayList<>()).add("echo");

    get_builtins_for_terminal(commandData.getBuiltins());

    // for (final String command : commandData.getBuiltins()) {
    //   System.out.println("Command: " + command);
    // }
    //
    // commandData.setBuiltins(builtInsSet);

    // List<String> builtInsSet = typesMap.get("builtins");

    commandData.setPathSeparator(File.pathSeparator);

    commandData.setPathValues(
        Arrays.asList(System.getenv("PATH").split(commandData.getPathSeparator())));

    // INFO: List version instead of array version
    // List<String> list_of_path_values = List.of(System.getenv("PATH").split(pathSepartor));

    while (running) {

      System.out.print("$ ");

      // INFO: resetting input from user at start of each loop
      String userCommand = scanner.nextLine();

      // INFO: resetting substrings from user command input
      commandData.setCommandSubStrings(Arrays.asList(userCommand.split(" ")));

      if (commandData.getCommandSubStrings().size() > 1) {
        // INFO: setting or ressetting the first arg
        commandData.setFirstArg(returnArgAtIndex(0, commandData.getCommandSubStrings()));
        // INFO: setting or setting the second arg
        commandData.setSecondArg(returnArgAtIndex(1, commandData.getCommandSubStrings()));
        // INFO: setting or resetting the args after the command
        commandData.setArgsAfterCommand(returnArgsAfterCommand(commandData.getCommandSubStrings()));
      }

      // INFO: setting or resetting the first arg if only one arg command
      commandData.setFirstArg(returnArgAtIndex(0, commandData.getCommandSubStrings()));

      // INFO: resetting file exists boolean to false at start of each loop
      commandData.setFileExists(false);

      // INFO: resetting file is executable boolean to false at start of each loop
      commandData.setFileIsExecutable(false);

      // INFO: testing for exit command
      if (commandData.getFirstArg().equals("exit")) {

        // INFO: changing running state to false if exit command given
        scanner.close();
        running = false;

        // INFO: testing to for echo command
      } else if (commandData.getFirstArg().equalsIgnoreCase("echo")) {

        // INFO: printing out everything following the echo command if input starts with echo
        StringBuilder stringBuilder = new StringBuilder();
        returnArgsAfterCommand(commandData.getCommandSubStrings())
            .forEach(arg -> stringBuilder.append(arg + " "));

        System.out.println(stringBuilder);

        // testing if input string starts with 'type'
      } else if (commandData.getFirstArg().equalsIgnoreCase("type")) {
        if (commandData.getBuiltins().contains(commandData.getSecondArg())) {

          // System.out.println("I made it to the builtins! Weeeeeeeeeeeeeeeeeeee!");
          String builtinStatement = commandData.getSecondArg();
          returnArgsAfterCommand(commandData.getCommandSubStrings())
              .forEach(arg -> builtinStatement.concat(arg + " "));
          System.out.println(builtinStatement + " is a shell builtin");

        } else {

          // System.out.println("command sub string: " + commandSubStrings[1]);
          // System.out.println("path candidate: " + pathCandidate);

          // System.out.println("file exists: " + fileExists);
          // System.out.println("file is executable: " + fileExists);

          isExecutable(commandData, commandData.getSecondArg());

          if (commandData.isFileExists() && commandData.isFileIsExecutable()) {
            // INFO: command was found and is executeable
            System.out.println(
                commandData.getSecondArg() + " is " + commandData.getPathToCommand());
          } else {
            // INFO: command not executable or not found
            StringBuilder sb = new StringBuilder();
            returnArgsAfterCommand(commandData.getCommandSubStrings())
                .forEach(arg -> sb.append(arg));
            System.out.println(sb + ": not found");
          }
        }
      } else if (commandData.getFirstArg().equalsIgnoreCase("pwd")) {
        System.out.println(System.getProperty("user.dir"));
      } else if (commandData.getBuiltins().contains(commandData.getFirstArg())) {
        isExecutable(commandData, commandData.getFirstArg());
        if (commandData.isFileIsExecutable()) {
          // System.out.println("command was a builtin and executable: " +
          // commandData.getFirstArg());
          runExecutableProgram(commandData.getCommandSubStrings(), true);
        } else if (commandData.getFirstArg().equals("cd")) {
          runExecutableProgram(commandData.getCommandSubStrings(), true);
        }
      } else if (!commandData.getBuiltins().contains(commandData.getFirstArg())) {

        // System.out.println("builtins set doesn't contain command. testing if executable");
        // System.out.println(System.getenv().toString().formatted());

        isExecutable(commandData, commandData.getFirstArg());

        if (commandData.isFileIsExecutable()) {
          // System.out.println("command is executable: " + commandData.getFirstArg());
          runExecutableProgram(commandData.getCommandSubStrings(), false);
        } else {

          // INFO: first argument isn't a command [ type, exit, echo ] (for now). printing result
          System.out.println(commandData.getFirstArg() + ": command not found");
        }
      }
    }
  }

  public static String returnArgAtIndex(final int index, final List<String> commandList) {
    return commandList.get(index);
  }

  public static List<String> returnArgsAfterCommand(final List<String> commandList) {
    if (commandList.size() > 1) {
      return commandList.subList(1, commandList.size());
    }
    return commandList;
  }

  // method for testing whether file is executeable
  private static void isExecutable(final CommandMetaData commandInfo, final String commandString)
      throws IOException {
    for (final String pathValue : commandInfo.getPathValues()) {

      try {
        final Path pathCandidate = Path.of(pathValue, commandString);

        if (Files.isRegularFile(pathCandidate) && Files.isExecutable(pathCandidate)) {

          commandInfo.setFileExists(true);
          commandInfo.setFileIsExecutable(true);
          commandInfo.setPathToCommand(pathCandidate.toString());
          break;
        }
      } catch (final Exception e) {
        System.out.println("IoException thrown: " + e.getMessage());
      }
    }
  }

  private static void runExecutableProgram(
      final List<String> commandsFromInput, final boolean isBuiltin)
      throws IOException, InterruptedException {

    ProcessBuilder builder;
    if (isBuiltin) {
      try {
        StringBuilder sb = new StringBuilder();
        commandsFromInput.forEach(arg -> sb.append(arg + " "));
        String shellCommand = sb.toString().trim();

        // File startingDir = new File(System.getProperty("user.dir"));
        // String dir = startingDir.toString();
        // System.out.println("Starting dir: " + dir);
        if (commandsFromInput.getFirst().equals("pwd")) {
          System.out.println(System.getProperty("user.dir"));
        } else if (commandsFromInput.getFirst().equals("cd")) {
          System.out.println(System.getProperty("user.dir"));
        } else {
          builder = new ProcessBuilder(shellCommand);
          final Process process = builder.start();

          // System.out.println("Starting Directory: " + startingDir.toString().trim());
          // System.out.println("Builder equals: " + builder.toString());
          //
          // System.out.println("Process equals: " + process.info().toString());

          // final List<String> output = readOutput(process.getInputStream());

          BufferedReader reader = process.inputReader();
          List<String> lines = reader.readAllLines();

          for (final String line : lines) {
            System.out.println(line);
          }

          final int exit_code = process.waitFor();
          if (exit_code != 0) {
            System.err.println("Process exited with code: " + exit_code);
          }
        }

      } catch (Exception e) {
        System.out.println("Builtin command threw exception: " + e.getMessage());
      }

    } else {
      try {
        builder = new ProcessBuilder(commandsFromInput).inheritIO();

        Process process = builder.start();

        // System.out.println("Exit code: " + last.waitFor());
        final int exit_code = process.waitFor();

        if (exit_code != 0) {
          System.err.println("Process exited with code: " + exit_code);
        }
      } catch (Exception e) {
        System.out.println("Process threw exception: " + e.getMessage());
      }
    }
  }

  private static Set<String> get_builtins_for_terminal(final Set<String> built_ins_from_bash) {

    try {

      final ProcessBuilder proc_builder = new ProcessBuilder("bash", "-c", "compgen -b");
      final Process proc = proc_builder.start();
      final List<String> output = readOutput(proc.getInputStream());
      output.forEach(item -> built_ins_from_bash.add(item));

      // for (final String line : built_ins_from_bash) {
      //   System.out.println("Command: " + line);
      // }

      // INFO: alternative way to get output. iterates through the raw bufferread info line by line
      // and adds each line to the list of builtins.
      // BufferedReader reader = new BufferedReader(new InputStreamReader(proc.getInputStream()));
      // String line;
      // while ((line = reader.readLine()) != null) {
      //   built_ins_from_bash.add(line.trim());
      // }

      final int exit_code = proc.waitFor();
      if (exit_code != 0) {
        System.err.println("Bash Exited with error code: " + exit_code);
      }

      return built_ins_from_bash;

    } catch (final Exception e) {
      System.err.println("Could not fetch host builtins: " + e.getMessage());
      return built_ins_from_bash;
    }
  }

  private static List<String> readOutput(final InputStream inputStream) throws IOException {
    try (BufferedReader reader = new BufferedReader(new InputStreamReader(inputStream))) {
      return reader.lines().toList();
    }
  }
}
