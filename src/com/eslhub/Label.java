package com.eslhub;
// 2. Label: 라벨 (객체가 객체를 갖기)
//
//필드는 String id와 Product product 두 개예요. 생성자와 getter만 만들면 됩니다.
//
//가격은 Label에 복사하지 마세요. Product를 참조하면 상품 가격을 한 번만 바꿔도 라벨 두 개가 모두 새 가격을 보게 돼요.

public class Label {
    String id;
    Product product;

    Label(String id, Product product){
        this.id = id;
        this.product = product;
    }

    public String getId() {return id;}
    public Product getProduct() {return product;}
}
