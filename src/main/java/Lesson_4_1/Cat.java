package Lesson_4_1;

public class Cat extends Animal{
    private static int catCount = 0;
    private boolean satiety; // сытость

    public Cat(String name) {
        super(name);
        this.satiety = false;
        catCount++;
    }

    @Override
    public void run(int distance) {
        if (distance <= 200) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м. (максимум 200 м.)");
        }
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.getFood() >= amount) {
            bowl.decreaseFood(amount);
            this.satiety = true;
            System.out.println(name + " покушал " + amount + " еды и теперь сыт.");
        } else {
            System.out.println(name + " не стал есть: в миске недостаточно еды (нужно " + amount + ", есть " + bowl.getFood() + ").");
        }
    }

    public boolean isSatiety() {
        return satiety;
    }

    public static int getCatCount() {
        return catCount;
    }
}

