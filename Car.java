class Car extends Vehicle {
    private boolean hasAirConditioning;
public Car(String vehicleID, String model, double basePricePerDay, boolean hasAirConditioning){
    super(vehicleID, model, basePricePerDay);
    this.hasAirConditioning = hasAirConditioning;
}
@Override
public double calculateTotalCost(int days){
    double total = super.calculateRentalCost(days);
    if(hasAirConditioning){
        total += (500*days);
    }
    return total;
}

}
