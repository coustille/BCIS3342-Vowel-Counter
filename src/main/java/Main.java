/*************************************************************
* Main.java  - a driver for the VowelCounter class
* John Young
*  
* Advanced Java Programming - BCIS 3342 - 021
* Unit 5 Assigment
* Due Date: February 23, 2025
*************************************************************/
import java.util.Scanner;

public class Main {
  public static void main(String[] args) {
    Scanner stdIn = new Scanner(System.in);
    
    String userInput = "T"; // Initializing userInput to "T" to start the loop
    while (userInput != "") {
      System.out.println("Enter a line of text (or just press enter to quit): ");
      userInput = VowelCounter.proccessLine(stdIn.nextLine());
    }
    VowelCounter.printSummary();
    stdIn.close();
  } // end of main method
} // end of Main class