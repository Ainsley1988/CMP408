package entrypoint;

import java.io.File;

import controller.CreateProductRequest;
import controller.ProductController;
import imple.ProductDaoImpCSV;
import service.ProductService;

public class MainApplication {

    private final ProductService service;
    private final ProductController controller;



    public  MainApplication(){
        
        
        File file = new File("src/app/src/main/resources/Product.txt");


        ProductDaoImpCSV dao =
            new ProductDaoImpCSV(file.getAbsolutePath());

        service = new ProductService(dao);
        controller = new ProductController(service);
    }

    public static void main(String [] args){

        MainApplication app = new MainApplication();



        app.demonstrateGetListing();




    }

    private void demonstrateCreate() {

        System.out.println("----------------------------CREATE PRODUCT-------------------------------");

        CreateProductRequest req = new CreateProductRequest();


        req.setSku("SKU010");
        req.setName("XBOX");
        req.setPrice(250.0);
        req.setQuantity(10);

        String response = controller.handleCreate(req);

        System.out.println(response);
    }



    private void demonstrateGetListing(){

        System.out.println("----------------------------Show listing -------------------------------");



        System.out.println(controller.handleList());





    }

    

}
