package IT1_2211.springProject.controller;

import IT1_2211.springProject.entity.Product;
import IT1_2211.springProject.repository.ProductRepo;
import IT1_2211.springProject.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class ShopController {
    @Autowired
    private ProductRepo productRepo;
    @Autowired
    private CartService cartService;

    @GetMapping("/")
    public String showProducts(Model model) {
        model.addAttribute("products", productRepo.findAll());
        model.addAttribute("cartItems", cartService.getCart().getItems());
        return "home";
    }

    @PostMapping("/admin/addItem")
    public String addItem(@RequestParam String name,
                          @RequestParam double price,
                          @RequestParam int quantity) {
        productRepo.save(Product.builder()
                .name(name)
                .price(price)
                .quantity(quantity)
                .build());
        return "redirect:/";
    }

    @GetMapping("/details/{productId}")
    public String getDetails(@PathVariable("productId") Long productId,
                             Model model) {
        Product prod = productRepo.findById(productId).orElse(null);

        model.addAttribute("prodDetails", prod);
        return "details";
    }

    @PostMapping("/admin/editProd")
    public String saveItem(@RequestParam Long productId,
                           @RequestParam String name,
                           @RequestParam double price,
                           @RequestParam(defaultValue = "1") int quantity,
                           @RequestParam("action") String action) {
        if (action.equals("save")) {
            Product product = Product.builder()
                    .id(productId)
                    .name(name)
                    .price(price)
                    .quantity(quantity)
                    .build();

            productRepo.save(product);
        } else {
            productRepo.deleteById(productId);
        }

        return "redirect:/";
    }

//
//    @PostMapping("/cart/add")
//    public String addToCart(@RequestParam Long productId,
//                            @RequestParam(defaultValue = "1") int quantity) {
//        cartService.addToCart(productId, quantity);
//        return "redirect:/";
//    }
//
//    @PostMapping("/cart/remove")
//    public String removeFromCart(@RequestParam Long productId) {
//        cartService.removeFromCart(productId);
//        return "redirect:/";
//    }
//
//    @PostMapping("/cart/clear")
//    public String clearCart() {
//        cartService.clearCart();
//        return "redirect:/";
//    }
}