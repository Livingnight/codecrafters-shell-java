import java.util.Scanner;

public class Main {

  public static void main(String[] args) throws Exception {

    Boolean running = true;

    Scanner scanner = new Scanner(System.in);

    while (running) {
      System.out.print("$ ");

      String input = scanner.nextLine();

      if (input == "exit") {
        running = false;
      } else {

        System.out.println(input + ": command not found");
      }
    }
  }
}
