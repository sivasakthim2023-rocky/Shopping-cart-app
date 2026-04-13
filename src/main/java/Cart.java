import java.util.*;

public class Cart {

    private List<Integer> items = new ArrayList<>();

    // Add item price
    public void addItem(int price) {
        items.add(price);
    }

    // Remove item
    public void removeItem(int price) {
        items.remove(Integer.valueOf(price));
    }

    // Calculate total
    public int getTotal() {
        int total = 0;
        for (int price : items) {
            total += price;
        }
        return total;
    }
}