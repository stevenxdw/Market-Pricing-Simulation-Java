/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package marketchannel;

import java.util.ArrayList;
import java.util.Random; 
/**
 *
 * @author jiaenxu
 */
public class Market {
    private String name;                 
    private ArrayList<Customer> customers = new ArrayList<>();
    private ArrayList<Channel> channels = new ArrayList<>();
    private Random rand = new Random();

    public Market(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public ArrayList<Customer> getCustomers() { return customers; }
    public ArrayList<Channel> getChannels() { return channels; }

    public int getCustomerCount() { return customers.size(); }
    public int getChannelCount() { return channels.size(); }

// === Add customer to this market and assign exactly one random channel from this market ===
// This method does three things:
// 1) Adds the customer to this market's customer list (if not already present).
// 2) Sets the customer's market field to this market (so the relationship is stored on the customer).
// 3) If this market has channels, randomly picks ONE channel from THIS market and assigns it to the customer.
//    It also links the customer to that channel (so the channel can see its customers).
    public void addCustomer(Customer c) {
        // Guard clause: Do nothing if the input is null,
        // or if this customer is already in this market's list (avoid duplicates).
        if (c == null || customers.contains(c)) return;

        // Add the customer to this market's internal list.
        // After this line, this market "owns" this customer in its list.
        customers.add(c);

        // Record the reverse link: on the customer object, store which market it belongs to.
        // Now both sides agree: market -> customer, and customer.market -> this market.
        c.setMarket(this);

        // If this market has at least one channel, we assign exactly one channel to this customer.
        // We do NOT assign the customer to all channels — that would make reports identical and meaningless.
        if (!channels.isEmpty()) {
            // Pick a random index between 0 (inclusive) and channels.size() (exclusive).
            // This ensures a uniform random choice among this market's channels.
            int randomIndex = rand.nextInt(channels.size());

            // Get the chosen channel by that random index.
            Channel chosen = channels.get(randomIndex);

            // Link the customer to the chosen channel.
            // This typically adds the customer to the channel's customer list, if not already present.
            chosen.linkCustomer(c);

            // Also record the chosen channel on the customer object.
            // From now on, c.getChannel() tells you which channel this customer belongs to.
            c.setChannel(chosen);
        }

        // If this market has no channels (channels.isEmpty()), we simply leave the customer without a channel.
        // Later, once channels are added to this market, you can implement a "rebalance" step if needed.
    }
    
    
    // === Add channel to market ===
    public void addChannel(Channel ch) {
        if (ch == null || channels.contains(ch)) return;
        channels.add(ch);
        ch.linkMarket(this);
    }
}