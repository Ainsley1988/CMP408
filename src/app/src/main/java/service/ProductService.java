package service;

import java.util.List;
import dao.ProductDao;
import dao.ProductServiceDAO;
import exception.ProductNotFoundException;
import exception.QuantityMaxException;
import model.Product;



public class ProductService implements ProductServiceDAO {



    ProductDao dao;

    public ProductService(ProductDao data){


        dao = data;





    }

    @Override
    public Product create(Product product) {


        

                
                    if(dao.findBySku(product.getSku()).isPresent()){

                        throw new ProductNotFoundException("Product already exist");

                    }



        return  dao.save(product);
    }

    @Override
public Product getRequired(String sku) {

    return dao.findBySku(sku).orElseThrow(
        () -> new ProductNotFoundException("Product not found: " + sku)
    );
}

    @Override
    public List<Product> list() {
        


        return dao.findAll();
    }

    @Override
    public Product restock(String sku, int quantityToAdd) {

            if( quantityToAdd <= 0){

            throw new  QuantityMaxException("Quantity cannot be 0");


            }

        Product p = getRequired(sku);

        int currentQuant = p.getQuantity();
    
        p.setQuantity(currentQuant + quantityToAdd);
    
        return dao.save(p);


        
    }

    @Override
    public Product purchase(String sku, int quantityToBuy) {



        if(quantityToBuy < 0){
           

            throw new QuantityMaxException("Quanity cannot be  0");


        }
       
                 Product  p =  getRequired(sku);

                 int currentQuant = p.getQuantity();


                 if(quantityToBuy > currentQuant){


                    throw new QuantityMaxException("Quantity can not be more than inventpry");



                 }
                
                 p.setQuantity(currentQuant - quantityToBuy);

            

            return dao.save(p);
    }

    @Override
    public boolean delete(String sku) {



        if(!dao.findBySku(sku).isPresent()){

            throw new ProductNotFoundException("Product does not exist");

        }



       



        return dao.deleteBySku(sku);
    }




}
