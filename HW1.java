public class Homework {

    public static void main(String[] args) {
        // Вызываем методы с 1 по 14 по очереди
        printThreeWords();
        checkSumSign();
        printColor();
        compareNumbers();

        System.out.println(isSumInRange(10, 5));
        printNumberSign(-5);
        System.out.println(isNegative(-3));
        printString("Привет", 3);
        System.out.println(isLeapYear(2024));

        changeArray();
        fillArray();
        multiplyArray();
        fillDiagonal();

        int[] resultArray = createArray(5, 7);
        for (int i = 0; i < resultArray.length; i++) {
            System.out.print(resultArray[i] + " ");
        }
    }

    // 1. Вывести три слова в столбец
    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    // 2. Проверить сумму двух чисел
    public static void checkSumSign() {
        int a = 5;
        int b = 10;
        int sum = a + b;

        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    // 3. Вывести цвет в зависимости от числа
    public static void printColor() {
        int value = 50;

        if (value <= 0) {
            System.out.println("Красный");
        } else if (value <= 100) {
            System.out.println("Желтый");
        } else {
            System.out.println("Зеленый");
        }
    }

    // 4. Сравнить два числа
    public static void compareNumbers() {
        int a = 10;
        int b = 20;

        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    // 5. Проверить, что сумма от 10 до 20 включительно
    public static boolean isSumInRange(int a, int b) {
        int sum = a + b;

        if (sum >= 10 && sum <= 20) {
            return true;
        } else {
            return false;
        }
    }

    // 6. Напечатать, положительное число или отрицательное
    public static void printNumberSign(int number) {
        if (number >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    // 7. Вернуть true, если число отрицательное, и false, если положительное
    public static boolean isNegative(int number) {
        if (number < 0) {
            return true;
        } else {
            return false;
        }
    }

    // 8. Напечатать строку указанное количество раз
    public static void printString(String word, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(word);
        }
    }

    // 9. Проверить, високосный ли год
    public static boolean isLeapYear(int year) {
        if (year % 400 == 0) {
            return true;
        } else if (year % 100 == 0) {
            return false;
        } else if (year % 4 == 0) {
            return true;
        } else {
            return false;
        }
    }

    // 10. Заменить в массиве 0 на 1, а 1 на 0
    public static void changeArray() {
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                arr[i] = 1;
            } else {
                arr[i] = 0;
            }
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 11. Заполнить массив длиной 100 числами от 1 до 100
    public static void fillArray() {
        int[] arr = new int[100];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = i + 1;
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 12. Числа меньше 6 умножить на 2
    public static void multiplyArray() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] = arr[i] * 2;
            }
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }

    // 13. Заполнить диагональ квадратного массива единицами
    public static void fillDiagonal() {
        int[][] arr = new int[4][4];

        for (int i = 0; i < arr.length; i++) {
            arr[i][i] = 1;
        }

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr.length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    // 14. Создать массив длиной len со значениями initialValue
    public static int[] createArray(int len, int initialValue) {
        int[] arr = new int[len];

        for (int i = 0; i < arr.length; i++) {
            arr[i] = initialValue;
        }

        return arr;
    }
}
