package h1;

import java.util.ArrayList;

public class PrioListe{

    private ArrayList <Patient> myList = new ArrayList<>();

    public void addPatient(Patient p){

        for(int i = 0; i < myList.size(); i++) {

            Patient wartenderPatient = myList.get(i);

            if (wartenderPatient.getPrio() > p.getPrio()){
                myList.add(i, p);

                return;
            }
        }
        myList.add(p);
    }
    public Patient getNextPatient(){

        return myList.remove(0);

    }
    public int getPosition(Patient p){

        int position =  myList.indexOf(p);
        return position;

    }
}
