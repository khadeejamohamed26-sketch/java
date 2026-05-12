class OnlineOrder {

    int orderId;
    String customerName;
    double itemPrice;
    int quantity;

    OnlineOrder(int id, String name, double price, int amount) {

        orderId = id;
        customerName = name;
        itemPrice = price;
        quantity = amount;
    }

    double calculateTotal(double discountPercentage) {

        double total = itemPrice * quantity;

        double discount = (total * discountPercentage) / 100;

        return total - discount;
    }

    void updateQuantity(int newQuantity) {

        if (newQuantity > 0) {

            quantity = newQuantity;
            System.out.println("Quantity updated to " + quantity);
        }

        else {

            System.out.println("Invalid quantity.");
        }
    }

    String getOrderSummary() {

        return "Order ID: " + orderId +
               ", Customer Name: " + customerName +
               ", Item Price: Rs. " + itemPrice +
               ", Quantity: " + quantity;
    }

    public static void main(String[] args) {

        OnlineOrder order1 = new OnlineOrder(101, "Khadeeja", 2500.0, 2);

        OnlineOrder order2 = new OnlineOrder(102, "Amani", 1500.0, 5);

        double finalAmount = order1.calculateTotal(10);

        System.out.println("Final Amount: Rs. " + finalAmount);

        order1.updateQuantity(4);
		order1.updateQuantity(-2);
		
        System.out.println(order1.getOrderSummary());
		System.out.println(order2.getOrderSummary());
    }
}