import java.util.*; // Imports All Java Libraries

public class Account_System { 

    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) { // Scanner code name "sc"

            boolean validation = true; // Variable Responsible for the loops
            boolean user = true;
            boolean pas = true;
            
            String username = "";
            String password = "";
            String passwood = "";

            System.out.println("=================================");
            System.out.println("     Welcome To The Portal! ");
            System.out.println("==================================");
            System.out.println();
            System.out.println(" [Pls Create An Account To Get Started] ");
            System.out.println();

            while (user) { // Start of the "user" loop
            System.out.println("---------------------------------");
            System.out.print("Enter Your Desired Account Name: ");
            username = sc.nextLine(); // Stores the user input in "username"
            System.out.println("---------------------------------");
            System.out.println("");

            if (username.length() <= 8) {
                break;
            } else {
                System.out.println("............................................");
                System.out.println("The Maximum is only 8 Characters Pls Try Again");
                System.out.println("...........................................");
            }
        } // End of "user" loop

            while (pas) { // Start of the "pas" loop
            System.out.println("---------------------------------");
            System.out.print("Enter Your Desired Password: ");
            password = sc.nextLine(); // Stores the user input in "password"
            System.out.println("---------------------------------");
            passwood = password; // Assign the entered password to passwood

            if (passwood.length() > 5 && passwood.length() <= 8) { // If statement for checking if the password length is between 6 and 8 characters
                System.out.println("");
                pas = false; // Set pas to false to exit the loop
            } else {
                System.out.println("Password Should be Only Around 8 Characters");
                System.out.println("Please Try Again");
            }
        } // End of "pas" loop

            System.out.println("");
            System.out.println("You have succesfully Created your Account! ");
            System.out.println("Pls Login Again To Access The Portal ");

            while (validation) { // Start of the "Validation" loop
                System.out.println();
                System.out.print("Please Enter Your Account Name: ");
                String usern = sc.nextLine();

                if (usern.equalsIgnoreCase(username)) { // If statement for checking if user input matches the username
                    System.out.println();
                    System.out.println("Account Name Verified! ");
                    break;
                } else { // Executes when user input is wrong
                    System.out.println();
                    System.out.println("Wrong Username Pls Try Again ");
                }
            } // End of validation loop

            while (true) { // Start of loop
                System.out.print("Pls Enter Your Password: ");
                String pass = sc.nextLine();

                if (pass.equals(password)) { // If statement for checking if user input matches the password
                    System.out.println();
                    System.out.println("Password Verified! ");
                    System.out.println("You May Now Proceed To The Portal! ");
                    break;
                } else {  // Executes when user input is wrong
                    System.out.println();
                    System.out.println("Wrong Password Pls Try Again ");
                }
            } // End of "true" loop
        }
    }
}
