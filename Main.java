public class Main {
    public static void main(String[] args) {
        //Задание1
        Dog dogBobik = new Dog("Бобик");
        dogBobik.run(150);
        dogBobik.run(600);
        dogBobik.swim(10);
        dogBobik.swim(35);

        Cat[] cats = new Cat[3];
        cats[0] = new Cat("Барсик", 10);
        cats[1] = new Cat("Мурзик", 15);
        cats[2] = new Cat("Рыжик", 13);

        cats[0].run(100);
        cats[0].swim(5);

        Bowl bowl = new Bowl(20);

        for (int i = 0; i < cats.length; i++) {
            cats[i].eat(bowl);
        }

        System.out.println("Сытость котов после первой кормежки: ");
        for (int i = 0; i < cats.length; i++) {
            System.out.println(cats[i].name + " — сытость: " + cats[i].isFull);
        }

        for (int i = 0; i < cats.length; i++) {
            if (!cats[i].isFull) {
                cats[i].eat(bowl);
            }
        }

        System.out.println("Сытость котов после добавления еды: ");
        for (int i = 0; i < cats.length; i++) {
            System.out.println(cats[i].name + " — сытость: " + cats[i].isFull);
        }

        System.out.println("Всего животных создано: " + Animal.count);
        System.out.println("Всего собак создано: " + Dog.dogCount);
        System.out.println("Всего котов создано: " + Cat.catCount);

        
    //Задание2
     Shape circle = new Circle(5, "Красный", "Чёрный");
        Shape rectangle = new Rectangle(4, 6, "Синий", "Белый");
        Shape triangle = new Triangle(3, 4, 5, "Зелёный", "Жёлтый");

        System.out.print("Круг -> ");
        circle.printInfo();

        System.out.print("Прямоугольник -> ");
        rectangle.printInfo();

        System.out.print("Треугольник -> ");
        triangle.printInfo();
    }
}
