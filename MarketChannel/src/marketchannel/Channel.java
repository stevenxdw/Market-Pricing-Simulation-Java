/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marketchannel;

import java.util.ArrayList;

/**
 *
 * @author jiaenxu
 */
public class Channel {
    private String id;                      
    private ArrayList<Market> markets;       
    private ArrayList<Customer> customers;   

    public Channel(String id) {
        this.id = id;
        this.markets = new ArrayList<>();
        this.customers = new ArrayList<>();
    }

    public String getId() { return id; }

    public ArrayList<Market> getMarkets() { return markets; }
    public ArrayList<Customer> getCustomers() { return customers; }

    public void linkMarket(Market m) {
        if (!markets.contains(m)) markets.add(m);
    }

    public void linkCustomer(Customer c) {
        if (!customers.contains(c)) customers.add(c);
    }

    public int getMarketCount() { return markets.size(); }
    public int getCustomerCount() { return customers.size(); }

    public int countCustomersByMarket(Market m) {
        int count = 0;
        for (Customer c : customers) {
            if (c.getMarket() == m) count++;
        }
        return count;
    }
}
