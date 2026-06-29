abstract class Vehicle {
    private String vehicleId;
    private String model;
    private double basePricePerDay;

    public Vehicle(String vehicleId, String model, double basePricePerDay){
        this.vehicleId = vehicleId;
        this.model = model;
        this.basePricePerDay = basePricePerDay;
    }

    public String getVehicleId(){return vehicleId;}
    public String getModel(){return model;}
    public double getBasePricePerDay(){return basePricePerDay;}
    public void setBasePricePerDay(double basePricePerDay){
        if(basePricePerDay>=0){
            this.basePricePerDay = basePricePerDay;
        }else{
            System.out.println("Price cannot be negative!");
            this.basePricePerDay = 0;
        }
    }
    public double calculateRentalCost(int days) {
        return this.basePricePerDay * days;
    }



}
