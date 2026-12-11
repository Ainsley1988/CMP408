package controller;


import java.util.Optional;

import exception.ProductNotFoundException;
import model.Product;
import service.ProductService;



public class ProductController {

    private ProductService service;

    private ProductRequestValidator validationCheck;


    public ProductController(ProductService service){

            this.service = service;

            validationCheck = new ProductRequestValidator();

    }

    public String handleCreate(CreateProductRequest request){


        Optional<String> error = validationCheck.validate(request);



        if(error.isPresent()){

            return error.get();
        }

        


        Product product = new ProductMapper().toEntity(request);


        try{

            return service.create(product).toString();

        }catch(ProductNotFoundException e){

                return e.getMessage();
        }



       
    }


    public String handleGet(String sku){


        Optional <String> error = validationCheck.validateSku(sku);


        if(error.isPresent()){

            return error.get();
        }


        return service.getRequired(sku).toString();
    }


    public String handleList(){

        StringBuilder sb = new StringBuilder();

        for (Product p : service.list()) {
    
            sb.append(p.serialize()).append("\n");
        }
    
        return sb.toString();
    }



    public String handleRestock(String sku,int quantityToAdd){

        Optional<String> error = validationCheck.validateStockRequest(sku, quantityToAdd);



        if(error.isPresent()){


            return error.get();
        }


        return service.restock(sku, quantityToAdd).toString();
    }

    public String handlePurhcase(String sku, int quantityToBuy){


        Optional <String> error = validationCheck.validateStockRequest(sku, quantityToBuy);


        if(error.isPresent()){


            return error.get();
        }


        return service.purchase(sku, quantityToBuy).toString();
    }


    public String handleDelete(String sku){

        Optional <String> error = validationCheck.validateSku(sku);


        if(error.isPresent()){


            return error.get();
        }




        return  String.valueOf(service.delete(sku));
    }


    public ProductService getService(){


        return service;
    }

    

}
