public class ResidentialConnection extends Connection {
    private double subsidy;
    public ResidentialConnection(String customerName, String meterNo, int units , double subsidy) {
        super(customerName, meterNo, units);
        this.subsidy = subsidy;
        System.out.println("Residential Connection Created" + meterNo);
    }
    public double getSubsidy() {
        return subsidy;
    }
        @Override
        public String getType() {
            return "Residential";
        }
        @Override
        public double calculateBill() {
            return super.calculateBill() - subsidy;
        }
    }


