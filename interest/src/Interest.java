// Jacob Jensen
// August 18, 2026
// Interest.java

public class Interest
{
    public static void main(String[] args)
    {
        /* Declare the variables */
        double principal;  // The value of the investment.
        double rate;     // The annual interest rate.
        double interest;  // Interest earned in one year.

        /* Do the computation */

        principal = 51000;
        rate = 2.750;
        interest = principal * rate;   //compute the interest.

        /* Output the results. */
        System.out.print("The interest earned is $");
        System.out.println(interest);
        System.out.print("The value of the investment after one year is $");
        System.out.println(principal);

    } // end of the main()
} // end of the class Interest