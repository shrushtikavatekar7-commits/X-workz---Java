class WhatsApp {

    public static void main(String[] args) {
        createAccount("srushti", "9876543210", "India");
    }

    public static void createAccount(String name,
                                     String mobile,
                                     String country) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The mobile number registered by the user is: " + mobile);
        System.out.println("The country selected by the user is: " + country);
    }
}
