/*
Project: User 
Programer: Ayato
Date: June - 16 - 2024
Program: User.java
Description: Grade 12 computer science culminating  
*/
package stockmarketsimulation;

public class User 
{
    // Fields
    private String username;
    private String password;
    private double balance;
    private int[] stocks;
    
    // Argument-based constructor
    User(String user, String pass, double bal, int[] stock) 
    {
        //initialize values
        username = user;
        password = pass;
        balance = bal;
        stocks = stock;
    }
    
    // No-arg constructor
    User() {
        username = "";
        password = "";
        balance = 0.0;
        stocks = new int[]{0, 0, 0, 0, 0};
    }
    
    /**
    * Name: setUsername 
    * Description: Assigns a new value to the username
    * @param user - the new username
    */
    public void setUsername(String user) 
    {
        username = user;
    }//end of setUsername
    
    /**
    * Name: setPassword 
    * Description: Assigns a new value to the password
    * @param pass - the new password
    */
    public void setPassword(String pass) 
    {
        password = pass;
    }//end of setPassword
    
    /**
    * Name: setBalance 
    * Description: Assigns a new value to the balance
    * @param bal - the new balance
    */
    public void setBalance(double bal) 
    {
        balance = bal;
    }//end of setBalance
    
    /**
    * Name: setStocks
    * Description: Assigns a new value to the stocks
    * @param stock - the new stock
    */
    public void setStocks(int[]stock) 
    {
        stocks = stock;
    }//end of setStocks
    
    /**
     * Name: getUsername 
     * Description Obtains the username
     *@return username - the username
     */
    public String getUsername() 
    {
        return username;
    }//end of getUsername
    
    /**
     * Name: getPassword 
     * Description Obtains the Password
     *@return username - the Password
     */
    public String getPassword() 
    {
        return password;
    }//end of getPassword
    
    /**
     * Name: getBalance 
     * Description Obtains the Balance
     *@return Balance - the Balance
     */
    public double getBalance() 
    {
        return balance;
    }//end of getBalance
    
    /**
     * Name: getStocks
     * Description Obtains the stocks
     *@return stocks - the stocks
     */
    public int[] getStocks() 
    {
        return stocks;
    }//end of getPassword
    
    /**
     * Name: addStock 
     * Description: adds amount to the stock
     * @Param stockIndex - the index of the stock
     * @Param amount - the amount to add
     */
    public void addStock(int amount, int stockIndex) 
    {
        stocks[stockIndex] += amount;
    }

    /**
     * Name: subtractStock 
     * Description: subtract amount to the stock
     * @Param stockIndex - the index of the stock
     * @Param amount - the amount to subtract
     */
    public void subtractStock(int amount, int stockIndex) 
    {
        stocks[stockIndex] -= amount;
    }
}
