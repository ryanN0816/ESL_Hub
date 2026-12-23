package com.eslhub;

public class Product {
    private final String sku;
    private final String name;
    private final int originalPrice;
    private int price;

    Product(String sku, String name, int price){
        this.sku = sku;
        this.name = name;
        this.originalPrice = price;
        this.price = price;
    }

    public String getSku() {return sku;}
    public String getName() {return name;}
    public int getOriginalPrice() {return originalPrice;}
    public int getPrice() {return price;}

    public boolean isOnSale(){
        return this.price < this.originalPrice;
    }

    public boolean changePrice(int newPrice){
        if(newPrice <0){
            return false;
        }else{
            this.price = newPrice;
            return true;
        }
    }


}


