package com.eslhub;

public class Main {
    public static void main(String[] args) {
        Product lip = new Product("A001", "립틴트 03호", 15000);
        LabelSender sender = new ConsoleLabelSender();   // 인터페이스 타입으로 받기

        sender.send("LBL-01", lip.getName() + "  " + lip.getPrice() + "원");
        lip.changePrice(11900);                          // 세일 시작
        sender.send("LBL-01", lip.getName() + "  " + lip.getPrice() + "원");
    }
}