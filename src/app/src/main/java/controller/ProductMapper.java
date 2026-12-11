package controller;

import model.Product;

public class ProductMapper {


    public Product toEntity(CreateProductRequest request){

        if(request == null){

            return null;
        }

        return new Product(request.getSku(), request.getName(), request.getPrice(), request.getQuantity());
        
    }

}
