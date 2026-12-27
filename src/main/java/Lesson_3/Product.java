package Lesson_3;

public class Product {
    String name;
    String productdate;
    String developer;
    String countrydevelop;
    float price;
    boolean reserved;
    public Product (String name,String productdate,
                    String developer,String countrydevelop,float price,boolean reserved){
        this.name = name;
        this.productdate =  productdate;
        this.developer = developer;
        this.countrydevelop = countrydevelop;
        this.price = price;
        this.reserved = reserved;
    }

    public void takeInfo(){
        System.out.print("Товар: " + name + "\n");
        System.out.print("Дата изготовления: " + productdate + "\n");
        System.out.print("Производитель: " + developer + "\n");
        System.out.print("Страна производства: " + countrydevelop + "\n");
        System.out.print("Стоимость: " + price + "\n");
        System.out.print("Статус брони: " + reserved + "\n");
    }
}
