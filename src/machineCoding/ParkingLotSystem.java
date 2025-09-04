package machineCoding;

import java.util.*;

enum VehicleType {
    CAR, BIKE
}

class Vehicle {
    String vehicleNumber;
    VehicleType type;

    Vehicle(String number, VehicleType type) {
        this.vehicleNumber = number;
        this.type = type;
    }
}

class Slot {
    int number;
    boolean isOccupied;
    Vehicle vehicle;

    Slot(int number){
        this.number = number;
    }

    void park(Vehicle vehicle) {
        this.vehicle = vehicle;
        isOccupied = true;
    }

    void unpark() {
        this.vehicle = null;
        isOccupied = false;
    }
}

class Floor {
    int number;
    List<Slot> slots;

    Floor(int number, int capacity) {
        this.number = number;
        this.slots = new ArrayList<>();
        for (int i = 1; i <= capacity; i++) {
            slots.add(new Slot(i));
        }
    }

    Slot getAvailableSlot() {
        for (Slot s : slots) {
            if (!s.isOccupied) return s;
        }
        return null;
    }
}

class ParkingLot {
    List<Floor> floors;

    ParkingLot(int numFloors, int slotsPerFloor) {
        this.floors = new ArrayList<>();
        for (int i = 1; i <= numFloors; i++) {
            floors.add(new Floor(i, slotsPerFloor));
        }
    }

    boolean parkVehicle(Vehicle vehicle) {
        for (Floor f : floors) {
            Slot s = f.getAvailableSlot();
            if (s != null) {
                s.park(vehicle);
                System.out.println("Parked " + vehicle.vehicleNumber + " at Floor " + f.number + ", Slot " + s.number);
                return true;
            }
        }
        System.out.println("No available slots");
        return false;
    }

    void unparkVehicle(String vehicleNumber) {
        for (Floor f : floors) {
            for (Slot s : f.slots) {
                if (s.isOccupied && s.vehicle.vehicleNumber.equals(vehicleNumber)) {
                    s.unpark();
                    System.out.println("Unparked " + vehicleNumber + " from Floor " + f.number + ", Slot " + s.number);
                    return;
                }
            }
        }
        System.out.println("Vehicle not found.");
    }
}

public class ParkingLotSystem {
    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(2, 2);

        Vehicle v1 = new Vehicle("KA01", VehicleType.CAR);
        Vehicle v2 = new Vehicle("KA02", VehicleType.BIKE);

        lot.parkVehicle(v1);
        lot.parkVehicle(v2);

        lot.unparkVehicle("KA01");
        lot.parkVehicle(new Vehicle("KA03", VehicleType.CAR));
    }
}
