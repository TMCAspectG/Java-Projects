import java.util.Scanner; // Imports the Scanner library

public class Temp_Converter { // The Class

    public static void main(String[] args) { // The Start of the Main Method
        try (Scanner sc = new Scanner(System.in)) { // The Scanner Code named "sc"

            boolean main = true; // Variable for the Main Menu loop

            while (main) { // The Main Menu loop
                System.out.println();
                System.out.println("=====Main Menu=====");
                System.out.println("");
                System.out.println("Pick a program to run: ");
                System.out.println("1. Temperature Converter");
                System.out.println("2. Calculator");
                System.out.println("");

                if (sc.hasNextInt()) { // If statement for checking if the input is an int
                    int choice = sc.nextInt();
                    sc.nextLine();

                    switch (choice) { // Switch statement for the input
                        case 1:
                            Temp_Convert(sc); // calls the Temp_Convert method and passes the Scanner
                            break;
                        case 2:
                            Calculator(sc); // calls the Calculator method and passes the Scannner
                            break;
                        default: // If the input is not 1 or 2, this block will run
                            System.out.println("1 and 2 lang po");
                            break;
                    }
                } else { // If the input is not an int, this block of code will run
                    System.out.println("Pumili kalang jan sa dalawa");
                    sc.next();
                    System.out.println("");
                }
            }
        }
    }

    static void Temp_Convert(Scanner sc) { // The start of the Temp_Conver method / body

        boolean run = false; // Variables for the loops
        boolean go = true;
        boolean num;

        System.out.println("================================");
        System.out.println("Welcome to my Temperature Converter Yey! ");
        System.out.println("================================");

        System.out.println("Convert between:");
        System.out.println("Celsius - Fahrenheit - Kelvin");

        while (go) {

            System.out.println("");
            System.out.println("Would you like to start the program? (Y/N):");
            System.out.println("");
            String yes = sc.nextLine(); // Waits for the user input

            if (yes.equalsIgnoreCase("Y")) {
                run = true;
                go = false;
            } else if (yes.equalsIgnoreCase("N")) {
                go = false;
            } else {
                System.out.println("Y/N Lang Po");
            }
        }
        while (run) { // The starting point of the loop

            System.out.println("-------------------------------");
            System.out.println("        Conversion Menu        ");
            System.out.println("-------------------------------");
            System.out.println("");

            System.out.println("C/F  -> Celsius to Fahrenheit");
            System.out.println("F/C  -> Fahrenheit to Celsius");
            System.out.println("C/K  -> Celsius to Kelvin");
            System.out.println("K/C  -> Kelvin to Celsius");
            System.out.println("F/K  -> Fahrenheit to Kelvin");
            System.out.println("K/F  -> Kelvin to Fahrenheit");
            System.out.println("");

            System.out.println("Choose your conversion: ");
            String choice = sc.nextLine(); // Waiting for user input

            // ! reverses the true/false result, while && checks that all conditions are
            // true if the value is false it will ignore the block of code
            if (!choice.equalsIgnoreCase("C/F") && // If the && deemed it False then this block of code gets ignored and
                                                   // proceeds as normal
                    !choice.equalsIgnoreCase("F/C") && // But if the && deemed it as True then it runs the block of code
                                                       // that is connected to it
                    !choice.equalsIgnoreCase("C/K") &&
                    !choice.equalsIgnoreCase("K/C") &&
                    !choice.equalsIgnoreCase("F/K") &&
                    !choice.equalsIgnoreCase("K/F")) {
                System.out.println("");
                System.out.println("Sabi ko pumili kalang jan"); // If input doesn't match any valid choice, all !
                                                                 // become true, so && allows the error message to run
                continue;
            }

            if (choice.equalsIgnoreCase("C/F") || // OR Operators making sure that the input is true
                    choice.equalsIgnoreCase("F/C") ||
                    choice.equalsIgnoreCase("C/K") ||
                    choice.equalsIgnoreCase("K/C") ||
                    choice.equalsIgnoreCase("F/K") ||
                    choice.equalsIgnoreCase("K/F")) {
                num = true;

                while (num) {

                    System.out.println("Enter Your Desired Temperature: ");
                    if (sc.hasNextDouble()) { // For checking if the input is a number
                        double temp = sc.nextDouble(); // The variable storing the number
                        System.out.println("");

                        if ((choice.equalsIgnoreCase("K/C") ||
                                choice.equalsIgnoreCase("K/F")) && temp < 0) {
                            System.out.println("");
                            System.out.println("Kelvin cannot be negative");
                            System.out.println("");
                            continue;
                        }

                        if (choice.equalsIgnoreCase("C/F")) { // If statement for checking if the input is C
                            double F = (temp * 9 / 5) + 32; // The formula for converting C/F
                            System.out.println("");
                            System.out.println("-------------------------------");
                            System.out.println("            RESULT");
                            System.out.println("-------------------------------");
                            System.out.println("Input: " + temp + "°C"); // Prints the Result
                            System.out.println("Result: " + F + "°F");
                            System.out.println("-------------------------------");
                            System.out.println("");
                            num = false;

                        } else if (choice.equalsIgnoreCase("F/C")) { // If statement for checking if the input is F
                            double C = (temp - 32) * 5 / 9; // The formula for converting F/C
                            System.out.println("");
                            System.out.println("-------------------------------");
                            System.out.println("            RESULT");
                            System.out.println("-------------------------------");
                            System.out.println("Input: " + temp + "°F"); // Prints the Result
                            System.out.println("Result: " + C + "°C");
                            System.out.println("-------------------------------");
                            System.out.println("");
                            num = false;
                        } else if (choice.equalsIgnoreCase("C/K")) {
                            double K = (temp + 273.15); // The formula for converting C/K
                            System.out.println("");
                            System.out.println("-------------------------------");
                            System.out.println("            RESULT");
                            System.out.println("-------------------------------");
                            System.out.println("Input: " + temp + "°C");
                            System.out.println("Result: " + K + "K");
                            System.out.println("-------------------------------");
                            System.out.println("");
                            num = false;
                        } else if (choice.equalsIgnoreCase("F/K")) {
                            double F = (temp - 32.0) * (5.0 / 9.0) + 273.15; // The formula for converting F/K
                            System.out.println("");
                            System.out.println("-------------------------------");
                            System.out.println("            RESULT");
                            System.out.println("-------------------------------");
                            System.out.println("Input: " + temp + "°F");
                            System.out.println("Result: " + F + "K");
                            System.out.println("-------------------------------");
                            System.out.println("");
                            num = false;
                        } else if (choice.equalsIgnoreCase("K/C")) {
                            double K = (temp - 273.15); // The formula for converting K/C
                            System.out.println("");
                            System.out.println("-------------------------------");
                            System.out.println("            RESULT");
                            System.out.println("-------------------------------");
                            System.out.println("Input: " + temp + "K");
                            System.out.println("Result: " + K + "°C");
                            System.out.println("-------------------------------");
                            System.out.println("");
                            num = false;
                        } else if (choice.equalsIgnoreCase("K/F")) {
                            double K = (temp - 273.15) * (9.0 / 5.0) + 32.0; // The formula for converting K/F
                            System.out.println("");
                            System.out.println("-------------------------------");
                            System.out.println("            RESULT");
                            System.out.println("-------------------------------");
                            System.out.println("Input: " + temp + "K");
                            System.out.println("Result: " + K + "°F");
                            System.out.println("-------------------------------");
                            System.out.println("");
                            num = false;
                        }
                    } else { // This is executed when the input is not an int/double
                        System.out.println("");
                        System.out.println("Numbers lang po");
                        System.out.println("");
                        sc.next(); // Prevents the result from looping over and over again
                    }
                }
                boolean again = true; // The Variable for the loop underneath

                while (again) {
                    System.out.println("Do you want to convert again? Y/N"); //
                    String huh = sc.next(); // Waiting for the user to input
                    sc.nextLine();

                    if (huh.equalsIgnoreCase("Y")) { // Checks if the input is Y/N
                        run = true; // If Y is inputted the program doesnt stop
                        again = false;
                    } else if (huh.equalsIgnoreCase("N")) {
                        run = false; // If N is inputted the program stops
                        again = false;
                    } else {
                        System.out.println("");
                        System.out.println("Y/N lang po");
                        System.out.println("");
                    }
                }
            }
        }
    }

