package imple;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

import Model.Product;
import dao.ProductDao;

public class ProductDaoImp  implements ProductDao{

    @Override
    public Product save(Product product) {
       

        

        return product;
    }

    @Override
    public Optional<Product> findBySku(String sku) {
       
        try{




            return Optional.empty();

        }catch(Exception e){



        }
                return null;

        
        
    }

    @Override
    public List<Product> findAll() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'findAll'");
    }

    @Override
    public boolean deleteBySku(String sku) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'deleteBySku'");
    }

}
