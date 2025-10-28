public class PianoWire extends Wire{

    public PianoWire(int wireNum){
        super(wireNum, 0.996);
    }

    @Override
    public double generateValue(int indexQueue, int wireLength){
        double newGen = Math.sin((indexQueue/(Math.PI*wireLength/2)) - 0.5);
        return newGen;
    }

}
