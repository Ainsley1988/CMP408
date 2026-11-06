package controller;

import java.security.Provider.Service;
import java.util.Optional;

import Model.Product;
import service.ProductService;

public class ProductController {

    private ProductService service;


    public ProductController(ProductService service){

            this.service = service;

    }

    public String handleCreate(CreateProductRequest request){


        Product product = new ProductMapper().toEntity(request);



        return service.create(product).toString();
    }


    public String handleGet(String sku){


        return service.getRequired(sku).toString();
    }


    public String handleList(){




        return service.list().toString();
    }



    public String handleRestock(String sku,int quantityToAdd){




        return service.restock(sku, quantityToAdd).toString();
    }

    public String handlePurhcase(String sku, int quantityToBuy){



        return service.purchase(sku, quantityToBuy).toString();
    }


    public String handleDelete(String sku){



        return  String.valueOf(service.delete(sku));
    }


    public ProductService getService(){


        return service;
    }

    

}
