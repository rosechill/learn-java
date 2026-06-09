package com.learn.streams;

public class Item {

    private String name;
    private double price;
    private boolean inStock;
    private boolean onSale;

    public Item(String name, double price, boolean inStock, boolean onSale) {
        this.name = name;
        this.price = price;
        this.inStock = inStock;
        this.onSale = onSale;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public boolean isInStock() {
        return inStock;
    }

    public void setInStock(boolean inStock) {
        this.inStock = inStock;
    }

    public boolean isOnSale() {
        return onSale;
    }

    public void setOnSale(boolean onSale) {
        this.onSale = onSale;
    }

    @Override
    public String toString() {
        return "Item{" +
                "name='" + name + '\'' +
                ", price=" + price +
                ", inStock=" + inStock +
                ", onSale=" + onSale +
                '}';
    }
}
