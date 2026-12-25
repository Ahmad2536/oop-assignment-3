
public class SolarConnection extends ResidentialConnection {
    private int exportedUnits;
    public SolarConnection(String customerName, String meterNo, int units, double subsidy, int exportedUnits) {
        super(customerName, meterNo, units, subsidy);
        this.exportedUnits = exportedUnits;
        System.out.println("olar " + meterNo);
    }
    public int getExportedUnits() {
        return exportedUnits;
    }
    @Override
    public String getType() {
        return "Solar";
    }
    @Override
    public double calculateBill() {
        return super.calculateBill() - (exportedUnits * 20);
    }
}
