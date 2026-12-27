package Lesson_4_1;

public class Main {
    public static void main(String[] args){
        Dog bobik = new Dog("Бобик");
        Dog sharik = new Dog("Шарик");
        Cat barsik = new Cat("Барсик");
        Cat murzik = new Cat("Мурзик");

        bobik.run(150);
        bobik.run(600);
        bobik.swim(5);
        bobik.swim(15);

        barsik.run(150);
        barsik.run(250);
        barsik.swim(5);

        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());

        System.out.println("\n--- Миска и коты ---");

        Cat[] cats = {
                new Cat("Барсик"),
                new Cat("Мурзик"),
                new Cat("Васька")
        };

        Bowl bowl = new Bowl(20);

        for (Cat cat : cats) {
            cat.eat(bowl, 10);
        }

        System.out.println("\nСытость котов:");
        for (Cat cat : cats) {
            System.out.println(cat.name + ": " + (cat.isSatiety() ? "сыт" : "голоден"));
        }

        System.out.println("Остаток еды в миске: " + bowl.getFood());

        bowl.addFood(30);
        System.out.println("После добавления еды в миске: " + bowl.getFood());

        for (Cat cat : cats) {
            if (!cat.isSatiety()) {
                cat.eat(bowl, 10);
            }
        }

        System.out.println("\nСытость котов после добавления еды:");
        for (Cat cat : cats) {
            System.out.println(cat.name + ": " + (cat.isSatiety() ? "сыт" : "голоден"));
        }
    }


}
