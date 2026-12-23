public class Homework2 {
  public static void main(String[] args) {
    Product[] productsArray = new Product[5]; 

    productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);  
    productsArray[1] = new Product("Pixel 10", "23.12.2024", "Google Corp.", "China", 7541, true);
    productsArray[2] = new Product("iPhone 16", "11.11.2025", "Apple Inc.", "USA", 1000000, false);
    productsArray[3] = new Product("Motorola edhe 16", "01.05.2024", "Motorola Corp.", "China", 63214, true);
    productsArray[4] = new Product("Xiaomi 18 Pro Max", "03.03.2023", "Xiaomi Corp.", "China", 125, false);

    for (int i = 0; i < productsArray.length; i++) {
      productsArray[i].printInfo();
    }
  

  Park park = new Park("Парк Горького");
  Park.Attractions attraction1 = park.new Attractions("Колесо обозрения", "10:00 - 20:00", 45);
  Park.Attractions attraction2 = park.new Attractions("Американские горки", "11:00 - 20:00", 60);

    attraction1.printAttractionsInfo();
    attraction2.printAttractionsInfo();

}
}

class Product {
  String name;
  String productionDate;
  String manufacturer;
  String country;
  int price;
  boolean isBooked;

    public Product(String name, String productionDate, String manufacturer, String country, int price, boolean isBooked) {
      this.name = name;
      this.productionDate = productionDate;
      this.manufacturer = manufacturer;
      this.country = country;
      this.price = price;
      this.isBooked = isBooked;
    }
      public void printInfo() {
        System.out.println(name + ", " + productionDate + ", " + manufacturer + ", " + country + ", " + price + ", " + isBooked);
      }
    
}

class Park {
    String parkName;

      public Park(String parkName) {
        this.parkName = parkName;
      }

    class Attractions {
        String attractionName;
        String workingTime;
        int price;

      public Attractions(String attractionName, String workingTime, int price) {
      this.attractionName = attractionName;
      this.workingTime = workingTime;
      this.price = price;
      }
      public void printAttractionsInfo() {
      System.out.println(attractionName + ", " + workingTime + ", " + price);
    }
    }
}
