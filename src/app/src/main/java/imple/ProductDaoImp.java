package imple;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import dao.ProductDao;
import model.Product;

public class ProductDaoImp  implements ProductDao{

    private final Map<String,Product> products;




    public ProductDaoImp(Map<String,Product> productList){

        products = productList;

    }

    @Override
    public Product save(Product product) {


        if(product == null){



            throw new IllegalArgumentException("Product cannot be null");
        }

        // check if product 
       

        products.put(product.getSku(), product);
        

        return product;
    }

    @Override
    public Optional<Product> findBySku(String sku) {
       
       


        return Optional.ofNullable(products.get(sku));


        
        
    }

    @Override
    public List<Product> findAll() {
        
        List <Product> p  = new ArrayList<>(products.values());

        return p;
    }

    @Override
    public boolean deleteBySku(String sku) {
       

       
        


        return products.remove(sku) != null;
    }

}
