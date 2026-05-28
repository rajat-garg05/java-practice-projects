import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int value = (int) (Math.random() * 100) + 1;
        int count = 0;

        System.out.println("I have generated a number between 1 and 100. Try to guess it!");

        while (true) {
            System.out.print("Enter guess: ");
            int guess = scanner.nextInt();
            count++;

            if (guess > value) {
                System.out.println("Too high! Try again.");
            } else if (guess < value) {
                System.out.println("Too low! Try again.");
            } else {
                System.out.println("Congratulations! You guessed the number in " + count + " tries!");
                break;
            }
        }

        scanner.close();
    }
}