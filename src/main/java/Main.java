import java.util.ArrayList;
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

      List builtinsList = new ArrayList<>();

      builtinsList.add("exit");
      builtinsList.add("echo");
      builtinsList.add("type");

      Map typesMap = new HashMap<String, List>();
      typesMap.put("builtins", builtinsList);

      // System.out.println("Input: " + input);

      if (input.equals("exit")) {
        running = false;
      } else if (input.startsWith("echo ")) {
        System.out.println(input.substring(5));
      } else if (input.startsWith("type ")) {
        if (builtinsList.contains(input.substring(5))) {

          System.out.println(input.substring(5) + " is a shell builtin");
        } else {
          System.out.println(input.substring(5) + ": not found");
        }
      } else {
        System.out.println(input + ": command not found");
      }
    }
  }
}
