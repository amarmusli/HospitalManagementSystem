package hospital;

import java.util.Comparator;

public class PatientComparator implements Comparator<Patient> {

    @Override
    public int compare(Patient p1, Patient p2) {

        if (p1.getUrgency() != p2.getUrgency()) {
            return Integer.compare(p1.getUrgency(), p2.getUrgency());
        }

        return Long.compare(p1.getArrivalTime(), p2.getArrivalTime());
    }
}