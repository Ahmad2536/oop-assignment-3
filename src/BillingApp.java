public class BillingApp {
    public static double totalBill(Connection[] list) {
        double total = 0;
        for (int i = 0; i < list.length; i++) {
            total = total + list[i].calculateBill();
        }
        return total;
    }
    public static void main(String[] args) {
        System.out.println("creating connections ");
        String myName = "Ahmad";
        int lastTwoDigits = 25;
        int residentialUnits = 200 + lastTwoDigits;
        IndustrialConnection industrial = new IndustrialConnection("Noor Mills", "I-401", 1000, 100);
        ResidentialConnection r = new ResidentialConnection(myName, "R-101", residentialUnits, 500);
        CommercialConnection c = new CommercialConnection("Bilal Store", "C-201", 400, 1000);
        SolarConnection s = new SolarConnection("Hina", "S-301", 300, 500, 50);
        Connection[] connections = {r, c, s ,  industrial};
        System.out.println("--- Bills ---");
        for (int i = 0; i < connections.length; i++) {
            connections[i].displayBill();
        }
        System.out.println("Total: Rs. " + totalBill(connections));
        System.out.println("S-301 with late fee: Rs. " + s.calculateBill(200));
    }
}
