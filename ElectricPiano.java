import java.util.ArrayList;

public class ElectricPiano extends Piano{
    public ElectricPiano(){
        super();
    }

    public ElectricPiano(int numWires){
        super(numWires);
    }

    @Override
    public void setWires(int numWires){
        wires = new ArrayList<>();

        for (int i = 0; i < numWires; i++) {
            addWire(new SimulatedWire(i)); // need to check on how to do this properly
        }

    }

}
