import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.File;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import controller.CreateProductRequest;
import controller.ProductController;
import imple.ProductDaoImpCSV;
import model.Product;
import service.ProductService;

@ExtendWith(MockitoExtension.class)
public class CSVProductDAOTest {


    private ProductDaoImpCSV dao;

    private ProductService service;

    private ProductController controller;



    @BeforeEach 
    void setup(){


         dao = new ProductDaoImpCSV("src/main/resources/Product.txt");

         service = new ProductService(dao);

         controller = new ProductController(service);

    }


    @Test 
    void testFindBySku(){


        Product result = service.getRequired("SKU001");

        assertNotNull(result);
        assertEquals("Soap", result.getName());
        assertEquals(2.99, result.getPrice(), 0.001);

        System.out.println("Product found:");
        System.out.println(result);


        
    }


    @Test 
    void testControllerFindBySku(){


        String list = controller.handleList();

        assertNotNull(list);

        System.out.println("List of Product:");
        System.out.println(list);


    }

    // @Test 
    // void testDeleteProduct(){

    // String sku = "SKU006";

    // Optional<Product> product = dao.findBySku(sku);

    // System.out.println("Looking for: " + sku);
    // System.out.println("Product found: " + product.isPresent());

    // assertTrue(product.isPresent(), "Product missing before deletion");

    // String deletedProduct = controller.handleDelete(sku);

    // assertNotNull(deletedProduct);
    // assertTrue(dao.findBySku(sku).isEmpty());

    // System.out.println("Product was deleted:");
    // System.out.println(deletedProduct);



    // }


    @Test 
    void testCreateProduct(){

        CreateProductRequest req = new CreateProductRequest();

        req.setSku("SKU009");
        req.setName("XBOX");
        req.setPrice(250.0);
        req.setQuantity(10);

        // Ensure the product does not already exist
    assertTrue(dao.findBySku(req.getSku()).isEmpty(),"Product already exist");

    // 2. ACT
    String response = controller.handleCreate(req);

    // 3. ASSERT
    Product result = service.getRequired(req.getSku());

    assertNotNull(result,"No Results were found");
    assertEquals(req.getSku(), result.getSku(),"SKU does not match");
    assertEquals(req.getName(), result.getName(),"Name does not match");
    assertEquals(req.getPrice(), result.getPrice(), 0.001,"Price does not match");
    assertEquals(req.getQuantity(), result.getQuantity(),"Quantity does not match");

    System.out.println("Product created successfully:");
    System.out.println(response);
    System.out.println(result.serialize());


    }

    @Test
    void testHandleRestock(){


    }

    @Test 
    void testHandlePurchase(){



    }

   

}
