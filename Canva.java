class Canva {

    public static void main(String[] args) {
        createAccount("Praveen", "Designer", "Free");
    }

    public static void createAccount(String name,
                                     String profession,
                                     String plan) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The profession entered by the user is: " + profession);
        System.out.println("The subscription plan selected by the user is: " + plan);
    }
}
