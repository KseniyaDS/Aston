public class Homework {

    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        System.out.println(isSumInRange(10, 5));
    }


    //Задание 1
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    //Задание 2
    public static void checkSumSign() {
        int a = 5;
        int b = 10;
        int sum = a + b;

        if (sum >= 0) {
            System.out.println("Сумма положительная");
        }
        else {
            System.out.println("Сумма отрицательная");
        }
    }

    //Задание 3
    public static void printColor() {
        int value = 5;

        if (value <= 0) {
            System.out.println("Красный");
        }
        else if value <= 100) {
            System.out.println("Желтый");
        }
        else {
            System.out.println("Зеленый");
        }
    }

    //Задание 4
    public static void compareNumbers() {
        int a = 5;
        int b = 10;

        if (a >= b) {
            Sustem.out.println("a >= b");
        }
        else {
            System.out.println("a < b");
        }
    }

    //Задание 5
    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;

        if (sum >=10 && sum <=20) {
            return true;
        }
        else {
            return false;
        }
    }

    //Задание 6
    
}
