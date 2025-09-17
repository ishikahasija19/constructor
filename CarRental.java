
public class CarRental {

    String customerName;
    String carModel;
    int rentalDays;
    int costPerDay;
    int totalCost;

    CarRental() {
        this.customerName = "Unknown";
        this.carModel = "Unknown";
        this.rentalDays = 0;
        this.totalCost = 0;
    }

    CarRental(String customerName, String carModel, int rentalDays) {
        this.customerName = customerName;
        this.carModel = carModel;
        this.rentalDays = rentalDays;
        this.totalCost = rentalDays * costPerDay;
    }

    void display() {
        System.out.println("Customer Name: " + customerName);
        System.out.println("Car Model: " + carModel);
        System.out.println("Rental Days: " + rentalDays);
        System.out.println("Total Cost: ₹" + totalCost);
    }

    public static void main(String[] args) {
        CarRental rental1 = new CarRental("ishika", "creta", 5);
        rental1.display();
    }
}
