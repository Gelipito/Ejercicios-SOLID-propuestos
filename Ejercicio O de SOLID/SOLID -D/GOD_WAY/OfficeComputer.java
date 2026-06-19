package GOD_WAY;

public class OfficeComputer {
    private IPrinter printer;

    // DEPENDENCY INJECTION: We pass the printer in through the constructor.
    // The computer no longer creates its own printer.
    public OfficeComputer(IPrinter printer) {
        this.printer = printer;
    }

    public void printWork() {
        printer.printDocument(); // It just prints, it doesn't care how!
    }
}
