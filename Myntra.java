class Myntra {

    public static void main(String[] args) {
        createAccount("Om", "Fashion", "Men");
    }

    public static void createAccount(String name,
                                     String category,
                                     String section) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The shopping category selected by the user is: " + category);
        System.out.println("The section chosen by the user is: " + section);
    }
}
