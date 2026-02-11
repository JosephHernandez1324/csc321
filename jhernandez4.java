// Joseph Hernandez
/*
 *
 * CSC321
 * lab #3
 */

import java.util.Scanner;

public class jhernandez3
{
    public static void main(String[] args)
    {
        int x = 15;
        int i = 0;

	double dcompare = 10.5;
	char ccompare = 'b'; 

        System.out.println("Enter 1 for a saying");
        System.out.println("Enter 2 for a different saying");
        System.out.println("Enter 3 for an even more different saying");
        System.out.println("Enter 4 for a perplexing saying");
        System.out.print("User input: ");
        Scanner input = new Scanner(System.in);
        int userinput = input.nextInt();

        if (userinput == 1)
            System.out.println("I’m not lazy, I’m on energy-saving mode");
	else if (userinput == 2)
            System.out.println("I followed my heart… it led me to the fridge.");
	else if (userinput == 3)
            System.out.println("I don’t trip. I do random gravity checks");
	else if (userinput == 4)
            System.out.println("Common sense is like deodorant. The people who need it most never use it");
	else
            System.out.println("Please try again and enter a number 1 - 4");


    }

}
