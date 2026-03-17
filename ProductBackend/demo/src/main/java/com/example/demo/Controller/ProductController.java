package com.example.demo.Controller;

import com.example.demo.Model.Product;
import com.example.demo.Service.ProductService;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@RequestMapping("/api")
@CrossOrigin
public class ProductController {

    @Autowired
    private ProductService service;

    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return ResponseEntity.ok(service.getAllProducts());
    }

    @GetMapping("/product/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable int id){

        Product product = service.getProductById(id);

        if(product == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(product);
    }

    @PostMapping(value="/product", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> addProduct(
            @RequestPart("product") String productJson,
            @RequestPart("imageFile") MultipartFile imageFile) throws IOException, IOException {

        ObjectMapper mapper = new ObjectMapper();
        Product product = mapper.readValue(productJson, Product.class);

        Product saved = service.addProduct(product, imageFile);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    @PutMapping(value="/product/{id}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<?> updateProduct(
            @PathVariable int id,
            @RequestPart("product") String productJson,
            @RequestPart(value="imageFile",required=false) MultipartFile imageFile){

        try{

            ObjectMapper mapper = new ObjectMapper();
            Product product = mapper.readValue(productJson,Product.class);

            Product existing = service.getProductById(id);

            if(existing == null)
                return ResponseEntity.notFound().build();

            if(imageFile != null && !imageFile.isEmpty()){
                product.setImageData(imageFile.getBytes());
                product.setImageType(imageFile.getContentType());
            }else{
                product.setImageData(existing.getImageData());
                product.setImageType(existing.getImageType());
            }

            Product updated = service.updateProduct(id,product);

            return ResponseEntity.ok(updated);

        }catch(Exception e){
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Update failed");
        }
    }

    @DeleteMapping("/product/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable int id){

        Product product = service.getProductById(id);

        if(product == null)
            return ResponseEntity.notFound().build();

        service.deleteProduct(id);

        return ResponseEntity.ok("Product Deleted");
    }

    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){

        return ResponseEntity.ok(service.searchProducts(keyword));
    }

    @GetMapping("/product/{id}/image")
    public ResponseEntity<byte[]> getImage(@PathVariable int id){

        Product product = service.getProductById(id);

        if(product == null || product.getImageData() == null)
            return ResponseEntity.notFound().build();

        String type = product.getImageType();

        if(type == null)
            type = "image/jpeg";

        return ResponseEntity.ok()
                .contentType(MediaType.valueOf(type))
                .body(product.getImageData());
    }
}