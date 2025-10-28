public class SimulatedWire extends Wire{
    public SimulatedWire(int wireNum){
        super(wireNum, 0.996);
    }

    @Override
    public double generateValue(int indexQueue, int wireLength){
        if(indexQueue % (wireLength/2) < (wireLength/4)){
            return 0.5;
        }
        else{
            return -0.5;
        }
    }

}
