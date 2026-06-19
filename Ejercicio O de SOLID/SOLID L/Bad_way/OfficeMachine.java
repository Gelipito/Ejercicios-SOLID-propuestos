package Bad_way;

import java.util.List;

// The Base Class promises that ALL machines can print and scan.
public class OfficeMachine {

    public static void runDiagnostics(List<OfficeMachine> machines) {
        for (OfficeMachine machine : machines) {
            // The manager expects every machine to be able to scan.
            machine.scan(); 
        }}


    public void print() { 
        System.out.println("Printing test page..."); 
    }
    
    public void scan() { 
        System.out.println("Scanning diagnostic page..."); 
    }

    


}

