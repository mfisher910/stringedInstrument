//import Math;

import java.util.LinkedList;
import java.util.Queue;

public class Wire {

    // declaring fields
    private double decayRate;

    private Queue<Double> noteQueue =  new LinkedList<Double>();

    private int wireNum;

    // getters

    public double getDecayRate(){
        return decayRate;
    }

    public Queue<Double> getNoteQueue(){
        return noteQueue;
    }

    public int getWireNum(){
        return wireNum;
    }



    // methods

    public int calculateWireLength(int wireNum){
        double wireLength = (StdAudio.SAMPLE_RATE * Math.pow(2,(22 - Double.valueOf(wireNum))/12 ))/ Double.valueOf(440);
        int intWireLength = (int)wireLength;
        return intWireLength;
    }


    public void buildWire(int buildNum){
        noteQueue =  new LinkedList<Double>();
        for (int i=0; i<buildNum; i++){
            noteQueue.add(0.0);
        }
    }

    // default constructor
    public Wire(){
        int zeroWire = calculateWireLength(0);
        buildWire(zeroWire);
        decayRate = 0.995;
    }

    // convenience constructor

    public Wire(int wireNum){
        int convenienceNum = calculateWireLength(wireNum);
        buildWire(convenienceNum);
        decayRate = 0.995;
    }

    // custom constructor

    public Wire(int wireNum, double decayRateTwo){
        int custNum = calculateWireLength(wireNum);
        buildWire(custNum);
        decayRate = decayRateTwo;
    }

    public double generateValue(int indexQueue, int wireLength){
        double randomVal = Math.random()-0.5;
        return randomVal;
    }

    public void strike(){
        int values = noteQueue.size();
        for(int i=0; i< values; i++){
            noteQueue.remove();
            noteQueue.add(generateValue(i, values));
        }
    }

    public double sample(){
        double number= noteQueue.remove();
        double numberTwo= noteQueue.peek();
        double average= ((number+numberTwo)/2)*decayRate;
        noteQueue.add(average);
        return number;
    }

}
