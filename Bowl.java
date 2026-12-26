public class Bowl {
  int food;

  public Bowl(int food) {
    this.food = food;
  }

  public boolean decreaseFood(int appetite) {
    if (food >= appetite) {
        food = food - appetite;
        return true;
    }
    else {
      return false;
    }
  }

  public void addFood(int amount) {
    if (amount > 0) {
      food = food + amount;
      System.out.println("В миску добавили " + amount + " еды. Теперь в миске: " + food);
    }
  }
}
