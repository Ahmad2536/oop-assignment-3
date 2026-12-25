public class IndustrialConnection extends Connection {
    private int peakUnits;
        public IndustrialConnection(String customerName, String meterNo, int units, int peakUnits) {
            super(customerName, meterNo, units);
            this.peakUnits = peakUnits;
            System.out.println("[Industrial] " + meterNo);
        }
        public int getPeakUnits() {
            return peakUnits;
        }
        @Override
        public String getType() {
            return "Industrial";
        }
        @Override
        public double calculateBill() {
            return super.calculateBill() + (peakUnits * 15);
        }
    }

