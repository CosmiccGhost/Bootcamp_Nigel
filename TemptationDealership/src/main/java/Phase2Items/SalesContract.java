package Phase2Items;

import org.example.Vehicle;

public class SalesContract extends Contract {

    private double salesTax;
    private double recordingFee;
    private double processingFee;
    private boolean finance;

    public SalesContract(String date, String customerName,
                         String customerEmail, Vehicle vehicleSold,
                         boolean finance) {

        super(date, customerName, customerEmail, vehicleSold);

        this.finance = finance;

        double price = vehicleSold.getPrice().doubleValue();

        this.salesTax = price * 0.05;
        this.recordingFee = 100.00;

        if (price < 10000) {
            this.processingFee = 295.00;
        } else {
            this.processingFee = 495.00;
        }
    }

    @Override
    public double getTotalPrice() {

        double vehiclePrice = getVehicleSold().getPrice().doubleValue();

        return vehiclePrice + salesTax + recordingFee + processingFee;
    }

    @Override
    public double getMonthlyPayment() {

        if (!finance) {
            return 0;
        }

        double totalPrice = getTotalPrice();
        double vehiclePrice = getVehicleSold().getPrice().doubleValue();

        double interestRate;
        int months;

        if (vehiclePrice >= 10000) {
            interestRate = 0.0425;
            months = 48;
        } else {
            interestRate = 0.0525;
            months = 24;
        }

        double monthlyRate = interestRate / 12;

        double monthlyPayment = totalPrice * monthlyRate /
                (1 - Math.pow(1 + monthlyRate, -months));

        return monthlyPayment;


    }

    public double getSalesTax() {
        return salesTax;
    }

    public void setSalesTax(double salesTax) {
        this.salesTax = salesTax;
    }

    public double getRecordingFee() {
        return recordingFee;
    }

    public void setRecordingFee(double recordingFee) {
        this.recordingFee = recordingFee;
    }

    public double getProcessingFee() {
        return processingFee;
    }

    public void setProcessingFee(double processingFee) {
        this.processingFee = processingFee;
    }

    public boolean isFinance() {
        return finance;
    }

    public void setFinance(boolean finance) {
        this.finance = finance;
    }
}