    static void Calculator(Scanner sc) {

        boolean last = true;
        boolean nest;
        boolean run = true;

        System.out.println("Welcome to my Test Calc");

        while (run) {

            System.out.println("Pick an operation: ");
            System.out.println("+, -, *, /");
            String opera = sc.nextLine();

            if (!opera.equalsIgnoreCase("+") &&
                    !opera.equalsIgnoreCase("-") &&
                    !opera.equalsIgnoreCase("*") &&
                    !opera.equalsIgnoreCase("/")) {
                System.out.println("");
                System.out.println("Invalid operation!");
                sc.next(); // Eats the remaining input
                continue;
            }

            if (opera.equalsIgnoreCase("+") ||
                    opera.equalsIgnoreCase("-") ||
                    opera.equalsIgnoreCase("*") ||
                    opera.equalsIgnoreCase("/")) {
                nest = true;

                while (nest) {

                    System.out.println("You picked: " + opera);
                    System.out.println("");
                    System.out.println("Input your numbers: ");
                    if (sc.hasNextDouble()) {
                        double num1 = sc.nextDouble();
                        sc.nextLine();

                        if (sc.hasNextDouble()) {
                            double num2 = sc.nextDouble();

                            if (opera.equalsIgnoreCase("+")) {
                                System.out.println("");
                                System.out.println("Your Method: " + opera);
                                System.out.println("Result: " + (num1 + num2));
                                System.out.println("");
                                nest = false;
                            } else if (opera.equalsIgnoreCase("-")) {
                                System.out.println("");
                                System.out.println("Your Method: " + opera);
                                System.out.println("Result: " + (num1 - num2));
                                System.out.println("");
                                nest = false;
                            } else if (opera.equalsIgnoreCase("*")) {
                                System.out.println("");
                                System.out.println("Your Method: " + opera);
                                System.out.println("Result: " + (num1 * num2));
                                System.out.println("");
                                nest = false;
                            } else if (opera.equalsIgnoreCase("/")) {
                                System.out.println("");
                                System.out.println("Your Method: " + opera);
                                System.out.println("Result: " + (num1 / num2));
                                System.out.println("");
                                nest = false;
                            }
                        } else {
                            System.out.println("");
                            System.out.println("Number lang po");
                            System.out.println("");
                            sc.nextLine();
                        }
                    } else {
                        System.out.println("");
                        System.out.println("Number lang po");
                        System.out.println("");
                        sc.nextLine();
                    }
                    System.out.println("Continue? (y/n)");
                    String choice = sc.next();
                    sc.nextLine();

                    while (last) {

                        if (choice.equalsIgnoreCase("Y")) {
                            run = true;
                            last = false;
                        } else if (choice.equalsIgnoreCase("N")) {
                            System.out.println("Bye :)");
                            run = false;
                            last = false;
                        } else {
                            System.out.println("Y/N lang po");
                            sc.next();
                        }
                    }
                }
            }
        }
    }
}
