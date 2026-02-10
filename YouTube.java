class YouTube {

    public static void main(String[] args) {
        createAccount("Sanvi Vlogs", "Education", "Public");
    }

    public static void createAccount(String channelName,
                                     String category,
                                     String visibility) {

        System.out.println("The channel name created by the user is: " + channelName);
        System.out.println("The content category selected by the user is: " + category);
        System.out.println("The channel visibility selected by the user is: " + visibility);
    }
}
