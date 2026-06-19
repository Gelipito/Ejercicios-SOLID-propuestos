package God_way;

import java.util.List;

import Bad_way.OfficeMachine;

public  abstract class Printer {
    public abstract void print();

    public static void runDiagnostics(List<ScannerPrinter> machines) {
        for (ScannerPrinter machine : machines) {
            // The manager expects every machine to be able to scan.
            machine.scan(); 
        }}
    
}
