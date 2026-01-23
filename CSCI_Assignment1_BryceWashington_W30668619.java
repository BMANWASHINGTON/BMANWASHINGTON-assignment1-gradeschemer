/******************************************************************************
Assignment 1 for CSCI 271-001 Spring 2026

Author:  Bryce Washington
Date:    January 22, 2026
Compiler: javac 21.0.9

Purpose: The purpose of this code is to read scores from a file as well as ask
for the input of the final exam grade. Once that data is recieved, it 
automatically gives you your average grade score.  


*******************************************************************************/

/*******************************************************************************************************************
I declare and confirm the following:

- I have not discussed this program code with anyone other than my instructor or the teaching assistants assigned to this course.
- I have not used programming code obtained from someone else.
- If any source code or documentation used in my program was obtained from other sources, like a text book or course notes, I have clearly inidicated that with a proper citation in the comments of my program.
- I have not designed this program in such a way as to defeat or interfere with the normal operation of the supplied grading code. 

<Bryce Washington>
<W30668619>

*******************************************************************************************************************/

import java.io.BufferedReader; // 
import java.io.FileReader; // Reads the file in general
import java.io.IOException; // Deals with handling errors
import java.util.Scanner; // Lets us know that we should skip the first line when reading a file

/****************************************************************************************
public static double avg(int[] scores): This function gets an array of scores and calculates
                                        the number of scores as well as the average. 
****************************************************************************************/
public class GradeSchemer {
    public static double avg(int[] scores) { // Calculate the average of an array of scores
        int sum = 0; // Sum of scores
        for (int s : scores) { // Counts the number of scores
            sum += s;
        }
        return sum / (double) scores.length; // Converts to decimal number
    }

/******************************************************************************************
public static double FinalGrade: This function takes the number of assignments, tests,
                                 midterm and ocmbines those grades. After that, they go by
                                 the if-else statements that follow. 
******************************************************************************************/    
    public static double FinalGrade(double A, double T, double M, double F) { // A = assignments, M = midterm, T = tests, F = final
        double E = (0.4 * F) + (0.2 * M) + (0.1 * T); // E = tests + midterm + final
        
        if (E < 60) { // If E < 60, the final grade stays the same.
            return E;
        }
        else if (E >= 60 && E < 80) { // If 60 
            return 0.4 * F + 0.2 * M + 0.1 * T + 0.3 * A;
        }
        else {
            double W = ((E - 60) / 20.0) * 0.3; // W = weight of assignments
            return (1-W) * E + W * A;
        }
    }

/********************************************************************************************
public static void main(String[] args): This is where the program reads whatever file you
                                        choose to input. You don't have to use the file
                                        or filename I chose, but that's how it would look.
********************************************************************************************/
    public static void main(String[] args) { // Where the function reads whatever file you input
        String csvFile = "assignment1_data.csv"; // Filename input (I put that name, but you put whatever name your file is"
        
        
        try (BufferedReader br = new BufferedReader(new FileReader(csvFile))) {
	    br.readLine(); // Skips first line in file

            Scanner scanner = new Scanner(System.in); //

            String line;
 
            while ((line = br.readLine()) != null) { // Reads file while skipping the first line
                String[] data = line.split(",");
                String student = data[0]; // Variable for student data
                
                int[] assignment = new int[7]; // 7 assignments & 7 tests
                int[] test = new int[7];
                
                for (int i = 0; i < 7; i++) { // Counts the number of assignments and tests
                    assignment[i] = Integer.parseInt(data[i+1]);
                    test[i] = Integer.parseInt(data[i+8]);
                }
                
                double mid = Double.parseDouble(data[15]); // Counts the midterm
                
                System.out.println("Final exam grade: "); // Asks for final exam grade
                double fExam = scanner.nextDouble();

                double A = avg(assignment); // Average function applies to these new variables
                double T = avg(test);
                
                double G = FinalGrade(A, T, mid, fExam);
                
                System.out.println("The final grade is: " + G); // Final output statment with average grade
            
            }
        }  
        
        catch (IOException e) { // Handles errors
            e.printStackTrace();
        }
    }
        
}
