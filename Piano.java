import java.util.ArrayList;

public class Piano extends StringedInstrument{

    public Piano(){
        this(36);
    }

    // constructor to

    public Piano(int numWires){
        super(numWires);
        if(numWires >= 0 && numWires <= 88){
            setWires(numWires);
        }
        else{
            setWires(36);
        }
        //setWires(numWires);
    }

   // @Override
   // private ArrayList<Wire> PianoWire = new ArrayList<>();

    @Override
    public void setWires(int numWires){
        wires = new ArrayList<>();

        for (int i = 0; i < numWires; i++) {
            addWire(new PianoWire(i)); // need to check on how to do this properly
        }

    }

}
