/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package marketchannel;

/**
 *
 * @author jiaenxu
 */
public class MarketChannel {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Business b = new Business();

        // Step 1: Create Markets and Channels and suppliers
        b.setupMarketsAndChannels();

        b.generateSuppliers();
        
        // Step 2: Generate 30 customers
        b.generateCustomers(50);
        
        // Step 3: Generate 1–5 orders per customer
        b.generateOrders(1, 5);

        // Step 4: Print summary and detailed reports
//        b.printSummary();
        b.printReports();
    }
    
}
