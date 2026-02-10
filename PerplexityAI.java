class PerplexityAI {

    public static void main(String[] args) {
        createAccount("Raja", "Research", "Student");
    }

    public static void createAccount(String name,
                                     String usagePurpose,
                                     String userType) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The usage purpose selected by the user is: " + usagePurpose);
        System.out.println("The user type selected by the user is: " + userType);
    }
}

