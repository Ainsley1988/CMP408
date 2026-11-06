package imple;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import Model.Product;
import dao.ProductDao;

public class ProductDaoImp  implements ProductDao{

    private final Map<String,Product> products = new HashMap<>();

    @Override
    public Product save(Product product) {


        if(product == null){



            throw new IllegalArgumentException("Product cannot be null");
        }
       

        products.put(product.getSku(), product);
        

        return products.get(product.getSku());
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
