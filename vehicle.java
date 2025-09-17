
public class vehicle {

    static double registrationfees = 5000;
    String ownerName;
    String vehicleType;

    public vehicle(String ownerName, String vehicleType) {
        this.ownerName = ownerName;
        this.vehicleType = vehicleType;
    }

    public void displayVehicleDetails() {
        System.out.println("Owner Name: " + ownerName);
        System.out.println("Vehicle Type: " + vehicleType);
        System.out.println("Registration Fee: ₹" + registrationfees);
    }

    void updateRegistrationFee(double newFee) {
        registrationfees = newFee;
        System.out.println("updated new registration fees:" + registrationfees);
    }

    public static void main(String[] args) {
        vehicle v1 = new vehicle("ishika", "Car");
        vehicle v2 = new vehicle("ishu", "Bike");

        v1.displayVehicleDetails();
        v2.displayVehicleDetails();
        v1.updateRegistrationFee(6000);

    }
}
