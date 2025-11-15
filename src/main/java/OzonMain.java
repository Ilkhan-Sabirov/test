public class OzonMain {
    public static void main(String[] args) {
        Customer customer = new Customer("i1241521552","Ilkhan");

        Seller nike = new Seller("Nike");
        Seller adidas = new Seller("Adidas");

        Product p0 = new Product(nike, "001","Кроссовки Найк", 130000);
        Product p1 = new Product(nike, "002","Кроссовки Найк размер 40", 130000);
        Product p2 = new Product(adidas, "022","Кроссовки Адидас", 130000);
        Product p3 = new Product(nike, "024","Футболка Адидас", 130000);

        Order order = new Order(1,customer, "Казань, Кремлёвская 35", "8.11.2025");

        order.changeProductCount(p0,2);
        order.changeProductCount(p1,10);
        order.changeProductCount(p2,1);
        order.changeProductCount(p3,5);

        System.out.println(order);

        order.changeProductCount(p1,0);

        System.out.println(order);

        order.changeProductCount(p2,6);

        order.changeProductCount(p3,0);

        order.changeProductCount(p1,2);

        order.payment();

        order.getProduct(p2,"9.11.2025");

        System.out.println(order);
    }
}
