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

public class CustomerDirectory {
    private ArrayList<Customer> customers;

    public CustomerDirectory() {
        customers = new ArrayList<>();
    }

    public void addCustomer(Customer customer) {
        customers.add(customer);
    }

    public ArrayList<Customer> getCustomers() {
        return customers;
    }

    public Customer findCustomerById(String id) {
        for (Customer c : customers) {
            if (c.getId().equals(id)) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<Customer> findCustomersByMarketTag(String tag) {
        ArrayList<Customer> result = new ArrayList<>();
        for (Customer c : customers) {
            if (c.getMarketTag().equals(tag)) {
                result.add(c);
            }
        }
        return result;
    }
}
