package Phase2Items;

import org.example.Vehicle;

public class LeaseContract extends Contract {

    private double expectedEndingValue;
    private double leaseFee;

    public LeaseContract(String date, String customerName,
                         String customerEmail, Vehicle vehicleSold) {

        super(date, customerName, customerEmail, vehicleSold);

        double vehiclePrice = vehicleSold.getPrice().doubleValue();

        this.expectedEndingValue = vehiclePrice * 0.50;
        this.leaseFee = vehiclePrice * 0.07;
    }
    @Override
    public double getTotalPrice() {

        return expectedEndingValue + leaseFee;

    }

    @Override
    public double getMonthlyPayment() {

        double totalPrice = getTotalPrice();

        double interestRate = 0.04;
        int months = 36;

        double monthlyRate = interestRate / 12;

        double monthlyPayment = totalPrice * monthlyRate /
                (1 - Math.pow(1 + monthlyRate, -months));

        return monthlyPayment;
    }

    public double getExpectedEndingValue() {
        return expectedEndingValue;
    }

    public void setExpectedEndingValue(double expectedEndingValue) {
        this.expectedEndingValue = expectedEndingValue;
    }

    public double getLeaseFee() {
        return leaseFee;
    }

    public void setLeaseFee(double leaseFee) {
        this.leaseFee = leaseFee;
    }
}