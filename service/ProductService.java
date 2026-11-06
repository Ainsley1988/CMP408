package service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.ExecutionException;

import Model.Product;
import dao.ProductDao;

public class ProductService implements dao.ProductService {

    private final ProductDao productDao;



    public ProductService(ProductDao productDao){



        this.productDao = productDao;




        
    }




    @Override
    public Product create(Product product) {

        /**
         * Pre-Condition: a valid product with non existing SKU
         * Post-Condition:Returns the newly created Product or return failure i SKU already exist
         * 
         * 
         * 
         * 
         * 
         * 
         * **/
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'create'");
    }



    @Override
    public Product getRequired(String sku) {
        /**
         * Pre-Condition: sku 
         * Post-Condition: Return the product with the requested SKU. Report a failure if it does not exist.
         * 
         * 
         * 
         * **/
       
        

        return productDao.findBySku(sku).orElseThrow(()->
    
        new NoSuchElementException("Production not found with sku:" + sku)
    );

    }



    @Override
    public List<Product> list() {
        /**
         * Pre-Condition: None
         * Post-Condition:Return all products, or an empty list when none exist.
         * 
         * 
         * 
         * **/
        // TODO Auto-generated method stub
        

        return productDao.findAll();
    }



    @Override
    public Product restock(String sku, int quantityToAdd) {

        /**
         * Pre-Condition: SKU and quantityTo add cant be null
         * Post-Condition: return the update Product
         * 
         * 
         * 
         * 
         * **/
        // TODO Auto-generated method stub


        if(quantityToAdd >0){


            throw new IllegalArgumentException(" quanity can not be less than  0 ");


        }
        
        Product restock = getRequired(sku);

        

        int newQuantity = restock.getQuantity() + quantityToAdd;
        restock.setQuantity(newQuantity);




        return restock;


    }



    @Override
    public Product purchase(String sku, int quantityToBuy) {

        /**
         * Pre-Condition: SKU and quanitytoBuy can't be null, quantity can;t be greater than  the avaiable stock
         * Post-Condition: returns the purchased product 
         * 
         * 
         * 
         * 
         * **/
        // TODO Auto-generated method stub


        Product p = getRequired(sku);
        // Validate purchase quantity
    if (quantityToBuy <= 0) {
        throw new IllegalArgumentException(
            "Purchase quantity must be greater than zero"
        );
    }

    // Check available stock
    if (quantityToBuy > p.getQuantity()) {
        throw new IllegalArgumentException(
            "Insufficient stock"
        );
    }


        int nQuantity = p.getQuantity() - quantityToBuy;

        p.setQuantity(nQuantity);
       
        
        return p;
    }



    @Override
    public boolean delete(String sku) {

        /**
         * Pre-Condition: a valud SKU
         * Post-Condition: Return true if a product was removed, or false if it did not exist.
         * 
         * 
         * 
         * **/
        // TODO Auto-generated method stub
        
            

            return productDao.deleteBySku(sku);


    }


    public ProductDao getProduct(){

        return this.productDao;
    }




}
