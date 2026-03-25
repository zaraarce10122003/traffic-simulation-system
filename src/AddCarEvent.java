package trafficSimulator;

import java.util.Queue;

class AddCarEvent extends Event
{
   protected Queue<Car> carsToAdd; /* Queue of cars to be added */

   public AddCarEvent( int priority, Road road, Queue<Car> carsToAdd ){
       super(priority, 0, road);
       this.carsToAdd = carsToAdd; 
       
       System.out.println("ADD_CAR_EVENT for time step "+priority+" on road from "+road.from+" to "+road.to+".");
       System.out.println("Destinations of added cars: "+carsToAdd);
   }
   
   /* Add the cars to the associated Road
    */
   public void processEvent( ) {
       road.addCarsToQueue( carsToAdd );
   }
   
   /* Print the event
    */    
   public String toString( ){
       return "ADD_CAR_EVENT - Cars "+carsToAdd+" were enqueued on road from "+road.from+" to "+road.to;
   }
}
