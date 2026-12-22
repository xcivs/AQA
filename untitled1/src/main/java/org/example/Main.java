package org.example;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    //1.Метод printThreeWords()
    public static void printThreeWords(){
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }
    //2.Метод checkSumSign()
    public static void checkSumSign(){
        int a = 5;
        int b = -4;
        if (a+b>=0) {
            System.out.println("Сумма положительная");
        }
        else {
            System.out.println("Сумма отрицательная");
        }
    }
    //3.Метод printColor()
    public static void printColor(){
        int value = 101;
        if (value<=0){
            System.out.println("Красный");
        }
        else if (value<=100){
            System.out.println("Жёлтый");
        }
        else {
            System.out.println("Зелёный");
        }
    }
    //4.Метод compareNumbers()
    public static void compareNumbers(){
        int a = 1;
        int b = 1;
        if(a>=b){
            System.out.println("a>=b");
        }
        else {
            System.out.println("a<b");
        }
    }
    //5.Метод checkSum(int a,int b)
    public static boolean checkSum(int a,int b){
        int sum = a+b;
        return sum>=10 && sum<=20;
    }
    //6.Метод checkNumber(int a)
    public static void checkNumber(int a){
        if (a>=0) {
            System.out.println("Передали положительное число");
        }
        else{
            System.out.println("Передали отрицательное число");
        }
    }
    //7.Метод swapTrueFalse(int a)
    public static boolean swapTrueFalse(int a){
        if (a<0)
            return true;
        else
            return false;
    }
    //8.Метод printStrCount(String str,int a)
    public static void printStrCount(String str,int a){
        for (int i = 0; i<a; i++){
            System.out.println(str);
        }
    }
    //9.Метод IsYear(int year)
    public static boolean IsYear(int year){
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    //10.Метод Для замены 0 на 1 в массиве(int year)
    public static void inverseArray(){
        int [] arr = { 1, 1, 0, 0, 1, 0, 1, 1, 0, 0 };
        for (int i = 0;i<arr.length; i++){
            if (arr[i]==1){
                arr[i]=0;
            }
            else {
                arr[i]=1;
            }
        }
        System.out.print("Массив после инверсии: " + java.util.Arrays.toString(arr));
    }

    //11.Метод пустой массив длиной 100
    public static void appendArray() {
        int[] arr = new int[100];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
        }
        System.out.println("Массив заполнен: " + java.util.Arrays.toString(arr));
    }

    //12.Метод массив чисел умножить на 2, если <6
    public static void doubleArray(){
        int [] arr =  {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
        System.out.println("Массив после умножения: " + java.util.Arrays.toString(arr));
    }
    //13.Метод квадратный массив
    public static void plusArray(){
        int [][] arr = new int[5][5];
        for (int i = 0;i<5;i++){
            arr[i][i]= 1;
        }
        for (int i = 0;i<5;i++){
            arr[4-i][i]= 1;
        }
        System.out.println("Двумерный массив:");
        for (int[] row : arr) {
            System.out.println(java.util.Arrays.toString(row));
        }
    }
    //14.Метод массив по len и initialValue
    public static int[] createArray(int len, int initialValue){
        int[] arr = new int[len];
        for (int i = 0; i < len; i++) {
            arr[i] = initialValue;
        }
        return arr;

    }

    public static void main(String[] args) {
        System.out.println("Задача 1\n");

        printThreeWords();

        System.out.println("\nЗадача 2\n");

        checkSumSign();

        System.out.println("\nЗадача 3\n");

        printColor();

        System.out.println("\nЗадача 4\n");

        compareNumbers();

        System.out.println("\nЗадача 5\n");

        System.out.println(checkSum(5,10));

        System.out.println("\nЗадача 6\n");

        checkNumber(0);

        System.out.println("\nЗадача 7\n");

        System.out.println(swapTrueFalse(-1));

        System.out.println("\nЗадача 8\n");

        printStrCount("Hello",3);

        System.out.println("\nЗадача 9\n");

        System.out.println(IsYear(2000));

        System.out.println("\nЗадача 10\n");

        inverseArray();

        System.out.println("\nЗадача 11\n");

        appendArray();

        System.out.println("\nЗадача 12\n");

        doubleArray();

        System.out.println("\nЗадача 13\n");

        plusArray();

        System.out.println("\nЗадача 14\n");

        System.out.println(java.util.Arrays.toString(createArray(10,5)));

        }
    }
