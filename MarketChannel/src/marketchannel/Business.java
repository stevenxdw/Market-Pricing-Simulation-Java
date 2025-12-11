package marketchannel;

import com.github.javafaker.Faker;
import java.util.ArrayList;
import java.util.Random;
import java.util.List;


public class Business {
    // === Core directories that hold all entities in memory ===
    private MarketDirectory marketDirectory;
    private ChannelDirectory channelDirectory;
    private CustomerDirectory customerDirectory;
    
    private SupplierDirectory supplierDirectory;

    // === Helpers for data generation (names, ids, random numbers) ===
    private Faker faker;
    private Random rand;

    public Business() {
        marketDirectory = new MarketDirectory();
        channelDirectory = new ChannelDirectory();
        customerDirectory = new CustomerDirectory();
        marketDirectory = new MarketDirectory();
        supplierDirectory = new SupplierDirectory();
        faker = new Faker();
        rand = new Random();
    }

    // === Simple getters for the three directories ===
    public MarketDirectory getMarketDirectory() {
        return marketDirectory;
    }

    public ChannelDirectory getChannelDirectory() {
        return channelDirectory;
    }

    public CustomerDirectory getCustomerDirectory() {
        return customerDirectory;
    }

    // ==========================================================
    // Step 1: Create markets and channels, then link them.
    // - We create three markets: m1, m2, m3.
    // - We create four channels: c1, c2, c3, c4.
    // - We link:
    //      m1 -> c1, c2
    //      m2 -> c1, c3
    //      m3 -> c1, c4
    //
    // Important: a market knows which channels belong to it. Later, when we add
    // a customer to a market, the market will pick exactly one of its own channels
    // for that customer (randomly).
    // ==========================================================
    public void setupMarketsAndChannels() {
        // Create markets
        Market m1 = new Market("Young");
        Market m2 = new Market("Middle");
        Market m3 = new Market("Senior");

        // Register markets in the directory
        marketDirectory.addMarket(m1);
        marketDirectory.addMarket(m2);
        marketDirectory.addMarket(m3);

        // Create channels
        Channel c1 = new Channel("Physical Shop");
        Channel c2 = new Channel("TikTok");
        Channel c3 = new Channel("Target");
        Channel c4 = new Channel("Facebook");

        // Register channels in the directory
        channelDirectory.addChannel(c1);
        channelDirectory.addChannel(c2);
        channelDirectory.addChannel(c3);
        channelDirectory.addChannel(c4);

        // Link markets to their channels
        // m1 has c1 and c2
        m1.addChannel(c1);
        m1.addChannel(c2);

        // m2 has c1 and c3
        m2.addChannel(c1);
        m2.addChannel(c3);

        // m3 has c1 and c4
        m3.addChannel(c1);
        m3.addChannel(c4);
    }

    // ==========================================================
    // Step 2: Generate customers.
    // - We create 'count' customers.
    // - Each customer receives a marketTag: "1", "2", or "3".
    // - We only add the customers to the CustomerDirectory here.
    // - After they are created, we call MarketDirectory.assignAllByTag(customers),
    //   which will:
    //       * Find the correct market by the customer's tag.
    //       * Add the customer to that market.
    //       * Inside Market.addCustomer(...), the market will randomly choose
    //         exactly one of its own channels and assign it to the customer.
    // ==========================================================
    public void generateSuppliers(){
        Supplier apple = supplierDirectory.addSupplier("Apple", "S001");
        Supplier nike = supplierDirectory.addSupplier("Nike", "S002");
        Supplier sony = supplierDirectory.addSupplier("Sony", "S003");
        apple.getProductCatalog().addProduct("iPhone 17", "P001", 900, 1100, 1300);
        apple.getProductCatalog().addProduct("MacBook M4", "P002", 1000, 1300, 1600);
        apple.getProductCatalog().addProduct("AirPods Pro 3", "P003", 200, 250, 300);

        
        nike.getProductCatalog().addProduct("Air Max 2025", "P004", 130, 170, 210);
        nike.getProductCatalog().addProduct("Air Jordan", "P005", 150, 200, 250);
        nike.getProductCatalog().addProduct("Kobe", "P006", 140, 180, 220);

        
        sony.getProductCatalog().addProduct("XM6", "P007", 350, 430, 510);
        sony.getProductCatalog().addProduct("PS5", "P008", 600, 700, 800);
        sony.getProductCatalog().addProduct("Alpha 7", "P009", 2300, 2800, 3300);



    }
    
    
    
    
    public void generateCustomers(int count) {
        for (int i = 0; i < count; i = i + 1) {
      
          

            // Generate simple fake identity fields for the customer
            String id = "C" + faker.number().digits(4);
            String name = faker.name().fullName();
            
            // I generate random numbers between 18 - 90.
            int age = 18 + rand.nextInt(73);
            String city = faker.address().city();
            String gender = rand.nextBoolean() ? "M" : "F";
            
            String tag = "";
            if (age >= 18 && age <= 34) {
                tag = "Young";
            } 
            else if (age >= 35 && age <= 54) {
                tag = "Middle";
            } 
            else {
                tag = "Senior"; 
            }

            // Create the customer and put it into the global directory
            Customer c = new Customer(id, name, age, city, gender, tag);
            customerDirectory.addCustomer(c);
        }

        // Now do the assignment "Customer -> Market -> Channel"
        // assignAllByTag will loop customers, find "m" + tag, then call market.addCustomer(c).
        // Inside market.addCustomer:
        //   - the market is set on the customer (c.setMarket(this))
        //   - one random channel from this market is chosen and set on the customer
        marketDirectory.assignAllByTag(customerDirectory.getCustomers());
    }

