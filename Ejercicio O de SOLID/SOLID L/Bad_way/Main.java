package Bad_way;

import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        OfficeMachine office=new OfficeMachine();
        List<OfficeMachine> myMachines = new ArrayList<>();
        myMachines.add(new MultiFunctionPrinter());
        myMachines.add(new SimplePrinter()); // We substitute the base class with the child

        // This will crash the entire program when it reaches the SimplePrinter!
        office.runDiagnostics(myMachines);
        
    }
    
}
