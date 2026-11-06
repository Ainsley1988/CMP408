package Model;


public class Product{




    private String sku;
    private String name;
    private Double price;
    private int quantity;





    public Product(){}

    public Product(String sku, String name,Double price,int qnty){


        this.sku = sku;
        this.name = name;
        this.price = price;

        this.quantity = qnty;



    }



    public String getSku(){

        return sku;
    }

    public String getName(){

        return name;
    }


    public Double getPrice(){


        return price;
    }

//--------------------------------------- quantity -----------------------//
    public int getQuantity(){


        return  quantity;


    }

//-------------------------- set Prices -------------------------//
    public void setPrices(Double nPrice){

        /**
         * Pre-condition: price can not be null and must be greater than 0
         * Post-conditions: new price is set
         * 
         * 
         * 
         * **/

        if(nPrice < 0){

            return;
        }

        this.price = nPrice;



    }


    public void setQuantity(int nQnty){



        this.quantity = nQnty;






    }

//----------------------------------- set sku -----------------------------------//
    public void setSku(String nSku){

        /**
         * Pre-condition: sku can not be null or blank
         * Post-conditions: new sku is set
         * 
         * 
         * 
         * **/



        this.sku = nSku;
    }

//----------------------------------- set the product name  ---------------------------//
    public void setName(String name){

        /**
         * Pre-condition: name can not be null or blank
         * Post-conditions: new name is set
         * 
         * 
         * 
         * **/



        this.name = name;

    }

    @Override 
    public String toString(){
            
        
        return sku + name + price + quantity;


    }








    
}