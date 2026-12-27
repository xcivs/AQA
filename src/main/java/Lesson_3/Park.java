package Lesson_3;

public class Park {

    public class Attraction {
        String nameA;
        String timework;
        float priceA;

        public Attraction(String name, String timework, float price) {
            this.nameA = name;
            this.timework = timework;
            this.priceA = price;
        }

        public void takeInfoAtt() {
            System.out.print("Аттракцион :" + nameA + "\n");
            System.out.print("Время работы : " + timework + "\n");
            System.out.print("Стоимость : " + priceA + "\n");
        }
    }
}