    // ==========================================================
    // Step 3: Generate fake orders for every customer.
    // - For each customer, create a random number of orders between minOrders and maxOrders.
    // - Each order gets a random total price between 10 and 510 (not inclusive of 510).
    // - We add the order to the customer. The order also stores a back-reference to the customer.
    // ==========================================================
    public void generateOrders(int minOrders, int maxOrders) {

        List<Supplier> suppliers = supplierDirectory.getSuppliers();
        
        if (suppliers.isEmpty()) {
            System.out.println("Error: No suppliers found! Did you call generateSuppliers()?");
            return;
        }
        for (Customer c : customerDirectory.getCustomers()) {
            
            int numOrders = minOrders + rand.nextInt(maxOrders - minOrders + 1);

            for (int i = 0; i < numOrders; i++) {
        
                String orderId = "Ord" + faker.number().digits(5);
                Order newOrder = new Order(orderId, c);

                int itemCount = 1 + rand.nextInt(3);
                
                for (int j = 0; j < itemCount; j++) {
               
                    Supplier randomSupplier = suppliers.get(rand.nextInt(suppliers.size()));
                    
                    ProductCatalog catalog = randomSupplier.getProductCatalog();
                    ArrayList<Product> products = catalog.getProducts();
                    
                    if (!products.isEmpty()) {
                        Product randomProduct = products.get(rand.nextInt(products.size()));
                        
                        int qty = 1 + rand.nextInt(5);
                        
                        double price = randomProduct.getTargetPrice();

                        OrderItem item = new OrderItem(randomProduct, qty, price);
                        newOrder.getOrderItems().add(item);
                    }
                }
                
                c.addOrder(newOrder);
            }
        }
    }

