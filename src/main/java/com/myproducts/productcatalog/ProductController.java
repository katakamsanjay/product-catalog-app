package com.myproducts.productcatalog;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller // 1. Marks this class as a Spring web controller
public class ProductController {

    @Autowired // 2. Automatically gives us an instance of ProductRepository
    private ProductRepository productRepository;

    // 3. This method handles requests for the home page ("/")
    @GetMapping("/")
    public String viewHomePage(Model model, @RequestParam(value = "keyword", required = false) String keyword) {
        
        // 4. Logic for the search feature
        if (keyword != null && !keyword.isEmpty()) {
            model.addAttribute("listProducts", productRepository.findByProductNameContainingIgnoreCaseOrBrandContainingIgnoreCaseOrCategoryContainingIgnoreCase(keyword, keyword, keyword));
        } else {
            // If no keyword, get all products
            model.addAttribute("listProducts", productRepository.findAll());
        }
        
        // Add the keyword back to the model to display in the search box
        model.addAttribute("keyword", keyword);
        
        return "index"; // 5. Tells Spring to render the "index.html" page
    }

    // This method will handle the form submission for adding a new product
    @PostMapping("/saveProduct")
    public String saveProduct(@ModelAttribute("product") Product product) {
        productRepository.save(product);
        return "redirect:/"; // Redirects back to the home page
    }
}