import java.util.Scanner;
import java.io.*;

/**
 * Program Description
 * 1) Reads values from a text input file.
 * 2) Names and creates output file.
 * 3) Determines number of each grade, lowest score, highest score, and average.
 * 4) Outputs determined values to file.
 * 
 * @author Jon Cesena
 * @version v1.0
 * @since 3/15/2026
 */

public class Grades{
    public static void main (String[] args) throws IOException{
        String inFile, outFile;
        inFile = getInFile();
        outFile = getOutFile();
        processFile(inFile, outFile);
    }//end main

    /**
     * Uses Scanner to get and return input file name
     * @return name of input file from Scanner
     */
    public static String getInFile(){
        File file;
        String fileName;
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the input file (ie input.txt): ");
        fileName = keyboard.nextLine();
        file = new File(fileName);
        while(!file.exists()){
            System.out.print("Enter the name of the input file (ie input.txt): ");
            fileName = keyboard.nextLine();
            file = new File(fileName);
        }
        return fileName;
    }//end getInFile()

    /**
     * Uses Scanner to get and return output file name
     * @return name of output file from Scanner
     */
    public static String getOutFile(){
        Scanner keyboard = new Scanner(System.in);
        System.out.print("Enter the name of the output file (ie output.txt): ");
        return keyboard.nextLine();
    }

    /**
     * Method Description
     * 1) Reads grade scores in input file
     * 2) Calculates min, max, and avg
     * 3) Calculates number of each grade
     * 4) Prints results to output file
     * 
     * @param inInFile the input file grades are read from
     * @param inOutFile the output file grades are written to
     */    
    public static void processFile(String inInFile, String inOutFile) throws IOException{

        ////vars section
        int number; //assign from Scanner input
        int As, Bs, Cs, Ds, Fs, min, max;   //var accumulators
        int total,count;    //var accumulators
        double avg;   
        int set = 1;    //for each line of grades let user know the set

        ////Scanner and PrintWriter streams section
        File file = new File(inInFile);
        Scanner inStream = new Scanner(file);
        PrintWriter outStream = new PrintWriter(inOutFile);

        while (inStream.hasNextLine()){
            As=Bs=Cs=Ds=Fs = 0; //since new line of scores to average
            avg = 0.0; //since new line of scores to average
            number = inStream.nextInt();
            min=max = number;
            total=count = 0;
            while (number != -1){
                if (number < min)
                    min = number;
                if (number > max)
                    max = number;
                count ++;
                total += number;
                avg = (double)total/count;  //calculates avg

                //if-else if section to set increment the proper letter grade accumulators
                if (number>=90)
                    As++;
                else if (number>=80)
                    Bs++;
                else if (number>=70)
                    Cs++;
                else if (number>=60)
                    Ds++;
                else
                    Fs++;
                number = inStream.nextInt();
            }//end inner while

            outStream.println("Set " + set + " of grades calculated");
            set++;
            if (count == 0)
                outStream.println("No grades to average\n");
            else{
                outStream.println("Number of As: " + As);
                outStream.println("Number of Bs: " + Bs);
                outStream.println("Number of Cs: " + Cs);
                outStream.println("Number of Ds: " + Ds);
                outStream.println("Number of Fs: " + Fs);
                outStream.println("The high score was: " + max);
                outStream.println("The low score was: " + min);
                outStream.printf("The avg score is: %.1f\n\n", avg);
            }//end else
        }//end outer while for each line
        System.out.println("Grade processing is completed");
        System.out.println("You can retrieve the output file at, " + inOutFile);
        inStream.close();
        outStream.close();
    }//end processFile()
}//end Grades class