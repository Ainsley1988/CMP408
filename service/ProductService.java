package service;

import dao.ProductDao;

public class ProductService {

    private final ProductDao productDao;



    public ProductService(ProductDao productDao){



        this.productDao = productDao;




        
    }



    public void saveProduct(){


    }


    public void findProduct(){




    }


    public ProductDao getProductDao(){

        return productDao;
    }




}
