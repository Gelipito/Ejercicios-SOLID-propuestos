package Bad_way;

public class SimplePrinter extends OfficeMachine {

    @Override
    public void print() {
        // TODO Auto-generated method stub
        super.print();
    }

    @Override
    public void scan() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Error: Hardware not found!");
    }
    
    
}
