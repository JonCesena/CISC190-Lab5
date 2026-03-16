import java.util.Scanner;

/**
 * Program Description
 * 1) Get a number from a user.
 * 2) Test a number to so if prime.
 * 3) Run a do-while loop so user can input another number.
 * 
 * @author Jon Cesena
 * @version v1.0
 * @since 3/15/2026
 */
public class PrimeTest{
    public static void main (String[] args) {

        ////vars
        boolean isPrime;
        int number;           //original number to test
        String playAgain;     //string to test to calc another number

        do{ //get program working first and then incorporate do while to play again

            ////input
            System.out.print("Enter a whole number>2 (ie 19) to test if prime: ");
            Scanner keyboard = new Scanner(System.in);
            number = keyboard.nextInt();

            ////operations
            isPrime = testForPrime(number);
            if(isPrime)
                System.out.println(number + " is a prime number");
            else
                System.out.println(number + " is not a prime number");

            System.out.print("Enter yes to test another number, no to quit: ");
            playAgain = keyboard.next();    
        }while (playAgain.equalsIgnoreCase("yes"));
    }//end main

    /**
     * Method to test if number is prime.
     * @param inNumber number passed in from main()
     * @returns if isPrime
     */
    public static boolean testForPrime(int inNumber){
        int inNumberSqRt;   //gets input from user and takes square root
        inNumberSqRt = (int)Math.sqrt(inNumber);
        boolean isPrimeMeth = true;
        for (int i = 2; isPrimeMeth && i < inNumberSqRt; i++){
            if (inNumber % i == 0)
                isPrimeMeth = false;
        }
        return isPrimeMeth;
    }//end testForPrime
}//end Prime