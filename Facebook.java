class Facebook {

    public static void main(String[] args) {
        createAccount("Akash", "akash@gmail.com", "Male");
    }

    public static void createAccount(String name,
                                     String email,
                                     String gender) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The email id registered by the user is: " + email);
        System.out.println("The gender selected by the user is: " + gender);
    }
}
