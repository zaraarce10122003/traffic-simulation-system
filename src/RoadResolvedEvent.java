package trafficSimulator;

public class RoadResolvedEvent extends Event {

    public RoadResolvedEvent( int priority, Road road ){
        super(priority, 2, road);
        
        System.out.println("ROAD_RESOLVED_EVENT for time step "+priority+" on road from "+road.from+" to "+road.to+".");  
    }
    
    /* Add to the roads count of active closure events
     */
    public void processEvent( ) {
        road.decrementClosure( );
    }
    
    /* Print the event
     * Be sure to update the associated numClosure before calling this function
     */    
    public String toString( ){
        if( road.getNumClosureEvents()==0 )
            return "ROAD_RESOLVED_EVENT - Road from "+road.from+" to "+road.to+" was reopened.";
        else
            return "ROAD_RESOLVED_EVENT - Road from "+road.from+" to "+road.to+" remains closed due to other ongoing closure events.";
    }
}
