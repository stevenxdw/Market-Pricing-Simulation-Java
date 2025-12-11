/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marketchannel;

/**
 *
 * @author jiaenxu
 */
public class FakeOrder {
    private String id;
    private double totalPrice;
    private Customer customer;

    public FakeOrder(String id, double totalPrice) {
        this.id = id;
        this.totalPrice = totalPrice;
    }

    public String getId() { return id; }
    public double getTotalPrice() { return totalPrice; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }
}