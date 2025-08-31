package IT1_2211.springProject.service;

import IT1_2211.springProject.entity.Cart;
import org.springframework.stereotype.Service;
import org.springframework.web.context.annotation.SessionScope;

@Service
@SessionScope
public class CartService {
    private Cart cart;

    public CartService() {
        this.cart = new Cart();
    }

    public void addToCart(Long productId, int quantity) {
        cart.addProduct(productId, quantity);
    }

    public void removeFromCart(Long productId) {
        cart.removeProduct(productId);
    }

    public Cart getCart() {
        return cart;
    }

    public void clearCart() {
        cart.clear();
    }
}