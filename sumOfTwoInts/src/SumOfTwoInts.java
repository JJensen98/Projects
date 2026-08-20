// Jacob Jensen
// August 18,2026
// File Name SumOfTwoInts.java

import java.util.Scanner;



public class SumOfTwoInts
        {
            public static void main(){

            }
            //main() and our two methods go inside this code block. (scope)
            int num1 = 0;

            public static int getAnIntFromTheUser()
            {
                Scanner scanner = new Scanner(System.in);

                System.out.print("Enter an integer: ");
                int userInt = scanner.nextInt();

                return userInt;
            }

        }
        