import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import org.mockito.junit.jupiter.MockitoExtension;
import dao.ProductDao;
import exception.ProductNotFoundException;
import model.Product;
import service.ProductService;

@ExtendWith(MockitoExtension.class)
public class ProductTesting {



    @Mock
    private ProductDao productDao;
    
    
    @InjectMocks 
    private ProductService productService;


    @Test
    void testGetProductSuccess(){


        
        // 1. ARRANGE
        Product mockProduct = new Product(
            "1249842Bad", "Soap", 2.99, 10
        );

        when(productDao.findBySku("1249842Bad"))
            .thenReturn(Optional.of(mockProduct));

        // 2. ACT
        Product result = productService.getRequired("1249842Bad");

        System.out.println(result.getName());
        System.out.println(result.getPrice());

        // 3. ASSERT
        assertNotNull(result);
        assertEquals("Soap", result.getName());
        assertEquals(2.99, result.getPrice(), 0.001);

        verify(productDao).findBySku("1249842Bad");




    }

    @Test
    void testProductNotFound() {

            // ARRANGE
        when(productDao.findBySku("123"))
            .thenReturn(Optional.empty());

        // ACT & ASSERT
        ProductNotFoundException exception = assertThrows(
            ProductNotFoundException.class,
            () -> productService.getRequired("123")
        );

        assertEquals(
            "Product not found: 123",
            exception.getMessage()
        );

        System.out.println("Exception successfully caught");
        System.out.println(exception.getMessage());

        verify(productDao).findBySku("123");
    }

    

}
