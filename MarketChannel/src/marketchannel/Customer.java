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
public class Customer extends Person {
    private String marketTag; 
    private Market market;
    private ArrayList<Order> orders;
    private Channel channel;

    public Customer(String id, String name, int age, String city, String gender, String marketTag) {
        super(id, name, age, city, gender);
        this.marketTag = marketTag;
        this.orders = new ArrayList<>();
    }
    
    public Channel getChannel() { return channel; }
    public void setChannel(Channel channel) { this.channel = channel; }

    public String getMarketTag() { return marketTag; }
    public void setMarketTag(String tag) { this.marketTag = tag; }

    public Market getMarket() { return market; }
    public void setMarket(Market market) { this.market = market; }

    public ArrayList<Order> getOrders() { return orders; }

    public void addOrder(Order order) {
        if (order != null && !orders.contains(order)) {
            orders.add(order);
    
        }
    }

    public int getOrderCount() { return orders.size(); }

    public double getTotalSpent() {
        double sum = 0.0;
        for (Order o : orders) {
            sum += o.getOrderTotal();
        }
        return sum;
    }
}