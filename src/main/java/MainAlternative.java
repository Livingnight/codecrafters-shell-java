import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Consumer;

public class MainAlternative {

  private static final Map<String, Consumer<List<String>>> BUILTINS = new HashMap<>();

  static {
    BUILTINS.put("exit", args -> System.exit(0));
    BUILTINS.put("pwd", args -> System.out.println(System.getProperty("user.dir")));
    BUILTINS.put("echo", args -> System.out.println(String.join(" ", args)));
    BUILTINS.put("type", args -> determineType(args.get(0), BUILTINS));
    BUILTINS.put("cd", args -> determineChangeDirectory(args));
  }

  private static final String determinePathIsExecutable(String command) {
    String separator = File.pathSeparator;
    List<String> pathValues = Arrays.asList(System.getenv("PATH").split(separator));
    if (pathValues != null) {
      for (String dir : pathValues) {
        Path candidate = Path.of(dir, command);
        if (Files.isRegularFile(candidate) && Files.isExecutable(candidate)) {
          return candidate.toAbsolutePath().toString();
        }
      }
    }
    return null;
  }

  private static void determineType(String command, Map<String, Consumer<List<String>>> builtins) {
    if (builtins.containsKey(command)) {
      System.out.println(command + " is a shell builtin");
    } else {
      String path = determinePathIsExecutable(command);
      if (path != null) {
        System.out.println(command + " is " + path);
      } else {

        System.out.println(command + ": not found");
      }
    }
  }

  private static void determineChangeDirectory(List<String> argList) {

    String currentDirectory = System.getProperty("user.dir");

    String pathSeparator = System.getProperty("file.separator");

    Path updatedPathCandidate = Path.of(argList.get(0));

    List<String> pathPartsOfUpdate =
        Arrays.stream(argList.get(0).split(pathSeparator))
            // .filter(isEmpty -> !isEmpty.isEmpty())
            .toList();

    Path finalWorkingPath = Path.of(currentDirectory);

    System.out.println(
        "Exists? "
            + Files.isDirectory(
                Path.of(currentDirectory).resolve(updatedPathCandidate).toAbsolutePath()));

    if (!pathPartsOfUpdate.getFirst().equals("")) {
      // INFO: Path is relative because the path candidate didn't start with a '/'

      for (String part : pathPartsOfUpdate) {
        if (part.equals("..")) {
          // finalWorkingPath = finalWorkingPath.resolve(currentlyNormalizingPath.getParent());
          finalWorkingPath = finalWorkingPath.resolve(finalWorkingPath.getParent());
          // currentlyNormalizingPath = finalWorkingPath;
          System.out.println(".. : " + finalWorkingPath);
        } else if (part.equals(".")) {
          // finalWorkingPath = currentlyNormalizingPath.resolve(part).normalize();
          finalWorkingPath = finalWorkingPath.resolve(part).normalize();
          System.out.println(". : " + finalWorkingPath);
        } else {
          finalWorkingPath = finalWorkingPath.resolve(part).normalize();
          // finalWorkingPath = currentlyNormalizingPath.resolve(part).normalize();
          System.out.println("text: " + finalWorkingPath);
        }
      }
      System.out.println("Final working path: " + finalWorkingPath.toAbsolutePath().toString());
      System.setProperty("user.dir", finalWorkingPath.toAbsolutePath().toString());

    } else {

      // INFO: Path is absolute because the path candidate started with a '/'
      System.setProperty("user.dir", finalWorkingPath.toAbsolutePath().toString());
      System.out.println("pwd: " + System.getProperty("user.dir"));
    }

    boolean dirCheck = Files.isDirectory(finalWorkingPath);
    if (dirCheck) {
      System.setProperty("user.dir", finalWorkingPath.toAbsolutePath().toString());
    } else {
      System.out.println("cd: " + updatedPathCandidate + ": No such file or directory");
    }
  }

  public static void main(final String[] args) throws Exception {
    Scanner scanner = new Scanner(System.in);
    while (true) {
      System.out.print("$ ");
      String userInput = scanner.nextLine();
      List<String> commandList = Arrays.asList(userInput.split(" "));

      String command = commandList.getFirst();
      if (BUILTINS.containsKey(command)) {
        List<String> cmdArgs =
            new ArrayList<>(
                commandList.size() > 1 ? commandList.subList(1, commandList.size()) : commandList);
        BUILTINS.get(command).accept(cmdArgs);
      } else {
        String pathToCommand = determinePathIsExecutable(command);
        if (pathToCommand != null) {
          ProcessBuilder procBuilder = new ProcessBuilder(commandList);
          procBuilder.inheritIO();
          Process proc = procBuilder.start();
          proc.waitFor();
        } else {
          System.out.println(command + ": command not found");
        }
      }

      // switch (BUILTINS.containsKey(command) && command) {
      //   case "exit":
      //     BUILTINS.get(command);
      //     break;
      //
      //   case "pwd":
      //     BUILTINS.get(command);
      //     System.out.println("pwd case prints but something is going on with the function... ");
      //     System.out.println("path to current dir: " + System.getProperty("user.dir"));
      //     break;
      //
      //   case "type":
      //     BUILTINS.get(command).accept(cmdArgs);
      //     break;
      //
      //   case "echo":
      //     BUILTINS.get(command).accept(cmdArgs);
      //     break;
      //
      //   default:
      //     System.out.println(command + ": command not found");
      //     break;
      // }
    }
  }
}
