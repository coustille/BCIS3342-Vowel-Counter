/*************************************************************
* VowelCounter.java 
* A class to count the number of vowels in a string
* John Young
* 
* Advanced Java Programming - BCIS 3342 - 021
* Unit 5 Assigment
* Due Date: February 23, 2025
*************************************************************/

public class VowelCounter {
  // Instance variable - array of int to store the count of each vowel
  // rows in the array represent lower case vowels, columns represent
  // upper case vowels - e.g. row 0, column 0 stores the count of a's
  private static int[][] vowelCounts = new int[5][2];;

  // **************************************************************
  // Check each character in the string and increment the count of
  // the corresponding vowel in the array. Returns the string.
  public static String proccessLine(String line) {
        for (int i = 0; i < line.length(); i++) {
            char c = line.charAt(i);
            // Check if character is a vowel and increment corresponding counter
            switch (c) {
                case 'a':
                    vowelCounts [0][0] ++;
                    break;
                case 'e':
                    vowelCounts [1][0] ++;
                    break;
                case 'i':
                    vowelCounts [2][0] ++;
                    break;
                case 'o':
                    vowelCounts [3][0] ++;
                    break;
                case 'u':
                    vowelCounts [4][0] ++;
                    break;
                case 'A':
                    vowelCounts [0][1] ++;
                    break;
                case 'E':
                    vowelCounts [1][1] ++;
                    break;
                case 'I':
                    vowelCounts [2][1] ++;
                    break;
                case 'O':
                    vowelCounts [3][1] ++;
                    break;
                case 'U':
                    vowelCounts [4][1] ++;
                    break;
            }
        }
        return line;
    }    // end of proccessLine method

    // **************************************************************
    // Print the count of each vowel in the array. 
    public static void printSummary(){
        System.out.println("Summary of vowel counts:");
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 2; j++) {
                switch (j) {
                    case 0:
                    {    // Prints the number of lower case vowels
                        switch (i) {
                            case 0:
                                System.out.print("Total for a: ");
                                break;
                            case 1:
                                System.out.print("Total for e: ");
                                break;
                            case 2:
                                System.out.print("Total for i: ");
                                break;
                            case 3:
                                System.out.print("Total for o: ");
                                break;
                            case 4:
                                System.out.print("Total for u: ");
                                break;
                        }
                        System.out.println(vowelCounts[i][j]);
                    }
                    break;
                    case 1:
                    {    // Prints the number of upper case vowels
                        switch (i) {
                            case 0:
                                System.out.print("Total for A: ");
                                break;
                            case 1:
                                System.out.print("Total for E: ");
                                break;
                            case 2:
                                System.out.print("Total for I: ");
                                break;
                            case 3:
                                System.out.print("Total for O: ");
                                break;
                            case 4:
                                System.out.print("Total for U: ");
                                break;
                            }
                        // Prints the count of the vowel
                        System.out.println(vowelCounts[i][j]);
                    }
                    break;
                }
            }
            // Prints the total number of vowels
            System.out.println("Total for combined: " + (vowelCounts[i][0]+vowelCounts[i][1]));
        }
    } // end of printSummary method
} // end of VowelCounter class