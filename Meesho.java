class Meesho {

    public static void main(String[] args) {
        createAccount("Varun", "Reseller", "Fashion");
    }

    public static void createAccount(String name,
                                     String accountType,
                                     String category) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The account type selected by the user is: " + accountType);
        System.out.println("The product category selected by the user is: " + category);
    }
}
