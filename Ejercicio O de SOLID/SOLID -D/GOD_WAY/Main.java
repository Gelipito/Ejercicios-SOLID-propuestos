package GOD_WAY;

public class Main {

    public static void main(String[] args) {
        
        // We create our specific printers
        IPrinter oldInkjet = new InkjetPrinter();
        IPrinter newLaser = new LaserPrinter();

        // We plug the old printer into the computer
        OfficeComputer myComputer = new OfficeComputer(oldInkjet);
        myComputer.printWork(); 
        // Output: Printing with ink...

        // UPGRADE TIME! 
        // We just pass the new printer into a computer. 
        // We didn't have to rewrite any code inside OfficeComputer!
        OfficeComputer upgradedComputer = new OfficeComputer(newLaser);
        upgradedComputer.printWork(); 
        // Output: Printing fast with lasers...
    }
    
}
