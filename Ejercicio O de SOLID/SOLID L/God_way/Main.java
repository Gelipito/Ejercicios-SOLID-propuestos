package God_way;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

       
 
    
        List<ScannerPrinter> myMachines = new ArrayList<>();
        myMachines.add(new MultiFunctionPrinter());
        //myMachines.add(new SimplePrinter()); //The system does not allow this, because SimplePrinter doesn't do scanning

         // This will crash the entire program when it reaches the SimplePrinter!
        Printer.runDiagnostics(myMachines); 
        
    }
    
}
