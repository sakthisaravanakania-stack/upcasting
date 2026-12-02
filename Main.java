public class Main {

    public static void main(String[] args) {

        
        Vehicle v1 = new Car();

        Vehicle v2 = new Bike();

      
        System.out.println("Car Rent: " +
                v1.calculateRent());

        System.out.println("Bike Rent: " +
                v2.calculateRent());


       
        Car c1 = (Car) v1;

        c1.showCarType();


        
        String amount = "2500";

        int rent = Integer.parseInt(amount);

        System.out.println("String to int: " + rent);


       
        int a = 100;

        Integer obj = a;

        System.out.println("Autoboxing: " + obj);


       
        Integer b = 200;

        int c = b;

        System.out.println("Auto-unboxing: " + c);


        
        Integer obj2 = Integer.valueOf(300);

        System.out.println("Explicit Boxing: " + obj2);


        
        int num = obj2.intValue();

        System.out.println("Explicit Unboxing: " + num);
    }
}