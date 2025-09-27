 
public class TravelCost {
    private double distance, fuelEfficiency, fuelPrice, parkingFee, tollFee;

    public TravelCost(double distance, double fuelEfficiency, double fuelPrice, double parkingFee, double tollFee) {
        this.distance = distance;
        this.fuelEfficiency = fuelEfficiency;
        this.fuelPrice = fuelPrice;
        this.parkingFee = parkingFee;
        this.tollFee = tollFee;
    }

    public double calculateTotalCost() {
        double fuelCost = (distance / fuelEfficiency) * fuelPrice;
        return fuelCost + parkingFee + tollFee;
    }

    public String getFormattedData() {
        return "Distance: " + distance + ", Fuel Price: $" + fuelPrice + ", Total Cost: $" + calculateTotalCost()+ "|||||";
    }
}
