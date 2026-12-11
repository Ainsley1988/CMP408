package imple;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import dao.ProductDao;
import exception.DataAccessException;
import model.Product;

public class ProductDaoImpCSV implements ProductDao{



   






   
    List<Product> products = new ArrayList<>();
   

    File directory;


    public ProductDaoImpCSV(String fileName){



        this(new File(fileName));

       
        


    } 


    public ProductDaoImpCSV(File d){


        directory = d;

        parseFile();
        
    }

    public ProductDaoImpCSV(File directory,String fileName){


        this(new File(directory,fileName));
    }


//---------------------------------- save product ------------------------------//
    @Override
    public Product save(Product product) {
        
            if(product == null){


                    return null;
            }

          

            for(int i=0; i< products.size();i++){

              Product  p = products.get(i);


                if(p.getSku().equals(product.getSku())){

                    products.set(i, p);


                    writeProduct();

                    return products.get(i);


                    



                    

                }



            }


            products.add(product);

            writeProduct();




            return product;
        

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
//--------------------------------------------------//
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
   

    //----------------------------- return list  of products -----------------------------------------//
    public List<Product> getProduct(){



        return products;
    }


//--------------------------------- helper to load data from file --------------------------------------//
    private void parseFile(){


        

       
        
        try(BufferedReader buff =  new BufferedReader(new FileReader(directory))){

            buff.readLine();

            String line;

            while((line = buff.readLine()) != null){
                Product p  = new Product();
                

                p.tokenize(line);



                products.add(p);
                




            }


        }catch(DataAccessException e){



         throw new DataAccessException("File not found at" + directory, e);
          


        }catch(IOException e){


            throw new UncheckedIOException("Could not read file"+ directory,e);
            


        }



    }
//------------------------------ helper to write data to file ------------------------------------//
    private void writeProduct(){

            StringBuilder sb = new StringBuilder();



            

            sb.append("SKU,Name,Price,Quantity").append("\n");


            for(Product p :products){


                sb.append(p.serialize()).append("\n");


            }


            try(BufferedWriter buff = new BufferedWriter(new FileWriter(directory,false))){



                buff.write(sb.toString());

            }catch(IOException e){


                throw new UncheckedIOException("Could not write to file" + directory.getAbsolutePath(),e);
            }



    }

}
