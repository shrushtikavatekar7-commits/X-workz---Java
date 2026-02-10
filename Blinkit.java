class Blinkit {

    public static void main(String[] args) {
        createAccount("Vikas", "Groceries", "10 Minutes");
    }

    public static void createAccount(String name,
                                     String orderType,
                                     String deliveryTime) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The order type selected by the user is: " + orderType);
        System.out.println("The delivery time promised is: " + deliveryTime);
    }
}
