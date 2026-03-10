import java.util.Scanner;

public class CarDetails {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String carName;
        String brand;
        double price;

        System.out.print("Enter Car Name: ");
        carName = sc.nextLine();

        System.out.print("Enter Car Brand: ");
        brand = sc.nextLine();

        System.out.print("Enter Car Price: ");
        price = sc.nextDouble();

        System.out.println("\nCar Details");
        System.out.println("Car Name: " + carName);
        System.out.println("Brand: " + brand);
        System.out.println("Price: " + price);

    }
}
