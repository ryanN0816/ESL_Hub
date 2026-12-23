package com.eslhub;

public class SaleRenderer implements LabelRenderer {
    @Override
    public String render(Product product) {
        return "[SALE] " +product.getName() + " | " + product.getOriginalPrice() + "원 -> " + product.getPrice() + "원";
    }
}