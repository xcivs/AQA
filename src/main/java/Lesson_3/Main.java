package Lesson_3;

public class Main {
    public static void main(String[] args){
        Product[] arrayProd = new Product[5];
        arrayProd[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        arrayProd[1] = new Product("iPhone 16 Pro", "10.01.2025",
                "Apple Inc.", "USA", 1299, false);
        arrayProd[2] = new Product("Xiaomi 15", "15.12.2024",
                "Xiaomi Corp.", "China", 899, true);
        arrayProd[3] = new Product("Sony Xperia 1 VI", "20.11.2024",
                "Sony", "Japan", 1099, false);
        arrayProd[4] = new Product("Google Pixel 9", "05.03.2025",
                "Google LLC", "USA", 999, true);

        for (Product product : arrayProd) {
            product.takeInfo();
            System.out.print("\n");
        }

        Park park = new Park();


        Park.Attraction a1 = park.new Attraction("Колесо обозрения", "10:00-22:00", 500);
        Park.Attraction a2 = park.new Attraction("Американские горки", "11:00-21:00", 800);
        Park.Attraction a3 = park.new Attraction("Комната страха", "12:00-20:00", 400);

        a1.takeInfoAtt();
        a2.takeInfoAtt();
        a3.takeInfoAtt();
    }

}
