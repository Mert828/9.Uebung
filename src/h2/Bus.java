package h2;

import java.util.ArrayList;

public class Bus {

    public ArrayList<Passenger> passengers;

    public Bus() {
        passengers = new ArrayList<Passenger>();
    }

    // Fügt Passagier ans Ende hinzu
    public void enterBus(Passenger p) {
        passengers.add(p);
    }

    // Prüft, wer aussteigen muss, und entfernt diese Passagiere
    private void exitBus() {
        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);
            if (p.visited == p.planned) {
                passengers.remove(i);
            }
        }
    }

    // Bus fährt zur nächsten Haltestelle, neue Passagiere steigen zu
    public void nextStop(Passenger[] boarding) {
        for (Passenger p : passengers) {
            p.visited++;
        }

        exitBus();

        for (Passenger p : boarding) {
            passengers.add(p);
        }
    }

    // Überladene Variante ohne neue Passagiere
    public void nextStop() {
        for (Passenger p : passengers) {
            p.visited++;
        }

        exitBus();
    }

    // Entfernt alle Passagiere ohne Ticket und gibt sie zurück
    public ArrayList<Passenger> findPassengersWithoutTickets() {
        ArrayList<Passenger> removed = new ArrayList<Passenger>();

        for (int i = passengers.size() - 1; i >= 0; i--) {
            Passenger p = passengers.get(i);
            if (!p.ticket) {
                removed.add(0, p);
                passengers.remove(i);
            }
        }

        return removed;
    }

    // Transferiert bestimmte Passagiere in einen anderen Bus
    public void transferPassengers(Bus otherBus, String[] passengerNames) {
        for (String name : passengerNames) {
            for (int i = 0; i < passengers.size(); i++) {
                Passenger p = passengers.get(i);
                if (p.name.equals(name)) {
                    passengers.remove(i);
                    otherBus.passengers.add(p);
                    break;
                }
            }
        }
    }
}
