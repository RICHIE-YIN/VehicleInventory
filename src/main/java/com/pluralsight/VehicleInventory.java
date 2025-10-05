package com.pluralsight;

import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class VehicleInventory {
    static Vehicle[] arr = new Vehicle[20];
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        arr[0] = new Vehicle(5465468, "Ford Explorer", "Red", 45000, 13500);
        arr[1] = new Vehicle(101122, "Toyota Camry", "Blue1", 60000, 11000);
        arr[2] = new Vehicle(101123, "Chevrolet Malibu", "Black", 50000, 9700);
        arr[3] = new Vehicle(101124, "Honda Civic", "White", 70000, 7500);
        arr[4] = new Vehicle(101125, "Subaru Outback", "Green", 55000, 14500);
        arr[5] = new Vehicle(101126, "Jeep Wrangler", "Yellow", 30000, 16000);

//        listVehicles();
//        findVehicleByPrice(16000);
//        newVehicle(101127, "Range Rover", "White", 99000, 16000);
//        findVehicleByMakeModel("Toyota Camry");
//        findVehicleByColor("Red");
        System.out.println("What do you want to do?");
        System.out.println(" 1 - List all vehicles");
        System.out.println(" 2 - Search by make/model");
        System.out.println(" 3 - Search by price range");
        System.out.println(" 4 - Search by color");
        System.out.println(" 5 - Add a vehicle");
        System.out.println(" 6 - Quit");
        System.out.println("Enter your command: ");
        int command = Integer.parseInt(scanner.nextLine());

        switch (command) {
            case 1:
                listAllVehicles();
                break;
            case 2:
                System.out.println("What make and model?");
                String makeModel = scanner.nextLine();
                findVehicleByMakeModel(makeModel);
                break;
            case 3:
                System.out.println("What's your minimum price?");
                float min = Float.parseFloat(scanner.nextLine());
                System.out.println("What's your max price?");
                float max = Float.parseFloat(scanner.nextLine());
                findVehiclesByPrice(min, max);
                break;
            case 4:
                System.out.println("What color are you looking for?");
                String color = scanner.nextLine();
                findVehicleByColor(color);
                break;
            case 5:
                System.out.println("Please enter the vehicle ID");
                long createVehicleID = Long.parseLong(scanner.nextLine());
                System.out.println("Please enter the make and model");
                String createMakeModel = scanner.nextLine();
                System.out.println("Please enter the color");
                String createColor = scanner.nextLine();
                System.out.println("Please enter the odometer reading");
                int createOdometer = Integer.parseInt(scanner.nextLine());
                System.out.println("Please enter the price");
                float createPrice = Float.parseFloat(scanner.nextLine());
                addAVehicle(createVehicleID, createMakeModel, createColor, createOdometer, createPrice);
                break;
            case 6:
                return;
        }
    }

    public static void listAllVehicles() {
        for (int i = 0; i < arr.length; i++) {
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
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == null) break;

            if (arr[i].getMakeModel().equalsIgnoreCase(makeModel)) {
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

    public static void findVehiclesByPrice(float min, float max) {
        Vehicle priceRange[] = new Vehicle[arr.length];
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if(arr[i] == null) break;

            if (arr[i].getPrice() <= max && arr[i].getPrice() >= min) {
                priceRange[count] = arr[i];
                System.out.println("Vehicle Found!");
                System.out.println(arr[i]);
                System.out.println("Vechicle ID: " + priceRange[count].getVehicleId());
                System.out.println("Make and Model: " + priceRange[count].getMakeModel());
                System.out.println("Color: " + priceRange[count].getColor());
                System.out.println("Odometer reading: " + priceRange[count].getOdometerReading());
                System.out.println("Price: " + priceRange[count].getPrice());
                System.out.println("\n");
                count++;
            }
        }
        if (count == 0) {
            System.out.println("Nothing in your price point.");
            return;
        }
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

    public static Vehicle addAVehicle (long vehicleId, String makeModel, String color, int odometerReading, float price) {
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