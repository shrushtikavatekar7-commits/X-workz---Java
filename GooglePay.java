class GooglePay {

    public static void main(String[] args) {
        createAccount("Raja", "9876543210", "UPI");
    }

    public static void createAccount(String name,
                                     String mobile,
                                     String paymentMode) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The mobile number linked to the account is: " + mobile);
        System.out.println("The payment mode selected by the user is: " + paymentMode);
    }
}
