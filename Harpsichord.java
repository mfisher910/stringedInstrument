import java.util.ArrayList;

public class Harpsichord extends StringedInstrument{

    public Harpsichord(){
        this(48);
    }

    public Harpsichord(int numWires){
        super(numWires);
        if(numWires >= 0 && numWires <= 60){
            setWires(numWires);
        }
        else{
            setWires(48);
        }
        //setWires(numWires);

    }

    @Override
    public void setWires(int numWires){
        wires = new ArrayList<>();

        for (int i = 0; i < numWires; i++) {
            addWire(new HarpsichordWire(i)); // need to check on how to do this properly
        }

    }

}
