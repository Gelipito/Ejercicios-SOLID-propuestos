package BAD_WAY;

public class OfficeComputer {
    
private InkjetPrinter printer;

    public OfficeComputer() {
        // VIOLATION: The computer is hardcoding its own dependency!
        // It is permanently glued to the InkjetPrinter.
        this.printer = new InkjetPrinter();
    }

    public void printWork() {
        printer.printDocument();
    }
}
