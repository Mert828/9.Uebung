package h1;

import java.util.ArrayList;

public class PrioListe {

    public ArrayList<Patient> myList;

    public PrioListe() {
        myList = new ArrayList<Patient>();
    }

    // Fügt Patient p sortiert nach Priorität ein
    public void addPatient(Patient p) {
        if (myList.isEmpty()) {
            myList.add(p);
            return;
        }

        int index = 0;
        while (index < myList.size() && myList.get(index).prio < p.prio) {
            index++;
        }
        myList.add(index, p);
    }

    // Gibt den vordersten Patienten zurück und entfernt ihn
    public Patient getNextPatient() {
        if (myList.isEmpty()) {
            return null;
        }
        return myList.remove(0);
    }

    // Gibt die Position eines Patienten zurück oder -1
    public int getPosition(Patient p) {
        for (int i = 0; i < myList.size(); i++) {
            if (myList.get(i) == p) {
                return i;
            }
        }
        return -1;
    }
}

