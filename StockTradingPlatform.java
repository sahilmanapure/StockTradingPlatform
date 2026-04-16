import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Portfolio {
    HashMap<String, Integer> holdings = new HashMap<>();
    double balance = 10000;

    void buyStock(Stock stock, int quantity) {
        double cost = stock.price * quantity;

        if (balance >= cost) {
            balance -= cost;
            holdings.put(stock.name, holdings.getOrDefault(stock.name, 0) + quantity);
            System.out.println("Bought " + quantity + " shares of " + stock.name);
        } else {
            System.out.println("Not enough balance!");
        }
    }

    void sellStock(Stock stock, int quantity) {
        if (holdings.getOrDefault(stock.name, 0) >= quantity) {
            balance += stock.price * quantity;
            holdings.put(stock.name, holdings.get(stock.name) - quantity);
            System.out.println("Sold " + quantity + " shares of " + stock.name);
        } else {
            System.out.println("Not enough shares!");
        }
    }

    void showPortfolio() {
        System.out.println("\n--- Portfolio ---");
        System.out.println("Balance: " + balance);
        for (String stock : holdings.keySet()) {
            System.out.println(stock + " : " + holdings.get(stock) + " shares");
        }
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Stock apple = new Stock("Apple", 150);
        Stock tesla = new Stock("Tesla", 200);

        Portfolio user = new Portfolio();

        while (true) {
            System.out.println("\n1. Buy\n2. Sell\n3. View Portfolio\n4. Exit");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("1. Apple  2. Tesla");
                int s = sc.nextInt();
                System.out.print("Quantity: ");
                int q = sc.nextInt();

                if (s == 1) user.buyStock(apple, q);
                else user.buyStock(tesla, q);

            } else if (choice == 2) {
                System.out.println("1. Apple  2. Tesla");
                int s = sc.nextInt();
                System.out.print("Quantity: ");
                int q = sc.nextInt();

                if (s == 1) user.sellStock(apple, q);
                else user.sellStock(tesla, q);

            } else if (choice == 3) {
                user.showPortfolio();
            } else {
                System.out.println("Exiting...");
                break;
            }
        }

        sc.close();
    }
}