package Mastery;

import java.util.Scanner;

public class NumDigits
{
    public static int numDigits(int number)
    {
        // Base case: Numbers between -9 and 9 have one digit
        if (number >= -9 && number <= 9)
        {
            return 1;
        }
        // Recursive case: Divide the number by 10
        else
        {
            return 1 + numDigits(number / 10);
        }
    }

    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        System.out.println("The number of digits is: " + numDigits(number));

        input.close();
    }
}
