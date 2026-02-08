import java.util.*;

public class Guess{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter your guess : ");
        int myGuess = scanner.nextInt();
        int magicNumber = (int) (Math.random() * 101);

        while (myGuess != magicNumber)
        {
            if (myGuess > magicNumber) System.out.println("Too high! ");
            else System.out.println("Too low! ");

            System.out.println("It's okay try again : ");
            myGuess = scanner.nextInt();
        }

        System.out.println("You found it! Yeeehaaa !!!");
    }
}
