package h1;

public class H1_main {

    public static void main(String[] args) {

        PrioListe liste = new PrioListe();

        Patient a = new Patient("A", 1);
        Patient b = new Patient("B", 10);
        Patient c = new Patient("C", 5);
        Patient d = new Patient("D", 7);

        liste.addPatient(a);
        liste.addPatient(b);
        liste.addPatient(c);
        liste.addPatient(d);

        for (Patient p : liste.myList) {
            System.out.println(p.name + " (" + p.prio + ")");
        }

        System.out.println("Position von D: " + liste.getPosition(d));

        Patient next = liste.getNextPatient();
        System.out.println("Nächster Patient: " + next.name);
    }
}
