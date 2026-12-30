package com.example.clothingstore;

import java.util.List;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StoreController {

    private final List<Product> products = List.of(
        new Product("Classic White Shirt", "Men", 1299, "A comfortable everyday cotton shirt."),
        new Product("Blue Denim Jeans", "Women", 1899, "Regular-fit denim for casual wear."),
        new Product("Summer Floral Dress", "Women", 1599, "A lightweight dress for warm days."),
        new Product("Casual Hoodie", "Men", 1499, "A soft hoodie for relaxed weekends.")
    );

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("products", products);
        return "index";
    }
}
