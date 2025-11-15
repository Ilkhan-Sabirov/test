public class Product {
    Seller seller;
    String deliveryDate;
    String gettingDate;
    String articule;
    String name;
    double price;
    int count; // Количество копий одного товара
     /*
    Формируется, Оплачен, Доставлен, Получен
    */
    String status;

    Product(Seller seller, String articule, String name, double price) {
        this.seller = seller;
        this.articule = articule;
        this.name = name;
        this.price = price;
        this.deliveryDate = "";
        this.count = 0;
    }

    void setStatus(String status) {
        this.status = status;

    }

    void getProduct(String gettingData) {
        this.gettingDate = gettingData;
        setStatus("Получен");

    }
}
