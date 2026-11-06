package imple;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.lang.classfile.ClassFile.Option;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import Model.Product;
import dao.ProductDao;

public class ProductDaoImpCSV implements ProductDao{






   
    List<Product> products = new ArrayList<>();
   private  String fileName;


    public ProductDaoImpCSV(String fileName){



        this.fileName = fileName;

        parseFile();
        


    } 

    @Override
    public Product save(Product product) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'save'");
    }

    @Override
    public Optional<Product> findBySku(String sku) {
   
        for(Product p:products){
            
            if(p.getSku().equals(sku)){


            return Optional.of(p);


            }

        }


        return Optional.empty();
    }

    @Override
    public List<Product> findAll() {
       


        return products;
    }


//--------------------------------- delete sku ---------------------------------------------//
    @Override
    public boolean deleteBySku(String sku) {
        // TODO Auto-generated method stub


        Optional<Product> product = findBySku(sku);
        
       if(product.isEmpty()){

        return false;
       }

       boolean isRemoved = products.remove(product.get());

       if(isRemoved){

          writeProduct();

          
       }

        return isRemoved;
    }

//---------------------------------------------- get the file name ---------------------------------//
    public String getFileName(){

        return fileName;
    }


    //----------------------------- return list  of products -----------------------------------------//
    public List<Product> getProduct(){



        return products;
    }


//--------------------------------- helper to load data from file --------------------------------------//
    private void parseFile(){

        File file = new File(fileName);

        
        try(BufferedReader buff =  new BufferedReader(new FileReader(file))){



            String line;

            while((line = buff.readLine()) != null){
                Product p  = new Product();
                String [] currentLine = line.split(",");

                p.setSku(currentLine[0]);
                p.setName(currentLine[1]);
                p.setPrices(Double.parseDouble(currentLine[2]));
                p.setQuantity(Integer.parseInt(currentLine[3]));



                products.add(p);
                




            }


        }catch(IOException e){




        }



    }
//------------------------------ helper to write data to file ------------------------------------//
    private void writeProduct(){

            StringBuilder sb = new StringBuilder();



            

            sb.append("SKU,Name,Price,Quantity").append("\n");


            for(Product p :products){


                sb.append(p.toString()).append("\n");


            }



    }

}
