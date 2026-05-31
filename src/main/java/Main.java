import java.util.Scanner;

public class Main {

  public static void main(String[] args) throws Exception {

    Boolean running = true;

    Scanner scanner = new Scanner(System.in);

    while (running) {
      System.out.print("$ ");

      String input = scanner.nextLine();

      // System.out.println("Input: " + input);

      switch (input) {
        case input.equals("exit"):
          running = false;
          break;

        default:
          System.out.println(input + ": command not found");
          break;
      }
    }
  }
}
