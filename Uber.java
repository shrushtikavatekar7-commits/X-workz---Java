class Uber {

    public static void main(String[] args) {
        createAccount("Govinda", "Rajrajinagar","Airport", "Cab");
    }

    public static void createAccount(String name,
	                                 String source,
                                     String destination,
                                     String rideType) {

        System.out.println("The name of the user is: " + name);
		System.out.println("The source entered by the user is :" + source);
        System.out.println("The destination entered by the user is: " + destination);
        System.out.println("The ride type selected by the user is: " + rideType);
    }
}
