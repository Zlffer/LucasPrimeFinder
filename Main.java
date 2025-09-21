import java.util.Scanner;

// main class where we get from the user the number to which the calculations will be made
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int num;
        do {
            System.out.println("Enter a number (integer greater than 0): ");
            num = scanner.nextInt();
        } while (num <= 0);

        LucasNumbers.print(num);
        
        scanner.close();
    }
}

