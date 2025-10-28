import java.util.ArrayList;

public class StringedInstrument{

    // creating ONE AND ONLY field
    protected ArrayList<Wire> wires = new ArrayList<>();

    // getter for wires

    public ArrayList<Wire> getWires() { return wires;}

    // methods!!!

    // addWire: Given an input Wire, adds the wire to the ArrayList of wires

    public void addWire(Wire wire){
        wires.add(wire);
    }

    // setWires: Given an input number of wires, assign the ArrayList field to a new ArrayList
    // and add Wire objects equal to the number of wires given. Hint: call the addWire method you just created
    //If numWires is 36, then the new wires added should have numbers ranging from 0 to 35.
    // This is so that we start our instrument 1 octave below middle C (1 octave below middle C is represented as wire 0)

    public void setWires(int numWires){
        wires = new ArrayList<>();

        for (int i = 0; i < numWires; i++) {
            addWire(new Wire(i)); // need to check on how to do this properly
        }

    }

    // default constructor

    public StringedInstrument(){
        this.wires = new ArrayList<>();
    }

    // custom constructor that takes an integer as input and sets the wires (using a method above) to the number of wires given

    public StringedInstrument(int numWires){
        this.wires = new ArrayList<>();
        setWires(numWires);
    }

    //strikeWire: takes in a wire number, and if the wire number is between 0 and the number of wires
    // that the instrument has, calls the given wire number’s strike method. Return true if the wire
    // number is valid, otherwise false.

    public boolean strikeWire(int wireNum){
        if(wireNum >= 0 && wireNum < wires.size()){
            wires.get(wireNum).strike();
            return true;
        }
        return false;
    }

    // play doesn't take in anything or return anything just calls methods

    public void play() {
        double sum = calculateSampleFromWires();
        StdAudio.play(sum);
    }

    public double calculateSampleFromWires() {
        double sum = 0.0;
        for(Wire wire: wires){
            sum+=wire.sample();
        }
        return sum;
    }


}
