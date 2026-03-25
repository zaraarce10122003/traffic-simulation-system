package trafficSimulator;

public class RoadClosureEvent extends Event {

    public RoadClosureEvent( int priority, Road road ){
        super(priority, 1, road);
        
        System.out.println("ROAD_CLOSURE_EVENT for time step "+priority+" on road from "+road.from+" to "+road.to+"."); 
    }

    /* Add to the roads count of active closure events
     */
    public void processEvent( ) {
        road.incrementClosure( );
    }
    
    /* Print the event
     */    
    public String toString( ){
        return "ROAD_CLOSURE_EVENT - Road from "+road.from+" to "+road.to+" was closed.";
    }
}
