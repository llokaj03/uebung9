package h2;
import java.util.ArrayList;

public class Bus {

    private ArrayList <Passenger> passengers;

    public Bus(){
        this.passengers = new ArrayList<>();
    }
    public void enterBus(Passenger p){
        passengers.add(p);
    }
    private void exitBus(){
        for(int i = passengers.size() - 1 ; i >= 0; i--){

            Passenger p = passengers.get(i);

            if(p.getVisited() == p.getPlanned()){
                passengers.remove(i);
            }
        }
    }
    public void nextStop(Passenger[] boarding){

        for(int i = 0; i < passengers.size(); i++){
            Passenger p = passengers.get(i);
            p.updateVisited();
        }
        exitBus();

        for(int i = 0; i < boarding.length ; i++){
            Passenger p = boarding[i];
            passengers.add(p);
        }
    }
    public void nextStop(){
        for(int i = 0; i < passengers.size(); i++){
            Passenger p = passengers.get(i);
            p.updateVisited();
        }
        exitBus();
    }
    public ArrayList <Passenger> findPassengersWithoutTickets(){
        ArrayList <Passenger> ohneTicket = new ArrayList<>();

        for(int i = passengers.size() - 1 ; i >= 0; i--){
            Passenger p = passengers.get(i);

            if(p.getTicket() != true){
                ohneTicket.add(p);
                passengers.remove(i);
            }
        }
        return ohneTicket;
    }
    public void transferPassengers(Bus otherBus, String [] passengerNames){

        ArrayList<Passenger> umsteiger = new ArrayList<>();

        for (int i = 0; i < passengers.size(); i++) {
            Passenger p = passengers.get(i);

            for (int j = 0; j < passengerNames.length; j++) {
                if (p.getName().equals(passengerNames[j])) {
                    umsteiger.add(p);
                    break;
                }
            }
        }
        for (int i = 0; i < umsteiger.size(); i++) {
            Passenger p = umsteiger.get(i);

            otherBus.enterBus(p);
            this.passengers.remove(p);
        }
    }
}
