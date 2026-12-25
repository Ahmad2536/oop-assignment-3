
public class CommercialConnection extends Connection {
    private double shopCharge;
    public CommercialConnection(String customerName, String meterNo, int units, double shopCharge) {
        super(customerName, meterNo, units);
        this.shopCharge = shopCharge;
        System.out.println("[Commercial] " + meterNo);
    }

    public double getShopCharge() {
        return shopCharge;
    }

    @Override
    public String getType() {
        return "Commercial";
    }
    @Override
    public double calculateBill() {
        return super.calculateBill() + shopCharge;
    }
}
