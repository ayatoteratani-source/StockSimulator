/*
Project: Stock Market 
Programer: Ayato
Date: June - 16 - 2024
Program: StockMarket.java
Description: Grade 12 computer science culminating  
*/
package stockmarketsimulation;

public class StockMarket 
{
    //feilds 
    private String[] stockNames;
    private double[] currentValues;

    // Argument-based constructor
    StockMarket(String[] sn, double[] cv) 
    {
        //initialize values
        stockNames = sn;
        currentValues = cv;
    }
    
    // No - Argument-based constructor
    StockMarket() {
        stockNames = new String[]{"Microsoft", "Apple", "Amazon", "Google", "Tesla"};
        currentValues = new double[5];
        currentValues = initializeStockValues();
    }

    /**
    * Name: setStockNames 
    * Description: Assigns a new value to the stockNames 
    * @param sn - the new stockNames 
    */
    public void setStockNames(String [] sn) 
    {
        stockNames = sn;
    }//end of setStockNames 
    
    /**
    * Name: setCurrentValues 
    * Description: Assigns a new value to the currentValues 
    * @param cv - the new currentValues 
    */
    public void setCurrentValues(double [] cv) 
    {
        currentValues = cv;
    }//end of setCurrentValues 
    
    /**
     * Name: getStockNames 
     * Description Obtains the StockNames
     *@return StockNames - the StockNames
     */
    public String[] getStockNames() 
    {
        return stockNames;
    }//end of getStockNames
    
    /**
     * Name: getCurrentValues 
     * Description Obtains the CurrentValues
     *@return CurrentValues - the CurrentValues
     */
    public double[] getCurrentValues() 
    {
        return currentValues;
    }//end of getCurrentValues

    /**
     * Name: initializeStockValues
     * Description: initialize Stock Values
     *@return currentValues - the initialized Stock Values
     */
    public double[] initializeStockValues() 
    {
        currentValues[0] = (int) ((30000 + Math.random() * 70000)/100);
        for (int i = 1; i < 3; i++) {
            currentValues[i] = (int) ((17000 + Math.random() * 25000)/100);
        }
        for (int i = 3; i < currentValues.length; i++) {
            currentValues[i] = (int) ((10000 + Math.random() * 18000)/100);
        }
        
        return currentValues;
    }//end of initializeStockValues
}