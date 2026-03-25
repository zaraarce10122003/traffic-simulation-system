package trafficSimulator;

/* Event
*
* Stores the information associated with a generic Event on a Road 
* They are Comparable so you can add them to a Priority Queue
*/
abstract class Event implements Comparable<Event>
{
   protected Integer priority;     /* The time step when this should occur on */
   protected Integer subPriority;  /* Tie breaking value for priority */
   protected Road road;            /* Road where the cars should be added or which should be closed/opened*/

   /* Constructor for an event
    * 
    * For an accident event pass null for your carsToAdd queue.
    */
   public Event( int priority, int subPriority, Road road ){
       this.priority = priority;
       this.subPriority = subPriority;
       this.road = road;
   }

   /* Returns true if this event should be processed in the given time step
    */
   public boolean isTimeForEvent( int currentTimeStep ) {
       if( priority<currentTimeStep )
           System.out.println( "ERROR - Event should have been checked and processed on time step "+priority+
                   " but it is being checked on time step "+currentTimeStep+"." );
       return priority<=currentTimeStep;
   }

   /* Inheriting classes should override this method with the correct way to process their associated event
    */
   abstract public void processEvent( );
   
   /* Compares the data in the given Event to the priority in this Event
    * Returns -1 if this Event comes first
    * Returns 0 if these Events have equal priority
    * Returns 1 if the given Event comes first
    */
   public int compareTo( Event event ){
       if( this.priority.compareTo(event.priority)!=0 )
           return this.priority.compareTo(event.priority);
       else
           return this.subPriority.compareTo(event.subPriority); /* break priority ties with the type of the event */
   }
}
