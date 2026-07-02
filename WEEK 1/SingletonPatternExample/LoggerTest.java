public class LoggerTest {

    public static void main(String[] args) {

        System.out.println("---- Singleton Pattern Test ----");

        Logger logger1 = Logger.getInstance();
        logger1.log("Application started");

        Logger logger2 = Logger.getInstance();
        logger2.log("Fetching data from database");

        Logger logger3 = Logger.getInstance();
        logger3.log("User logged in successfully");

        System.out.println("\n---- Checking object references ----");
        System.out.println("logger1 hashcode: " + logger1.hashCode());
        System.out.println("logger2 hashcode: " + logger2.hashCode());
        System.out.println("logger3 hashcode: " + logger3.hashCode());

        if (logger1 == logger2 && logger2 == logger3) {
            System.out.println("\nAll references point to the SAME instance.");
            System.out.println("Singleton pattern is working correctly!");
        } else {
            System.out.println("\nDifferent instances were created.");
        }

        System.out.println("\nTotal messages logged (via logger1): " + logger1.getLogCount());
        System.out.println("Total messages logged (via logger3): " + logger3.getLogCount());
    }
}