package h2;

public class Passenger {

    public String name; //Name des Passagiers
    public int planned; //Anzahl der Stationen, die gefahren werden sollen
    public int visited; //Angefahrenen Stationen
    public boolean ticket; //genau dann true; wenn der Passagier einen Fahrschein besitzt;

    public Passenger(String name,int planned, boolean ticket){

        this.name = name;
        this.planned = planned;
        this.ticket = ticket;
        this.visited = 0;
    }
    public int getPlanned(){
        return planned;
    }
    public int getVisited(){
        return visited;
    }
    public void updateVisited(){
        visited++;
    }
    public boolean getTicket(){
        return ticket;
    }
    public String getName() {
        return name;
    }
}
