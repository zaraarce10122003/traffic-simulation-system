package trafficSimulator;

/* Car
*
* Stores the information associated with a Car
*/
class Car
{
   private int start;              /* The starting point of this car (i.e. the "from" intersection of the road it was originally added to) */
   private int current;            /* The current location the car is traveling toward on its path to destination (starts as the "to" intersection of the road it was originally added to)*/
   private int destination;        /* The destination of this car is ultimately trying to reach */
   private int timeAdded;          /* The time step where the car entered the simulation */
   private int lastMovedTimeStep;  /* The time step where the car last moved */

   public Car( int start, int current, int destination, int timeAdded ){
       this.start = start;
       this.current = current;
       this.destination = destination;
       this.timeAdded = timeAdded;

       this.lastMovedTimeStep = timeAdded; //Will enter the simulation on this step
   }
   
   /* Return a string containing the destination of the car
    */    
   public String toString( ){
       return ""+destination;
   }

   public int getCurrent() {
       return current;
   }

   public void setCurrent(int current) {
       this.current = current;
   }

   public int getLastMovedTimeStep() {
       return lastMovedTimeStep;
   }

   public void setLastMovedTimeStep(int lastMovedTimeStep) {
       this.lastMovedTimeStep = lastMovedTimeStep;
   }

   public int getStart() {
       return start;
   }

   public int getDestination() {
       return destination;
   }

   public int getTimeAdded() {
       return timeAdded;
   } 

}