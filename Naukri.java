class Naukri {

    public static void main(String[] args) {
        createAccount("Sunil", "Fresher", "IT Jobs");
    }

    public static void createAccount(String name,
                                     String experienceLevel,
                                     String jobPreference) {

        System.out.println("The name of the user is: " + name);
        System.out.println("The experience level selected by the user is: " + experienceLevel);
        System.out.println("The job preference chosen by the user is: " + jobPreference);
    }
}
