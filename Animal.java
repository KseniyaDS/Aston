public class Animal {
  String name;
  int maxRun;
  int maxSwim;

  public static int count = 0;

  public Animal(String name, int maxRun, int maxSwim) {
    this.name = name;
    this.maxRun = maxRun;
    this.maxSwim = maxSwim;
    count++;
  }

  public void run(int distance) {
    if (distance <= maxRun) {
      System.out.println(name + " пробежал " + distance + " м.");
    }
    else {
      System.out.println(name + " не смог пробежать " + distance + " м.");
    }
  }

  public void swim(int distance) {
    if (maxSwim == 0) {
      System.out.println(name + " не умеет плавать.");
    }
    else if (distance <= maxSwim) {
      System.out.println(name + " проплыл " + distance + " м.");
    }
    else {
      System.out.println(name + " не смог проплыть " + distance + " м.");
    }
  }
}
