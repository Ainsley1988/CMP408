package dao;

import java.util.List;

import Model.Product;

public interface ProductService {

    public Product create(Product product);

    public Product getRequired(String sku);

    public List<Product> list();

    public Product restock(String sku, int quantityToAdd);

    public Product purchase(String sku, int quantityToBuy);

    public boolean delete(String sku);

}
