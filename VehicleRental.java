class VehicleRental{
	int vehicleId;
	String vehicleType;
	double ratePerDay;
	double availableKm;
	boolean isAvailable;
	
	VehicleRental(){
		 vehicleId = 101;
        vehicleType = "Car";
        ratePerDay = 5000;
        availableKm = 300;
        isAvailable = true;
	}
	VehicleRental(int id, String type, double rate, double km, boolean available) {

        vehicleId = id;
        vehicleType = type;
        ratePerDay = rate;
        availableKm = km;
        isAvailable = available;
    }

	String rentVehicle(int days, double estimatedKm) {

        if (isAvailable == false) {
            return "Vehicle is currently unavailable.";
        }
        else if (estimatedKm > availableKm) {
            return "Estimated kilometers exceed available kilometers.";
        }
        else {
            isAvailable = false;
            double totalCost = ratePerDay * days;
            return "Rental confirmed. Total cost: Rs. " + totalCost;
        }
		
    }
	void returnVehicle (double kmUsed){
		availableKm= availableKm-kmUsed;
		isAvailable = true;
		System.out.println("Vehicle returned successfully. Update Available KM: " + availableKm);
        System.out.println("Vehicle Availability: " + isAvailable);
		
	}
	String getVehicleInfo(){
		return "Vehicle ID: " + vehicleId +
               "\nVehicle Type: " + vehicleType +
               "\nRate Per Day: Rs. " + ratePerDay +
               "\nAvailable KM: " + availableKm +
               "\nAvailability: " + isAvailable;
	}
	public static void main(String [] args){
		VehicleRental v1 = new VehicleRental();
		VehicleRental v2 = new VehicleRental(101, "Van", 8000, 500, true);
		
		System.out.println(v1.getVehicleInfo());
        System.out.println();
		
		System.out.println(v1.rentVehicle(3, 180));
        System.out.println();
		
		System.out.println(v1.getVehicleInfo());
        System.out.println();
		
		 System.out.println(v1.rentVehicle(2, 100));

        System.out.println();

        // Return vehicle
        v1.returnVehicle(120);
        System.out.println();

        // Print info after return
        System.out.println(v1.getVehicleInfo());
        System.out.println();

        // Rent again
        System.out.println(v1.rentVehicle(1, 50));
        System.out.println();

        System.out.println(v2.getVehicleInfo());
	}
}