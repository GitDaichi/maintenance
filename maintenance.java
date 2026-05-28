


public class maintenance {

    String name;
    int odometer;
    String brand;

    public maintenance(String name, int odometer, String brand){
        this.name = name;
        this.odometer = odometer;
        this.brand = brand;
    }

    public void sound(){
        System.out.println("Broom Broom");
    }

    public static void main(String[] args) {
        maintenance maintain = new maintenance("B-wan", 51000, "Honda");

        System.out.println(maintain.name);
        System.out.println(maintain.odometer);
        System.out.println(maintain.brand);
        maintain.sound();
    }
}


