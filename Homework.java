public class Homework {

    public static void main(String[] args) {
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();
        System.out.println(isSumInRange(10, 5));
        numberSign();
        System.out.println(isNegative(-4));
        printString("Кот", 6);
        System.out.println(isLeapYear(2026));
        changeArray();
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
    public static void numberSign(int number) {
          if (number >= 0) {
            System.out.println("Число положительное");
        } 
          else {
            System.out.println("Число отрицательное");
        }
    }

    //Задание 7
    public static boolean isNegative(int number) {
        if (number > 0) {
            return false;
        } 
        else {
            retuen true;
        }
    }

    //Задание 8
    public static void printString(string word, int number) {
        (for int i = 0; i < number; i++) {
        System.out.println(word);
        }

    //Задание 9
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        }
        else if (year % 100 == =) {
            return false;
        }
        else if (year % 4 ==0) {
            return true;
        }
        else {
            retuen false;
        }
    }

    //Задание 10
    public static void changeArray() {
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};

        for (int i = 0; i < array.lenght; i++) {
            if (array[i] == 0) 
            {array [i] == 1;}
            else {array[i] == 0};
        System.out.println();
        }
    }
    
}
