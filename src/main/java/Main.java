import java.util.Scanner;

public class Main {

  public static void main(String[] args) throws Exception {

    Boolean running = true;

    Scanner scanner = new Scanner(System.in);

    while (running) {
      System.out.print("$ ");

      String input = scanner.nextLine();

      // System.out.println("Input: " + input);

      if (input.equals("exit")) {
        running = false;
        // System.out.println("Boolean running: " + running);
      } else {

        System.out.println(input + ": command not found");
      }
    }
  }
}