    // ==========================================================
    // Step 5: Reports (two parts):
    //
    // Part 1: "By Market" view
    //   - For each market, we look at the channels that belong to that market.
    //   - For each of those channels, we sum orders and revenue of the customers
    //     who (a) belong to this market and (b) have this exact channel.
    //   - Then we sort these channels by revenue (descending) and print.
    //
    // Part 2: "By Channel" view
    //   - For each channel (across all markets), we sum orders and revenue for all
    //     customers assigned to that channel, no matter which market they are in.
    //   - Then we sort all channels by revenue (descending) and print.
    //
    // Notes:
    // - We use parallel ArrayLists (channels, revenues, orders) to keep stats aligned.
    // - We use a simple bubble-sort style nested for-loop for sorting (beginner-friendly).
    // - We round revenue to 2 decimals using Math.round(... * 100) / 100.0 when printing.
    // ==========================================================
    public void printReports() {
        // -----------------------------
        // Part 1: For each Market, show its channels sorted by revenue
        // -----------------------------
        System.out.println();
        System.out.println("=== REPORT BY MARKET (Channels sorted by Revenue) ===");

        ArrayList<Market> markets = marketDirectory.getMarkets();
        ArrayList<Double> marketRevenues = new ArrayList<>();
        for (Market m : markets) {
            double total = 0;
            for (Customer c : m.getCustomers()) {
                total += c.getTotalSpent(); // 使用 Customer 现成的方法计算总消费
            }
            marketRevenues.add(total);
        }
        for (int i = 0; i < markets.size() - 1; i++) {
            for (int j = i + 1; j < markets.size(); j++) {
                if (marketRevenues.get(j) > marketRevenues.get(i)) {
                    double tmpRev = marketRevenues.get(i);
                    marketRevenues.set(i, marketRevenues.get(j));
                    marketRevenues.set(j, tmpRev);
                    
                    Market tmpM = markets.get(i);
                    markets.set(i, markets.get(j));
                    markets.set(j, tmpM);
                }
            }
        }

        // Loop over each market
        for (Market m : markets) {
            System.out.println("Market: " + m.getName());

            // Get the channels that belong to this market
            ArrayList<Channel> channels = m.getChannels();

            // Prepare parallel lists to hold the per-channel stats
            ArrayList<Channel> chList = new ArrayList<>();
            ArrayList<Double> chRevenue = new ArrayList<>();
            ArrayList<Integer> chOrders = new ArrayList<>();

            // For each channel in this market, sum orders and revenue for customers who:
            //   - are in this market
            //   - have this channel as their assigned channel
            for (int i = 0; i < channels.size(); i = i + 1) {
                Channel ch = channels.get(i);
                double revenue = 0.0;
                int orderNum = 0;

                // Loop over the customers of this market
                ArrayList<Customer> custs = m.getCustomers();
                for (int ci = 0; ci < custs.size(); ci = ci + 1) {
                    Customer cust = custs.get(ci);

                    // Only count orders if the customer's channel is this channel
                    if (cust.getChannel() == ch) {
                        ArrayList<Order> orders = cust.getOrders();
                        for (int oi = 0; oi < orders.size(); oi = oi + 1) {
                            Order o = orders.get(oi);
                            orderNum = orderNum + 1;
                            revenue = revenue + o.getOrderTotal();
                        }
                    }
                }

                // Store the stats aligned by index
                chList.add(ch);
                chRevenue.add(revenue);
                chOrders.add(orderNum);
            }

            // Sort channels by revenue (descending) using a simple nested loop
            for (int i = 0; i < chList.size() - 1; i = i + 1) {
                for (int j = i + 1; j < chList.size(); j = j + 1) {
                    if (chRevenue.get(j) > chRevenue.get(i)) {
                        // Swap revenue
                        double tmpRev = chRevenue.get(i);
                        chRevenue.set(i, chRevenue.get(j));
                        chRevenue.set(j, tmpRev);

                        // Swap orders
                        int tmpOrd = chOrders.get(i);
                        chOrders.set(i, chOrders.get(j));
                        chOrders.set(j, tmpOrd);

                        // Swap channels
                        Channel tmpCh = chList.get(i);
                        chList.set(i, chList.get(j));
                        chList.set(j, tmpCh);
                    }
                }
            }

            // Print the channels for this market (now sorted by revenue)
            for (int i = 0; i < chList.size(); i = i + 1) {
                double rev = chRevenue.get(i);
                // Round to two decimals for neat printing
                rev = Math.round(rev * 100.0) / 100.0;

                System.out.println(
                    "   Channel " + chList.get(i).getId()
                    + " | Orders: " + chOrders.get(i)
                    + " | Revenue: $" + rev
                );
            }
            System.out.println(); // blank line between markets
        }

        // -----------------------------
        // Part 2: For each Channel (across all markets), sorted by revenue
        // -----------------------------
        System.out.println("=== REPORT BY CHANNEL (Total Orders & Revenue, sorted by Revenue) ===");

        // Get the global list of channels from the directory
        ArrayList<Channel> allChannels = channelDirectory.getChannels();

        // Prepare parallel lists to store totals per channel
        ArrayList<Channel> chListAll = new ArrayList<>();
        ArrayList<Double> chRevenueAll = new ArrayList<>();
        ArrayList<Integer> chOrdersAll = new ArrayList<>();

        // For each channel, sum orders and revenue across all its customers (in all markets)
        for (int i = 0; i < allChannels.size(); i = i + 1) {
            Channel ch = allChannels.get(i);
            double revenue = 0.0;
            int orderNum = 0;

            // A channel can provide its own customers list
            ArrayList<Customer> channelCustomers = ch.getCustomers();
            for (int ci = 0; ci < channelCustomers.size(); ci = ci + 1) {
                Customer cust = channelCustomers.get(ci);
                ArrayList<Order> orders = cust.getOrders();
                for (int oi = 0; oi < orders.size(); oi = oi + 1) {
                    Order o = orders.get(oi);
                    orderNum = orderNum + 1;
                    revenue = revenue + o.getOrderTotal();
                }
            }

            chListAll.add(ch);
            chRevenueAll.add(revenue);
            chOrdersAll.add(orderNum);
        }

        // Sort all channels by total revenue (descending)
        for (int i = 0; i < chListAll.size() - 1; i = i + 1) {
            for (int j = i + 1; j < chListAll.size(); j = j + 1) {
                if (chRevenueAll.get(j) > chRevenueAll.get(i)) {
                    // Swap revenue
                    double tmpRev = chRevenueAll.get(i);
                    chRevenueAll.set(i, chRevenueAll.get(j));
                    chRevenueAll.set(j, tmpRev);

                    // Swap orders
                    int tmpOrd = chOrdersAll.get(i);
                    chOrdersAll.set(i, chOrdersAll.get(j));
                    chOrdersAll.set(j, tmpOrd);

                    // Swap channel references
                    Channel tmpCh = chListAll.get(i);
                    chListAll.set(i, chListAll.get(j));
                    chListAll.set(j, tmpCh);
                }
            }
        }

        // Print the final sorted channel totals
        for (int i = 0; i < chListAll.size(); i = i + 1) {
            double rev = chRevenueAll.get(i);
            // Round to two decimals
            rev = Math.round(rev * 100.0) / 100.0;

            System.out.println(
                "Channel " + chListAll.get(i).getId()
                + " | Orders: " + chOrdersAll.get(i)
                + " | Revenue: $" + rev
            );
        }
    }
}
