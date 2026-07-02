public class SearchTest {

    public static void main(String[] args) {

        // Array for linear search (unsorted order is fine)
        Product[] products = {
            new Product(105, "Wireless Mouse", "Electronics"),
            new Product(101, "Bluetooth Speaker", "Electronics"),
            new Product(110, "Yoga Mat", "Fitness"),
            new Product(103, "Office Chair", "Furniture"),
            new Product(108, "Running Shoes", "Footwear")
        };

        // Array for binary search - MUST be sorted by productId
        Product[] sortedProducts = {
            new Product(101, "Bluetooth Speaker", "Electronics"),
            new Product(103, "Office Chair", "Furniture"),
            new Product(105, "Wireless Mouse", "Electronics"),
            new Product(108, "Running Shoes", "Footwear"),
            new Product(110, "Yoga Mat", "Fitness")
        };

        int searchId = 108;

        System.out.println("---- Linear Search ----");
        long startLinear = System.nanoTime();
        Product resultLinear = SearchAlgorithms.linearSearch(products, searchId);
        long endLinear = System.nanoTime();

        if (resultLinear != null) {
            System.out.println("Found: " + resultLinear);
        } else {
            System.out.println("Product not found.");
        }
        System.out.println("Time taken: " + (endLinear - startLinear) + " ns");

        System.out.println("\n---- Binary Search ----");
        long startBinary = System.nanoTime();
        Product resultBinary = SearchAlgorithms.binarySearch(sortedProducts, searchId);
        long endBinary = System.nanoTime();

        if (resultBinary != null) {
            System.out.println("Found: " + resultBinary);
        } else {
            System.out.println("Product not found.");
        }
        System.out.println("Time taken: " + (endBinary - startBinary) + " ns");

        System.out.println("\n---- Analysis ----");
        System.out.println("Linear Search Time Complexity : O(n)  - checks elements one by one");
        System.out.println("Binary Search Time Complexity : O(log n) - halves the search range each step");
        System.out.println("For a search engine with a large product catalog, Binary Search");
        System.out.println("is more suitable since it scales much better as data grows,");
        System.out.println("as long as the data is kept sorted by the search key (e.g. productId).");
    }
}