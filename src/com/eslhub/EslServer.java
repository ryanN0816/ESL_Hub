package com.eslhub;

public class EslServer {
        private final Label[] labels = new Label[100];
        private int labelCount = 0;   // 실제로 등록된 개수

        private final LabelRenderer defaultRenderer;
        private final LabelRenderer saleRenderer;
        private final LabelSender sender;

        EslServer(LabelRenderer defaultRenderer, LabelRenderer saleRenderer, LabelSender sender){
            this.defaultRenderer = defaultRenderer;
            this.saleRenderer = saleRenderer;
            this.sender = sender;
        }

        public boolean addLabel(Label label) {
            if(label.length() > labelCount){
                // TODO: 배열이 꽉 찼으면 false
            }else{
                // TODO: 배열에 넣고, 개수를 늘리고, refresh(label) 호출 후 true
            }
        }

        public int changePrice(Product product, int newPrice) {
            if(!product.changePrice(newPrice)){
                return -1;
            }else{
                int updated = 0;   // 갱신에 성공한 개수

                for (int i = 0; i < labelCount; i++) {
                    if (labels[i].id.equals(product.getSku())) {
                        if (refresh(labels[i])) {   // 보내기에 성공하면
                            updated++;
                        }
                    }
                }
                return updated;
            }
            // TODO: product.changePrice()가 실패하면 -1
            // TODO: 등록된 라벨 중 SKU가 같은 것만 refresh
            // TODO: 갱신에 성공한 개수 반환
        }

        private boolean refresh(Label label) {
                Product product = label.getProduct();

                LabelRenderer renderer;
                if (product.isOnSale()) {
                    renderer = saleRenderer;
                } else {
                    renderer = defaultRenderer;
                }

                String screen = renderer.render(product);

                // TODO: sender로 라벨 ID와 screen을 보내고, 그 결과를 return

        }
}