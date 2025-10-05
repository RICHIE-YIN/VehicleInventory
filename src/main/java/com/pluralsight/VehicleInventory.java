package com.pluralsight;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class VehicleInventory {
    static Vehicle[] arr = new Vehicle[20];

    public static void main(String[] args) {
        arr[0] = new Vehicle(5465468, "Ford Explorer", "Red", 45000, 13500);
        arr[1] = new Vehicle(101122, "Toyota Camry", "Blue1", 60000, 11000);
        arr[2] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700);
        arr[3] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500);
        arr[4] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500);
        arr[5] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000);

        listVehicles();
        findVehicleByPrice(16000);
        newVehicle(101127, "Range Rover", "White", 99000, 16000);
        findVehicleByMakeModel("Toyota Camry");
        findVehicleByColor("Red");
    }

    public static void listVehicles() {
        for(int i = 0; i < arr.length; i++) {
            if (arr[i] == null) break;
            System.out.println(i);
            System.out.println("Vechicle ID: " + arr[i].getVehicleId());
            System.out.println("Make and Model: " + arr[i].getMakeModel());
            System.out.println("Color: " + arr[i].getColor());
            System.out.println("Odometer reading: " + arr[i].getOdometerReading());
            System.out.println("Price: " + arr[i].getPrice());
            System.out.println("\n");
        }
    }

    public static int findVehicleByMakeModel(String makeModel) {
        for (int i =0; i < arr.length; i++) {
            if(arr[i] == null) break;

            if(arr[i].getMakeModel().equalsIgnoreCase(makeModel)) {
                System.out.println("Vehicle Found!");
                System.out.println(i);
                System.out.println("Vechicle ID: " + arr[i].getVehicleId());
                System.out.println("Make and Model: " + arr[i].getMakeModel());
                System.out.println("Color: " + arr[i].getColor());
                System.out.println("Odometer reading: " + arr[i].getOdometerReading());
                System.out.println("Price: " + arr[i].getPrice());
                System.out.println("\n");
                return i;
            }
        }
        System.out.println("No vehicles found.");
        return -1;
    }

    public static int findVehicleByPrice(float price) {
        for (int i =0; i < arr.length; i++) {
            if(arr[i] == null) break;

            if(arr[i].getPrice() == price) {
                System.out.println("Vehicle Found!");
                System.out.println(i);
                System.out.println("Vechicle ID: " + arr[i].getVehicleId());
                System.out.println("Make and Model: " + arr[i].getMakeModel());
                System.out.println("Color: " + arr[i].getColor());
                System.out.println("Odometer reading: " + arr[i].getOdometerReading());
                System.out.println("Price: " + arr[i].getPrice());
                System.out.println("\n");
                return i;
            }
        }
        System.out.println("No vehicles found at this price.");
        return -1;
    }

    public static int findVehicleByColor(String color) {
        for (int i =0; i < arr.length; i++) {
            if(arr[i] == null) break;

            if(arr[i].getColor().equalsIgnoreCase(color)) {
                System.out.println("Vehicle Found!");
                System.out.println(i);
                System.out.println("Vechicle ID: " + arr[i].getVehicleId());
                System.out.println("Make and Model: " + arr[i].getMakeModel());
                System.out.println("Color: " + arr[i].getColor());
                System.out.println("Odometer reading: " + arr[i].getOdometerReading());
                System.out.println("Price: " + arr[i].getPrice());
                System.out.println("\n");
                return i;
            }
        }
        System.out.println("No vehicles found.");
        return -1;
    }

    public static Vehicle newVehicle (long vehicleId, String makeModel, String color, int odometerReading, float price) {
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] == null) {
                arr[i] = new Vehicle(vehicleId, makeModel, color, odometerReading, price);
                System.out.println("New vehicle added!");
                System.out.println("Vechicle ID: " + vehicleId);
                System.out.println("Make and Model: " + makeModel);
                System.out.println("Color: " + color);
                System.out.println("Odometer reading: " + odometerReading);
                System.out.println("Price: " + price);
                System.out.println("\n");
                return arr[i];
            }
        }
        return null;
    }

    //    public static int newVehicle (Vehicle[] arr, long vehicleId, String makeModel, String color, int odometerReading, float price) {
    //        for(int i = 0; i < arr.length; i++) {
    //            if(arr[i] == null) {
    //                arr[i] = new Vehicle(vehicleId, makeModel, color, odometerReading, price);
    //                return i;
    //            }
    //        }
    //        return -1;
    //    }
}