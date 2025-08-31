package IT1_2211.springProject.entity;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Map<Long, Integer> items; // productId -> quantity

    public Cart() {
        this.items = new HashMap<>();
    }

    public void addProduct(Long productId, int quantity) {
        items.put(productId, items.getOrDefault(productId, 0) + quantity);
    }

    public void removeProduct(Long productId) {
        items.remove(productId);
    }

    public Map<Long, Integer> getItems() {
        return items;
    }

    public void clear() {
        items.clear();
    }
}