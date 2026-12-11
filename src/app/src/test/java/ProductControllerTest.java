import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import controller.CreateProductRequest;
import controller.ProductController;
import model.Product;
import service.ProductService;

@ExtendWith (MockitoExtension.class)
public class ProductControllerTest {


    @Mock 
    private ProductService service;


    @InjectMocks 
    private  ProductController controller;


     @Test
    void testCreateProduct(){

        Product mockProduct = new Product(
            "1249842Bad", "Soap", 2.99, 10
        );

        CreateProductRequest req = new CreateProductRequest();

        req.setSku("1249842Bad");
        req.setName("Soap");
        req.setPrice(2.99);
        req.setQuantity(10);

       

        when(service.create(any(Product.class))).thenReturn(mockProduct);


       String response = controller.handleCreate(req);


        ArgumentCaptor<Product> captor =
        ArgumentCaptor.forClass(Product.class);

        verify(service).create(captor.capture());

        Product result = captor.getValue();

        assertEquals(req.getSku(), result.getSku());
        assertEquals(req.getName(), result.getName());
        assertEquals(req.getPrice(), result.getPrice(), 0.001);
        assertEquals(req.getQuantity(), result.getQuantity());

        System.out.println("Product mapped successfully");
        System.out.println(response);





    }

}
