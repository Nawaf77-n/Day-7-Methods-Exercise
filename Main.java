import java.util.Scanner;

public class Main {
    public static void main(String[] args) {


        Scanner input = new Scanner(System.in);

        // 1-
        System.out.println("Enter three numbers to find the smallest: ");
        int num1 = input.nextInt();
        int num2 = input.nextInt();
        int num3 = input.nextInt();

        System.out.println("The smallest value is: " + com(num1, num2, num3));


        // 2-
        System.out.println("Enter a number to check if it's positive or not: ");
        int num_pos = input.nextInt();

        System.out.println(num_pos + " " + negative_or_not(num_pos));


        //3-
        System.out.println("1. A password must have at least 8 characters.");
        System.out.println("2. A password consists of only letters and digits.");
        System.out.println("3. A password must contain at least two digits");

        System.out.println("Input a password (You are agreeing to the above Terms and Conditions");
        input.nextLine();
        String password = input.nextLine();

        if (verify_password(password)) {
            System.out.println("Password is valid: " + password );
        }
        else {
            System.out.println("Invalid password");
        }






    }

    /*
    1 - Write a Java method to find the smallest number among three numbers.
Test Data:
Input the first number: 25
Input the Second number: 37
Input the third number: 29
Expected Output:
The smallest value is 25.0
     */

    public static int com (int num1, int num2, int num3) {
        if (num1 < num2 && num1 < num3) {
            return num1;
        } else if (num2 < num1 && num2 < num3) {
            return num2;
        } else  {
            return num3;
        }
    }


    /*
    2 - Write a Java method that check if the entered number is negative or
positive or zero.
     */

    public static String negative_or_not (int number) {
        if (number > 0) {
            return "Positive number";
        } else if (number == 0) {
            return "Number is 0";
        }
        else {
            return "Negative number";
        }
    }


    /*
        3 - Write a Java method to check whether a string is a valid password.
    Password rules:
    A password must have at least ten characters. A password consists of only letters and digits. A password must contain at least two digits.
    Expected Output:
    1. A password must have at least eight characters.
    2. A password consists of only letters and digits.
    3. A password must contain at least two digits
    Input a password (You are agreeing to the above Terms and Conditions.):
    abcd1234
    Password is valid: abcd1234
     */

    public static boolean verify_password (String password) {
        if (password.length() <= 8) {            //Password length
            return false;
    }
        int total_digits = 0;

        for (int i = 0; i <= password.length() -1; i++) {
            char check = password.charAt(i);

            if (!Character.isLetterOrDigit(check)) {        //Password contain a letter AND a number
                return false;
            }

            if (Character.isDigit(check)) {                 //Password contain more than two digits
                total_digits++;
            }

        }

        if (total_digits < 2) {
            return false;
        }
        return true;
    }

}