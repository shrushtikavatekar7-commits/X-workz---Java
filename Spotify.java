class Spotify {

    public static void main(String[] args) {
        createAccount("Shilpa", "Music", "Free");
    }

    public static void createAccount(String name,
                                     String preference,
                                     String plan) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The music preference selected by the user is: " + preference);
        System.out.println("The subscription plan selected by the user is: " + plan);
    }
}
