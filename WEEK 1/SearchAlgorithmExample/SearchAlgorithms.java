public class SearchAlgorithms {

    // Linear Search: checks each element one by one until a match is found.
    // Works on both sorted and unsorted arrays.
    // Time Complexity: Best = O(1), Average/Worst = O(n)
    public static Product linearSearch(Product[] products, int targetId) {
    for (Product product : products) {
        if (product.getProductId() == targetId) {
            return product;
        }
    }
    return null;
}

    // Binary Search: repeatedly divides the search range in half.
    // Only works correctly on a SORTED array.
    // Time Complexity: Best = O(1), Average/Worst = O(log n)
    public static Product binarySearch(Product[] sortedProducts, int targetId) {
        int low = 0;
        int high = sortedProducts.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int midId = sortedProducts[mid].getProductId();

            if (midId == targetId) {
                return sortedProducts[mid];
            } else if (midId < targetId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return null;
    }
}