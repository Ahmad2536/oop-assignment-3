public class Connection {

    private String customerName;
    private String meterNo;
    private int units;

    public Connection(String customerName, String meterNo, int units) {
        this.customerName = customerName;
        this.meterNo = meterNo;
        this.units = units;

        System.out.println("Connection " + meterNo);
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getMeterNo() {
        return meterNo;
    }

    public int getUnits() {
        return units;
    }

    public String getType() {
        return "Basic";
    }

    public double calculateBill() {
        return units * 30;
    }

    public double calculateBill(double lateFee) {
        return calculateBill() + lateFee;

    }

    public void displayBill() {
        System.out.println(
                getType() + " | " +
                        getMeterNo() + " | " +
                        getCustomerName() + " | Units: " +
                        getUnits() + " | Bill: Rs. " +
                        calculateBill()
        );
    }
}