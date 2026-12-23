package com.eslhub;

public class DefaultRenderer implements LabelRenderer {
    @Override
    public String render(Product product) {
        return product.getName() + " | " + product.getPrice() + "원";
    }
}