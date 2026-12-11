package controller;

import java.util.Optional;

public class ProductRequestValidator {


  

    public ProductRequestValidator(){}







    public Optional<String> validate(CreateProductRequest request){

        if (request == null) {
            return Optional.of("Request is required");
        }

        Optional<String> error = validateSku(request.getSku());

        if (error.isPresent()) {
            return error;
        }

        if (request.getName() == null || request.getName().isBlank()) {
            return Optional.of("Name cannot be empty");
        }

        if (!Double.isFinite(request.getPrice()) || request.getPrice() <= 0) {
            return Optional.of("Price must be greater than 0");
        }

        return validateQuantity(request.getQuantity());
    }

    public Optional<String> validateSku(String sku) {

        if (sku == null || sku.isBlank()) {
            return Optional.of("SKU cannot be empty");
        }

        return Optional.empty();
    }

    public Optional<String> validateQuantity(int quantity) {

        if (quantity <= 0) {
            return Optional.of("Quantity must be greater than 0");
        }

        return Optional.empty();
    }

    public Optional<String> validateStockRequest(String sku, int quantity) {

        Optional<String> error = validateSku(sku);

        if (error.isPresent()) {
            return error;
        }

        return validateQuantity(quantity);
    }


   

        

}
