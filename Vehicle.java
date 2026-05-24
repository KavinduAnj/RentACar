abstract class Vehicle {
    private String vehicleId;
    private String model;
    private double basePricePerDay;

    public Vehicle(String vehicleId, String model, double basePricePerDay){
        this.vehicleId = vehicleId;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
    }

}
