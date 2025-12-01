package org.example.boostmytool.controller;


import org.example.boostmytool.service.ProductService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/products")
public class ProductsController {

    private ProductService productService;

    public ProductsController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping("/welcome-products")
    public String welcomePage() {
        return "welcome-products";
    }


    @GetMapping()
    public String showProducts(Model model) {
        productService.findAll().
                forEach(product -> model
                        .addAttribute("product", product));
        return "products";
    }
}
