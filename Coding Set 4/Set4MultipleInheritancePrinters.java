public class Set4MultipleInheritancePrinters {
    interface Printable { void print(); }
    interface Scannable { void scan(); }
    static class MultiFunctionPrinter implements Printable, Scannable {
        @Override public void print() { System.out.println("Multifunction printer is printing."); }
        @Override public void scan() { System.out.println("Multifunction printer is scanning."); }
    }
    static class BasicPrinter implements Printable {
        @Override public void print() { System.out.println("Basic printer is printing."); }
    }
    public static void main(String[] args) {
        Printable basic = new BasicPrinter();
        Printable multiAsPrinter = new MultiFunctionPrinter();
        Scannable multiAsScanner = new MultiFunctionPrinter();
        basic.print();
        multiAsPrinter.print();
        multiAsScanner.scan();
        System.out.println("A Java class can implement multiple interfaces.");
    }
}