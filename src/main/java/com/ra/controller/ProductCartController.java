package com.ra.controller;

import com.ra.model.dto.ProductCartDTO;
import com.ra.model.entity.ProductCart;
import com.ra.service.ProductCartService;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carts")
public class ProductCartController {
    @Autowired
    private ProductCartService productCartService;

    @GetMapping
    public List<ProductCart> getCarts(){
        return productCartService.getProductCarts();
    }

    @PostMapping("/add")
    public String addToCart(@RequestBody ProductCartDTO productCartDTO){
        return productCartService.addToCart(productCartDTO);
    }

    @PutMapping("/edit/{id}")
    public String editCart(@RequestParam("quantity") int quantity, @PathVariable int id){
        return productCartService.updateProductCart(quantity, id);
    }

    @DeleteMapping("/delete/{id}")
    public String deleteCart(@PathVariable int id){
        return productCartService.deleteProductCartById(id);
    }
}
