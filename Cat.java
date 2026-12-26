public class Cat extends Animal {
  public static int catCount = 0;

  int appetite;
  boolean isFull;   

  public Cat(String name, int appetite) {
    super(name, 200, 0);
    this.appetite = appetite;
    this.isFull = false; 
    catCount++;
  }

  public void eat(Bowl bowl) {
        if (bowl.decreaseFood(appetite)) {
            isFull = true;
            System.out.println(name + " поел " + appetite + " еды и теперь сыт.");
        } else {
            System.out.println(name + " не стал есть,в миске мало еды, нужно. " + appetite);
        }
    }

  }
