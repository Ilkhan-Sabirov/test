public class Order {
    // Максимальное количество заказов в заказе

    int CAPACITY = 10;
    private int productsCount = 0;

    int number;
    Customer customer;
    String deliveryPoint;
    String orderDate;
    double summ;
    private Product[] products = new Product[CAPACITY];

    /*
    Формируется, Оплачен, Закрыт
    */
    String status;

    public Product[] getProducts() {
        Product[] result = new Product[productsCount];
        for (int i = 0; i < productsCount; ++i) {
            result[i] = products[i];
        }
        return result;
    }

    Order(int number, Customer customer, String deliveryPoint, String orderDate) {
        this.number = number;
        this.customer = customer;
        this.deliveryPoint = deliveryPoint;
        this.orderDate = orderDate;
    }

    void payment() {
        for (int i = 0; i < productsCount; i++) {
            products[i].setStatus("Оплачен");
        }
        this.status = "Оплачен";
    }

    void changeProductCount(Product product, int count) {
        for (int i = 0; i < productsCount; i++) {
            if (products[i].articule.equals(product.articule)) {
                if (count > 0) {  // Изменяем товар
                    products[i].count = count;
                }
                else { // Удаляем товар
                    products[i] = products[productsCount - 1];
                    products[productsCount - 1] = null;
                    productsCount--;
                }
                return;
            }
        }
        // Товар не нашёлся, добавляем
        products[productsCount] = product;
        products[productsCount].count = count;
        productsCount++;
    }

    void getProduct(Product product, String gettingData) {
        product.getProduct(gettingData);
        boolean isAllGetting = true;

        for (int i = 0; i < productsCount; i++) {
            if (!(products[i].status.equals("Получен"))) {
                isAllGetting = false;
                break;
            }
        }
        if (isAllGetting) {
            this.status = "Закрыт";
        }
    }

    public String toString() {
        return "Заказ № " + number + ", покупатель " + customer.name;
    }
}
