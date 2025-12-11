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
public class MarketDirectory {
    private ArrayList<Market> markets;

    public MarketDirectory() {
        markets = new ArrayList<>();
    }

    public void addMarket(Market m) {
        markets.add(m);
    }

    public ArrayList<Market> getMarkets() {
        return markets;
    }

    public Market findMarketByName(String name) {
        for (Market m : markets) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    public ArrayList<Customer> findCustomersByChannel(Channel c) {
        ArrayList<Customer> result = new ArrayList<>();
        for (Market m : markets) {
            for (Customer cust : m.getCustomers()) {
                if (cust.getChannel() == c) {
                    result.add(cust);
                }
            }
        }
        return result;
    }

    // === Assign a single customer to the correct market by tag ===
    public void assignCustomerByTag(Customer c) {
        if (c == null) return;

        // Convert tag "1" → "m1"
        String targetName =  c.getMarketTag();

        // Loop through all markets and find the matching one
        for (int i = 0; i < markets.size(); i++) {
            Market m = markets.get(i);

            // Compare names directly (not case-sensitive)       
            if (m.getName().equalsIgnoreCase(targetName)) {
                // Add this customer to that market
                m.addCustomer(c);
                // Done — only one market should match
                break;
            }
        }
    }

    // === Assign all customers by tag ===
    public void assignAllByTag(ArrayList<Customer> customers) {
        for (Customer c : customers) {
            assignCustomerByTag(c);
        }
    }
}