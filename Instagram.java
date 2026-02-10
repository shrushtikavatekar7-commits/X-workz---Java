class Instagram {

    public static void main(String[] args) {
        createAccount("Priya_24", "Public", "Photography");
    }

    public static void createAccount(String username,
                                     String accountType,
                                     String interest) {

        System.out.println("The username created by the user is: " + username);
        System.out.println("The account type selected by the user is: " + accountType);
        System.out.println("The interest chosen by the user is: " + interest);
    }
}
