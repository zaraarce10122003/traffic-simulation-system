package trafficSimulator;

import java.io.*;
import java.util.*;

import graphs.*;

/* TrafficSimulator
 *
 * Stores the traffic simulation data from a given input file 
 */
public class TrafficSimulator
{
    private Graph<Integer> roadGraph;                       /* graph representing the road network */
    private HashMap<Pair<Integer,Integer>, Road> roadMap;   /* map a pair of intersections (from, to) to the associated Road */
    private ArrayList<Road> roadArray;                      /* array of the roads of the graph in the sequence they were added to the graph */
    private PriorityQueue<Event> eventsPriorityQueue;       /* priority queue of events where the priority represents the time the event will occur */
    private int currentTimeStep = 0;                        /* current time step */
    /* TODO: Add any additional variables you need.  E.g.: */
    /* number of intersections */
    /* number of roads */
    /* track the total number cars */
    /* track the number of cars still active in the simulation */
    /* track the max steps any car takes to reach its destination */
    /* track the total number steps the cars took to reach their destination */
    /* ... */

    /* TO BE COMPLETED BY YOU
     * Fill in your name in the function below
     */  
    public static void printName( )
    {
        /* TODO : Fill in your name */
        System.out.println("This solution was completed by:");
        System.out.println("<student name>");
        System.out.println("<student name #2 (if no partner write \"N/A\")>");
    }

    /* Reads the traffic simulation data in the file fileName
     */
    public TrafficSimulator( String fileName )
    {
        /* TODO: Open the fileName */

        /* TODO: Read in the number of intersections and roads */

        System.out.println("The roads:");
        /* TODO: Read the incoming roads */

        System.out.println("The add car events:");
        /* TODO: Read in the add car events */

        System.out.println("The road closure/resolved events:");
        /* TODO: Read in the road closure events */  
        
    }

    /* Returns true if the simulation needs to run for at least one more step.  Conditions to check:
     *  - There are more events to process
     *  - The number of active cars is > 0 
     */    
    public boolean hasNextStep(  ){
        if( currentTimeStep<100 /* TODO: temporary condition used here to ensure your code eventually stops.  Replace it with the corrected condition. */ ) {
            simulateNextStep(  );
            return true;
        }
        else {
            printSummary(  );
            return false;
        }
    }

    /* Simulate the next step of the simulation.
     */        
    private void simulateNextStep(  ){

        /* TODO: Print the step number */

        /* TODO: Check for events for this time step */

        /* TODO: Print the contents of each road (use the provided function ``printRoad") */

        /* TODO: (1) - For every road, move cars onto the end of the road */

        /* TODO: (2) - For every road, move cars on the road forward */

        /* TODO: (3) - For every road, move try to move the front car through the intersection */

        /* add 1 to the number of time steps so far */
        currentTimeStep++;
       
    }    

    /* Print the average and maximum number of time steps.
     */
    private void printSummary(  ){
        /* TODO */
        
    }   
}

/* Road
 *
 * Stores the information associated with a road
 */
class Road
{
    public static final boolean PRINT_ROADS = true;  //JESS: Set this to false to skip printing the roads (makes the output much shorter!)

    /* intersections this road starts from and moves to */
    int from;
    int to;

    /* information used to record/update whether the light at the end of this road is green or red */
    int greenOn;
    int greenOff;
    int cycleReset;

    /* array of cars associated with this road */
    Car roadContents[];

    /* cars waiting to enter this road */
    Queue<Car> waitingCars;

    /* number of active closure events waiting to be resolved */
    int numClosureEvents;

    /* provided code
     * constructor for a Road
     * 
     * Call this function to create a new road from the data you read in and to print it out
     */
    public Road( int from, int to, int length, int greenOn, int greenOff, int cycleReset ){
        roadContents = new Car[length];

        for( int i=0; i<roadContents.length; i++ )
            roadContents[i] = null;	//Initially each location on the road is empty

        this.from    = from;
        this.to      = to;

        this.greenOn    = greenOn;
        this.greenOff   = greenOff;
        this.cycleReset = cycleReset;
        waitingCars = new LinkedList<Car>();
        this.numClosureEvents = 0;

        //Print the created Road:
        System.out.printf(this.toString());
    }

    /* provided code
     * Print the road contents and traffic light based on the given curTimeStep
     */  
    public void printRoad( int curTimeStep ){
        if( PRINT_ROADS ){
            System.out.println( "Cars on the road from "+from+" to "+to+":");
            for( int i=0; i<roadContents.length; i++ ){
                if( roadContents[i]==null )
                    System.out.print( "- " );
                else
                    System.out.print( roadContents[i].getDestination()+" " );
            }

            if( greenLight(curTimeStep) )
                System.out.print( "(GREEN light" );
            else
                System.out.print( "(RED light" );

            if( this.numClosureEvents==0 )
                System.out.println( ")" );
            else if( this.numClosureEvents>0 )
                System.out.println( " - The number of unresolved road closure events = "+this.numClosureEvents+")" );
            else
                System.out.println( " - ERROR there are "+this.numClosureEvents+" unresolved closure events)" );
        }
    }

    /* provided code
     * Determine the light color for the given time step
     */   
    public boolean greenLight( int curTimeStep ){   
        return greenOn <= curTimeStep%cycleReset && curTimeStep%cycleReset < greenOff;
    }

    /* provided code
     * Output a String of this roads data
     */   
    public String toString( ){
        char state='R';
        String ret = "";
        ret += String.format("Road from %d to %d with length %d (green=%d; red=%d; reset=%d).\n", from, to, roadContents.length, greenOn, greenOff, cycleReset );
        ret += "Cycle number: ";
        for( int i=0; i<25; i++ ){
            ret += String.format("%2d ", i );
        }
        ret += "...\nLight state : ";   
        for( int i=0; i<25; i++ ){  /* print example light cycle: */
            if( greenLight(i) ){
                state = 'G';
            }
            else {
                state = 'R';
            }
            ret += String.format("%2c ", state );
        }
        ret += String.format("...\n\n");
        return ret;
    }

    /* provided code
     * Adds the cars in the provided queue to the end of the waiting cars
     */  
    public void addCarsToQueue(Queue<Car> carsToAdd) {
        waitingCars.addAll(carsToAdd);
    }   

    /* provided code
     * Increments the count of active road closure events
     */  
    public void incrementClosure() {
        numClosureEvents++;
    } 

    /* provided code
     * Decrements the count of active road closure events
     */  
    public void decrementClosure() {
        numClosureEvents--;
    }  

    /* provided code
     * Returns the number of active road closure events for this road
     */  
    public int getNumClosureEvents() {
        return numClosureEvents;
    }  

    /* TODO: Add any other methods you need */
    /* ... */

}
