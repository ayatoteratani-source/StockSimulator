/*
Project: Stock Market Culminating 
Programer: Ayato
Date: June - 16 - 2024
Program: StockMarketCulminating.java
Description: Grade 12 computer science culminating  
*/
package stockmarketsimulation;

import java.util.*;
import java.io.*;
import java.text.DecimalFormat;


public class StockMarketSimulation 
{
    public static void main(String[] args) throws InterruptedException 
    {
        //create scanner
        Scanner scanS = new Scanner(System.in);
        Scanner scanN = new Scanner(System.in);
        
        //declare pw and nf
        File nf = new File("userinfo.txt");        
        
        //decimal formater
        DecimalFormat df = new DecimalFormat("###,###,###,###.00");
        
        //create an array to store all of users data
        double versionNumber = 0.0;
        double prevNum = 0.0;
        String username = "";
        String password = "";
        double balance = 0.0;
        int[] initialStocks = {0, 0, 0, 0, 0};
        double[] values = {0, 0, 0, 0, 0};
        int incorrect;
        String[] stocknames = stockName();
        String pass = "";
        double [][]history = new double[5][10];
        
        //arrays that will save and load data from files
        int[][] stock = new int[5][5];
        
        User users1 = new User("", "", 0, initialStocks);
        User users = new User(); // Using no-arg constructor
        
        StockMarket stockMOne = new StockMarket(stocknames, values);
        StockMarket stockM = new StockMarket();
        
        
        //initialize a variable
        int choice = 0;

        //load the stock
        //Displays a logging in text with delays
        System.out.print("\nLoading Stock Market");
        Thread.sleep(1000);
        System.out.print(".");
        Thread.sleep(500);
        System.out.print(".");
        Thread.sleep(500);
        System.out.print(".\n");
        Thread.sleep(500);
        
        //loop for the main menu and code
        do 
        {

            boolean flag = false;
            
            //Error trapping 
            do {
                //initialize a variable
                try {
                    choice = intro();
                } catch (InputMismatchException e) {
                    System.out.println("Oops! We asked for an integer.\n");
                }
                //if response is not one of the three options
                if ((choice != 1) && (choice != 2) && (choice != 3)) {
                    System.out.println("You did not select a valid option.");
                    System.out.print("Try again: ");
                }//end of if statement
            } while ((choice != 1) && (choice != 2) && (choice != 3));
            
            switch (choice) 
            {
                case 1:                    
                    //create an account
                    prevNum = 1.0;
                    System.out.print("Enter a username(If you want to "
                            + "return type \"exit\"): ");
                    username = scanS.nextLine();

                    // Check if username already exists
                    if (checkUsernameExists(username) || username.equals("exit")) 
                    {
                        if(username.equals("exit"))
                        {
                            System.out.println("Returning to main menu.");
                        }else{
                            System.out.println("Username already exists. "
                                    + "Please choose another username.");
                        }
                        break;
                    }

                    System.out.print("Enter a password: ");
                    password = scanS.nextLine();
                    System.out.print("Please deposit an initial amount: ");
                    
                    //Error trapping 
                    do {
                        //initialize a variable
                        try {
                            balance = scanN.nextDouble();
                        } catch (InputMismatchException e) {
                            System.out.println("Oops! We asked for a double.\n");
                        }
                        //if response is not one of the three options
                        if ((balance <= 0)) {
                            System.out.println("You did not select a valid option.");
                            System.out.print("Try again: ");
                            System.out.println();
                        }//end of if statement
                    } while ((balance <= 0));
                    
                    values = stockM.initializeStockValues();
                    
                    // Create a new User object with default balance and stock portfolio
                    users = new User(username, password, 
                            balance, initialStocks);
                    stockM = new StockMarket(stocknames, values);
                    
                    flag = true;
                    break;
                case 2:
                    //initialize attempts they have
                    incorrect = 3;
                    //log in the user
                    do {
                        System.out.print("Enter your username (If you want to "
                                + "return type \"exit\"): ");
                        username = scanS.nextLine();
                        if (!username.equals("exit"))
                        {
                            System.out.print("Enter your password: ");
                            password = scanS.nextLine();

                            try 
                            {
                                Scanner scanA = new Scanner(nf);
                                String highestAccount = "";
                                double highestValue = -1;

                                while (scanA.hasNextLine()) {
                                    String account = scanA.nextLine();
                                    String[] tokens = account.split(",");

                                    if (tokens[1].equalsIgnoreCase(username)) 
                                    {
                                        double currentValue=Double.parseDouble(tokens[0]);
                                        if (currentValue > highestValue) {
                                            highestValue = currentValue;
                                            highestAccount = account;
                                            //declare the password for the account
                                            pass = tokens[2];
                                        }
                                    }
                                }

                                if ((!highestAccount.equalsIgnoreCase("")) 
                                        && pass.equals(password)) 
                                {
                                    String[] tokens = highestAccount.split(",");
                                    // Assign values to everything
                                    prevNum = Double.parseDouble(tokens[0]);
                                    balance = Double.parseDouble(tokens[3]);
                                    for (int i = 0; i < initialStocks.length; i++) 
                                    {
                                        initialStocks[i]=Integer.parseInt(tokens[4+i]);
                                    }
                                    for (int i = 0; i < values.length; i++) 
                                    {
                                        values[i] = Double.parseDouble(tokens[9 + i]);
                                    }
                                    System.out.println("Log in successful");
                                    // Load the game
                                    // Displays a logging in text with delays
                                    System.out.print("\nLoading");
                                    Thread.sleep(1000);
                                    System.out.print(".");
                                    Thread.sleep(500);
                                    System.out.print(".");
                                    Thread.sleep(500);
                                    System.out.println(".\n");
                                    Thread.sleep(500);

                                    // Create a new User object with default 
                                    //balance and stock portfolio
                                    users = new User(username, password, 
                                    balance, initialStocks);

                                    stockM = new StockMarket(stocknames, values);
                                    flag = true;
                                    incorrect = 0;
                                } else {
                                    System.out.println("No matching account found.");
                                    incorrect -=1;
                                    if (incorrect > 0)
                                    {
                                        System.out.println("You have " 
                                                + incorrect + " tries left, "
                                                        + "after that you will be "
                                                + "sent back to the main menu\n");
                                    }
                                }
                                scanA.close();
                            } catch (IOException e) 
                            {
                                System.out.println("File not found.");
                                incorrect -= 1;
                                if (incorrect > 0) {
                                    System.out.println("You have " + incorrect 
                                            + " tries left, after that you will be "
                                            + "sent back to the main menu\n");
                                }
                            }
                        }else{
                            System.out.println("Returning to intro menu");
                            incorrect = 0;
                        }
                            
                    }while(incorrect > 0);
                    break;
                case 3:
                    System.out.println("Exiting the program. Goodbye!");
                    flag = false;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
                    flag = false;
                    
            }
            if (flag) 
            {
                // Main user menu
                // Run stock history update once here
                history = viewStockHistory(users, stockM);
                boolean loggedIn = true;
                while (loggedIn) 
                {
                    try {
                        choice = menu();
                    } catch (InputMismatchException e) {
                        System.out.println("Oops! We asked for an integer.\n");
                    }
                    
                    switch (choice) 
                    {
                        case 1:
                            // Show user info
                            userInfo(users, stockM);
                            Thread.sleep(5000);
                            break;
                        case 2:
                            // Change password
                            changePassword(users, scanS);
                            Thread.sleep(5000);
                            break;
                        case 3:
                            // Deposit money
                            depositMoney(users, scanN);
                            Thread.sleep(5000);
                            break;
                        case 4:
                            // Buy stocks
                            buyStocks(users, stockM,scanN);
                            Thread.sleep(5000);
                            break;
                        case 5:
                            // Sell stocks
                            sellStocks(users, stockM, scanN);
                            Thread.sleep(5000);
                            break;
                        case 6:
                            // View stock history
                            System.out.println("Below is the history of "
                                    + "each stock in the last 10 days, "
                                    + "it starts at day one 10 days ago, "
                                    + "and goes up to day 10 the current "
                                    + "value.");
                            for (int i = 0; i < history.length; i++) 
                            {
                                System.out.println("\n"+ stocknames[i] 
                                        + ":\nDay 1: $"
                                        + df.format(history[i][0]));
                                
                                for (int j = 1; j < 10; j++) 
                                {
                                    // Display stock history details
                                    System.out.println("Day " + (j+1) + ": $"
                                            + df.format(history[i][j])+ " (" 
                                            + df.format((history[i][j]-history[i][j-1])) + ")");   
                                }
                            }
                            Thread.sleep(5000);
                            break;
                        case 7:
                            //save account
                            versionNumber = prevNum + 0.1;
                            
                            save(versionNumber, users.getUsername(), 
                                    users.getPassword(), users.getBalance(),
                                users.getStocks(), stockM.getCurrentValues());
                            System.out.print("Data saved. Exiting");
                            Thread.sleep(1000);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".");
                            Thread.sleep(500);
                            System.out.print(".\n");
                            Thread.sleep(500);
                            flag = false;
                            loggedIn = false;
                            break;
                        default:
                            System.out.println("Invalid choice. Please try again.");
                            break;
                    }
                }
            }
        }while(choice != 3);
        scanS.close();
        scanN.close();
    }//main
    
    /**
     * ************************************************
     * Method Name: intro  
     * Description: Prints out the intro
     * @return choice - the choice they make
    *************************************************
    */
    public static int intro()
    {
        Scanner scan = new Scanner(System.in);
        //print out the menu
        System.out.println("\nWelcome to the Stock Market Simulation!");
        System.out.println("1. Sign up");
        System.out.println("2. Log in");
        System.out.println("3. Exit");
        //ask user to enter choice and record it
        System.out.print("Enter your choice: ");
        int choice = scan.nextInt();
        System.out.println();
        return choice;
    }//intro method
    
    /**
     * ************************************************
     * Method Name: menu 
     * Description: Prints out the menu
     * @return choice - the choice they make
    *************************************************
    */
    public static int menu() 
    {
        int choice = 0;
        Scanner scanM = new Scanner(System.in);
        //print out the menu
        System.out.println("\nMain Menu");
        System.out.println("1. View User Information");
        System.out.println("2. Change Password");
        System.out.println("3. Deposit Money");
        System.out.println("4. Buy Stocks");
        System.out.println("5. Sell Stocks");
        System.out.println("6. View Stock History");
        System.out.println("7. Save and Exit");
        //ask user to enter choice and record it
        System.out.print("Enter your choice: ");
        
        
        //Error trapping 
        do {
            //initialize a variable
            try {
                choice = scanM.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Oops! We asked for an integer.");
                scanM.next();
            }
            //if response is not one of the three options
            if ((choice > 7) || (choice < 1)) {
                System.out.println("You did not select a valid option.");
                System.out.print("Try again: ");
            }//end of if statement
        } while ((choice > 7) || (choice < 1));
        return choice;
    }//menu method
    
    /**
     * ************************************************
     * Method Name: userInfo 
     * Description: Prints out the user info
     * @param user - the user class object
     * @param stockM - the stock market object
    *************************************************
    */
    public static void userInfo(User user, StockMarket stockM)
    {
        DecimalFormat df = new DecimalFormat("###,###,###,###.00");
        //print out user info
        System.out.println("\nUser Information:");
        System.out.println("Username: " + user.getUsername());
        System.out.println("Balance: $" + df.format(user.getBalance()));
        System.out.println("Stocks:");
        //print out the stocks they own
        String[] stocknames = stockM.getStockNames();
        int[] stocks = user.getStocks();
        for (int i = 0; i < stocknames.length; i++) 
        {
            System.out.println(stocknames[i] + ": " + stocks[i]);
        }
        double amount = user.getBalance();
        double [] prices = stockM.getCurrentValues();
        for (int i = 0; i < stocks.length; i++) 
        {
            amount += (prices[i]*stocks[i]);
        }
        System.out.println("Net worth: " + df.format(amount));
    }//userInfo method
    
    /**
     * ************************************************
     * Method Name: changePassword  
     * Description: Changes the user's password
     * @Param user - uses the class
     * @Param scanS - scanner
    *************************************************
     */
    public static void changePassword(User user, Scanner scanS) {
        System.out.print("\nEnter your current password: ");
        String currentPassword = scanS.nextLine();
        if (user.getPassword().equals(currentPassword)) {
            System.out.print("Enter your new password: ");
            String newPassword = scanS.nextLine();
            user.setPassword(newPassword);
            System.out.println("Password successfully updated.");
        } else {
            System.out.println("Current password is incorrect. "
                    + "Password change failed.");
        }
    }// changePassword
    
    /**
     * ************************************************
     * Method Name: depositMoney 
     * Description: Deposits money into the user's account
     * @param user - the user class object
     * @param scan - the scanner object
    *************************************************
    */
    public static void depositMoney(User user, Scanner scan)
    {
        double amount = 0;
        DecimalFormat df = new DecimalFormat("###,###,###,###.00");
        //ask for the deposit amount and record it
        System.out.print("Enter amount to deposit: ");
        
        //Error trapping 
        do {
            //initialize a variable
            try {
                amount = scan.nextDouble();
            } catch (InputMismatchException e) {
                System.out.println("Oops! We asked for a double.");
                scan.next();
            }
            //if response is not one of the three options
            if ((amount <= 0)) {
                System.out.println("You did not select a valid option.");
                System.out.print("Try again: ");
            }//end of if statement
        } while ((amount <= 0));
        
        user.setBalance(user.getBalance() + amount);
        System.out.println("Deposit successful! New balance: $" 
                + df.format(user.getBalance()));
    }//depositMoney method
    
    /**
     * ************************************************
     * Method Name: buyStocks
     * Description: Buys stocks for the user
     * @param user - the user class object
     * @param stockM - the stock market object
     * @param scan - the scanner object
    *************************************************
    */
    public static void buyStocks(User user, StockMarket stockM, Scanner scan) 
    {
        //decimal formater
        DecimalFormat df = new DecimalFormat("###,###,###,###.00");
        String[] stockNames = stockName();
        double[] stockprice = stockM.getCurrentValues();
        int stockNumber = 0;
        int[] stocks = user.getStocks();
                
        System.out.println("\nYou have $" + df.format(user.getBalance()) 
                + "\nBelow are the listed stocks:");
        
        for (int i = 0; i < stockNames.length; i++) {
            System.out.println((i + 1) + ". " + stockNames[i] + ": $"
                    + df.format(stockprice[i]) + " (Amount Owned: "
                    + stocks[i] + ")");
        }
        
        System.out.print("Enter the stock number to buy (1-5): ");
        
        //Error trapping 
        do {
            //initialize a variable
            try {
                stockNumber = scan.nextInt() - 1;
            } catch (InputMismatchException e) {
                System.out.println("Oops! We asked for an integer.");
                scan.next();
            }
            //if response is not one of the three options
            if ((stockNumber != 1) && (stockNumber != 2) && (stockNumber != 3) 
                    && (stockNumber != 4) && (stockNumber != 0)) {
                System.out.println("You did not select a valid option.");
                System.out.print("Try again: ");
            }//end of if statement
        } while ((stockNumber != 1) && (stockNumber != 2) && (stockNumber != 3) 
                    && (stockNumber != 4) && (stockNumber != 0));
        
        int quantity = 0;
        System.out.print("Enter the quantity to buy: ");
        
        //Error trapping 
        do {
            //initialize a variable
            try {
                quantity = scan.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Oops! We asked for an integer.");
                scan.next();
            }
            //if response is not one of the three options
            if ((quantity<0)) {
                System.out.println("You did not select a valid option.");
                System.out.print("Try again: ");
            }//end of if statement
        } while ((quantity<0));
        double cost = stockprice[stockNumber] * quantity;

        if (user.getBalance() >= cost) 
        {
            user.setBalance(user.getBalance() - cost);
            user.addStock(quantity, stockNumber);
            System.out.println(quantity + " share of " + stockNames[stockNumber] 
                    + " stock bought successfully.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
    
    /**
     * ************************************************
     * Method Name: sellStocks 
     * Description: Sells stocks for the user
     * @param user - the user class object
     * @param stockM - the stock market object
     * @param scan - the scanner object
    *************************************************
    */
    public static void sellStocks(User user, StockMarket stockM, Scanner scan) 
    {
        //decimal formater
        DecimalFormat df = new DecimalFormat("###,###,###,###.00");
        String[] stockNames = stockName();
        double[] stockprice = stockM.getCurrentValues();
        int stockNumber = 0;
        int[] stocks = user.getStocks();
        
        System.out.println("\nYou have $" + df.format(user.getBalance()) 
                + "\nBelow are the listed stocks:");
        
        for (int i = 0; i < stockNames.length; i++) 
        {
            System.out.println((i + 1) + ". " + stockNames[i] + ": $"
                    + df.format(stockprice[i]) + " (Amount Owned: "
                    + stocks[i] + ")");
        }
        
        System.out.print("Enter the stock number to sell (1-5): ");
        
        //Error trapping 
        do {
            //initialize a variable
            try {
                stockNumber = scan.nextInt() - 1;
            } catch (InputMismatchException e) {
                System.out.println("Oops! We asked for an integer.");
                scan.next();
            }
            //if response is not one of the three options
            if ((stockNumber != 1) && (stockNumber != 2) && (stockNumber != 3) 
                    && (stockNumber != 4) && (stockNumber != 0)) {
                System.out.println("You did not select a valid option.");
                System.out.print("Try again: ");
            }//end of if statement
        } while ((stockNumber != 1) && (stockNumber != 2) && (stockNumber != 3) 
                    && (stockNumber != 4) && (stockNumber != 0));
        
        int quantity = 0;
        System.out.print("Enter the quantity to sell: ");
        
        //Error trapping 
        do {
            //initialize a variable
            try {
                quantity = scan.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Oops! We asked for an integer.");
                scan.next();
            }
            //if response is not one of the three options
            if ((quantity<0)) {
                System.out.println("You did not select a valid option.");
                System.out.print("Try again: ");
            }//end of if statement
        } while ((quantity<0));
        
        double cost = stockprice[stockNumber] * quantity;

        if (stocks[stockNumber] >= quantity)
        {
            user.setBalance(user.getBalance() + cost);
            user.subtractStock(quantity, stockNumber);
            System.out.println(quantity + " share of " + stockNames[stockNumber] 
                    + " stock sold successfully.");
        } else {
            System.out.println("Insufficient stocks.");
        }
    }
    
    /**
     * ************************************************
     * Method Name: viewStockHistory
     * Description: Displays the stock history
     * @param user - the user class object
     * @param stockM - the stock market object
     * @return history - the stock history
    *************************************************
    */
    
    public static double[][] viewStockHistory(User user, StockMarket stockM) {

    // Display header
    double [][]history = new double[5][10];
    
        for (int i = 0; i < 5; i++) {
            // Initialize stock value with the current value
            double stockValue = stockM.getCurrentValues()[i];
            double originalValue = stockValue;
            // Iterate 10 times for each stock
            for (int j = 0; j < 10; j++) {
            // Randomly generate percentage change based on specified criteria
            double percentageChange;
            int randomNum = (int) (1 + Math.random() * 100);
            if (randomNum <= 70) {
                percentageChange = (1 + Math.random() * 5);
            } else if (randomNum <= 85) {
                percentageChange = (5 + Math.random() * 10);
            } else if (randomNum <= 95) {
                percentageChange = (10 + Math.random() * 15);
            } else {
                percentageChange = (15 + Math.random() * 20);
            }

            int addminus = (int) (1+Math.random()*3);
            if (addminus == 1) 
            {
                // Calculate new stock value based on percentage change
                stockValue -= ((stockValue*percentageChange) / 100);  
                
                if (stockValue < 100)
                {
                    stockValue = 10;
                }
                
            }else{
                // Calculate new stock value based on percentage change
                stockValue += ((stockValue*percentageChange) / 100);
            }
            history [i][j] = stockValue;
        }
        // Restore original stock value — history is display only
        stockM.getCurrentValues()[i] = originalValue;
    }
    return history;
}
    
    /**
     * ************************************************
     * Method Name: stockName 
     * Description: Returns the stock names
     * @return stocknames - the stock names
    *************************************************
    */
    public static String[] stockName()
    {
        String[] stocknames = {"Microsoft", "Apple", "Amazon","Google", "Tesla"};
        return stocknames;
    }//stockName method
    
    /**
     * ************************************************
     * Method Name: save  
     * Description: Saves user data to a file
     * @Param version - the version
     * @Param name - the name of user
     * @Param pass - the password of user
     * @Param bal - the balance of money
     * @Param []stock - the amount of each stock owned
     * @Param []val - the values of the stocks
    *************************************************
     */
    public static void save(double version, String name, String pass, double bal, 
            int[]stock, double[]val)
    {
        try
        {
            FileWriter nf = new FileWriter("userinfo.txt", true);
            PrintWriter pw = new PrintWriter(nf);
            Scanner scanN = new Scanner(System.in);
            
            pw.print(version+","+name+","+pass+","+bal+",");
            for (int i = 0; i < stock.length; i++) 
            {
                pw.print(stock[i]+",");
            }
            for (int i = 0; i < val.length; i++) 
            {
                pw.print(val[i]+",");
            }
            pw.println();
            pw.close();
        }catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
        }
    }
    
    /**
     * ************************************************
     * Method Name: checkUsernameExists  
     * Description: check to see if the Username Exists
     * @Param username - uses the username
     * @return true - return true or false
    *************************************************
     */
    public static boolean checkUsernameExists(String username) 
    {
        try {
            File file = new File("userinfo.txt");
            Scanner scanner = new Scanner(file);

            // Check if the username already exists
            while (scanner.hasNext()) {
                String line = scanner.nextLine();
                String[] tokens = line.split(",");
                if (tokens.length > 1 && tokens[1].equals(username)) {
                    scanner.close();
                    return true;
                }
            }
            scanner.close();
            return false;
        } catch (IOException e) {
            System.out.println("An error occurred while reading the file.");
            return false;
        }
    }//checkUsernameExists method
}//StockMarketCulminating class
