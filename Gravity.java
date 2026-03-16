import java.util.Scanner;

/**
 * Program Description
 * 1) Get a number of seconds the user wants distance calculated for.
 * 2) Calculate the distance traveled.
 * 3) Output the time and distance traveled for each of the seconds.
 * 
 * @author Jon Cesena
 * @version v1.0
 * @since 3/15/2026
 */

public class Gravity{
    //public constant for acceleration
    public static final double ACCELERATION = 9.8;
    
    public static void main (String[] args) {
        double distance;    //calculated distance traveled
        int numOfSecs;      //number of seconds to test
        Scanner keyboard = new Scanner(System.in);
        
        System.out.print("Please enter how many seconds to compute: ");
        numOfSecs = keyboard.nextInt();
        
        System.out.println("\nTime(secs)\tDistance(m)");
        System.out.println("==========\t===========");
        
        for(int i = 1; i <= numOfSecs; i++){
            distance = getDistance(i);
            System.out.printf("%d\t\t%.1f\n",i ,distance);
        }
    } //end main()
    
    /**
     * Method to compute distance based on number of seconds in Earth gravity.
     * @param secs numOfSecs passed in from main()
     * @return distance based on number of seconds
     */
    public static double getDistance(int secs){
        return 0.5*ACCELERATION*Math.pow(secs,2);
    }//end of getDistance()
    
}//end Gravity class