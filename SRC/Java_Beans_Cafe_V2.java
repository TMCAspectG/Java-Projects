import java.util.Scanner; // Imports the Scanner library
public class Java_Beans_Cafe_V2 { // The class/ file name

    public static void main(String[] args) { // The Main method
        try (Scanner sc = new Scanner(System.in)) { // The Scanner code name "sc"


        String[] BOI = {"Espresso", "Latte", "Cappuccino", "Americano", "Doppio"}; // The Array that holds the menu items
        boolean MENU = true; // Variable for the while (MENU) loop

        int ESPRESSO = 80; // Variables holding the price of each item in the menu
        int LATTE = 120;
        int CAPPUCCINO = 120;
        int AMERICANO = 90;
        int DOPPIO = 100;

        while (MENU) { // The Start of the MENU loop

        boolean vip = true; // Variable for the VIP loop
        boolean money_loop = true; // Variable for the money_loop loop

        System.out.println("Welcome to Java Beans Cafe!");
        System.out.println("");
        System.out.println("Here is our Cafe Menu: ");
        System.out.println("");
        System.out.println(BOI[0] + "- PHP " + ESPRESSO);
        System.out.println(BOI[1] + " - PHP " + LATTE);
        System.out.println(BOI[2] + " - PHP " + CAPPUCCINO);
        System.out.println(BOI[3] + " - PHP " + AMERICANO);
        System.out.println(BOI[4] + " - PHP " + DOPPIO);
        System.out.println("");
        System.out.print("Pls pick your choice: ");

        String CHOICE = sc.nextLine().toLowerCase(); // Turns the user input into lower cases regarding of your input

        if (!CHOICE.equalsIgnoreCase("espresso") && // If statement for invalid user inputs
        !CHOICE.equalsIgnoreCase("latte") && // If the input is true the ! operator reverses the true to false and when the && operator sees the value as false the block of code connected to the if is ignored
        !CHOICE.equalsIgnoreCase("cappuccino") && // But if the input is false the ! operator reverses the false to true and when the && operator sees the value as true the block of code connected to the if is executed
        !CHOICE.equalsIgnoreCase("americano") &&
        !CHOICE.equalsIgnoreCase("doppio")) {

            System.out.println("Pumili kalang po jan sa menu po thanks. ;)");
            continue; // Goes back to the start of the loop
        }

        int PRICE = 0; // The Variable that will be holding the prices

        if (CHOICE.equalsIgnoreCase("espresso")) { // If statement for storing the prices of each item to the Variable "PRICE"
          PRICE = ESPRESSO;
        } else if (CHOICE.equalsIgnoreCase("latte")) {
          PRICE = LATTE;
        }else if (CHOICE.equalsIgnoreCase("cappuccino")) {
          PRICE = CAPPUCCINO;
        } else if (CHOICE.equalsIgnoreCase("americano")) {
          PRICE = AMERICANO;
        } else if(CHOICE.equalsIgnoreCase("doppio")) {
          PRICE = DOPPIO;
        }

          double FINAL_PRICE = PRICE; // The Variable that will hold the Final Prices that will be used for the discount formula or just storing the FINAL_PRICE

        while (vip) { // Start of the vip loop
        System.out.print("Do you have VIP membership? (Yes/No): ");
        String VIP = sc.nextLine(); // Variable holding the Yes/No

        if (VIP.equalsIgnoreCase("yes")) { // If statement for checking if the user input is true
            System.out.println("");
            System.out.println("VIP Membership Verified!");
            System.out.println("You've Gained a 25% Discount!!");
          FINAL_PRICE = PRICE * 75 / 100.0; // The formula for the 25% Discount
            vip = false;
        } else if (VIP.equalsIgnoreCase("no")) {
            System.out.println("");
            System.out.println("Ok Wala ka VIP Membership");
            vip = false;
        } else {
            System.out.println("Yes or No lang po :)");
        }
    } // End of the vip loop

        System.out.println("You Picked: " + CHOICE);
        System.out.println("");
        System.out.println("That will be: " + FINAL_PRICE + " Pesos Po!"); // Prints the final price of the your choice
        System.out.println("");

        while (money_loop) { // Start of the money_loop loop
        System.out.print("Pls enter your money: ");

        if (sc.hasNextInt()) { // If statement for checking if the user input is an int
        int MONEY = sc.nextInt(); // The Variable holding the money value

        switch (CHOICE.toLowerCase()) { // Switch statement for calculating and giving results based on the matching case

            case "espresso":
            System.out.println("");
            
            if (MONEY >= FINAL_PRICE) { // If MONEY is greater than or equal to FINAL_PRICE this block if code will execute the same goes for the other cases
                System.out.println(""); // But the FINAL_PRICE depends on your choice at the start
                System.out.println("Change: " + (MONEY - FINAL_PRICE)); // The formula for calculating your money and the price the same goes for the other four cases below
                System.out.println("");
                System.out.println("Enjoy your Espresso :)");
                money_loop = false; // Turns the money_loop to false thus ending the loop same goes for the other cases below
            } else { // This will execute if the MONEY value is not greater or equal to the FINAL_PRICE 
                System.out.println("");
                System.out.println("Kulang ka po ng " + (FINAL_PRICE - MONEY) + " Pesos");
            }
            break;
            
            case "latte":
                System.out.println("");
                
                if (MONEY >= FINAL_PRICE) {
                    System.out.println("");
                    System.out.println("Change: " + (MONEY - FINAL_PRICE));
                    System.out.println("");
                    System.out.println("Enjoy your Latte ;)");
                    money_loop = false;
                } else {
                    System.out.println("");
                    System.out.println("Kulang ka po ng " + (FINAL_PRICE - MONEY) + " Pesos");
                }
                break;

            case "cappuccino":
                System.out.println("");
                
                if (MONEY >= FINAL_PRICE) {
                    System.out.println("");
                    System.out.println("Change: " + (MONEY - FINAL_PRICE));
                    System.out.println("");
                    System.out.println("Enjoy your Cappuccino :)");
                    money_loop = false;
                } else {
                    System.out.println("");
                    System.out.println("Kulang ka po ng " + (FINAL_PRICE - MONEY));
                }
                break;

            case "americano":
                System.out.println("");
                
                if (MONEY >= FINAL_PRICE) {
                    System.out.println("");
                    System.out.println("Change: " + (MONEY - FINAL_PRICE));
                    System.out.println("");
                    System.out.println("Enjoy your Americano :0");
                    money_loop = false;
                } else {
                    System.out.println("");
                    System.out.println("Kulang ka po ng " + (FINAL_PRICE - MONEY));
                }
                break;

            case "doppio":
                System.out.println("");

                if (MONEY >= FINAL_PRICE) {
                    System.out.println("");
                    System.out.println("Change: " + (MONEY - FINAL_PRICE));
                    System.out.println("");
                    System.out.println("Enjoy your Doppio :)");
                    money_loop = false;
                } else {
                    System.out.println("");
                    System.out.println("Kulang ka po ng " + (FINAL_PRICE - MONEY));
                }
                break;
                default: // This block will execute if the input is an invalid int
            }
        } else { // This block will execute if the input is not an int
            System.out.println("");
            System.out.println("Payment Invalid");
            System.out.println("");
            sc.next(); // Consumes the remaining user input

        }
    }

        boolean RETRY = true;

        while (RETRY) { // Start of the RETRY loop
        System.out.println("Do you want to order again? (Y/N)");
        String retry = sc.next();
        sc.nextLine(); // Consumes the remaining user input

        if (retry.equalsIgnoreCase("Y")) { // This executes if the input is Y
            MENU = true; // Turns the MENU loop to true even though its already true
            RETRY = false; // Turns the RETRY loop to false / stops the loop

        } else if (retry.equalsIgnoreCase("N")) { // This executes if the input is N
            MENU = false; // Stops both loop by turning their boolean values to false thus ending the program
            RETRY = false;
        } else {
            System.out.println("Pili kalang po jan sa dalawa thanks :)");
        }
        } // End of the RETRY loop
    } // End of the MENU loop
    } // The Range of scanner in the body
} // End of the Main Method
} // End of Class
// Gile: Good afternoon po sir sabihin ko lang po eto hinde po ako nag lagay ng default:
// sa switch dahil po meron na po ako ng ifs para sa mga invalid inputs mas effective kasi yun
// at hinde po kasi ma detect ang default: sa switch dahil kasi sa structure ng code ko po
