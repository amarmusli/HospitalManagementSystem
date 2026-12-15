package hospital;

import edu.princeton.cs.algs4.MaxPQ;
import java.util.Comparator;

public class PatientMaxQueue {

    private MaxPQ<Patient> queue = new MaxPQ<>(
            Comparator.comparingLong(Patient::getWaitingTime)
    );

    public void addPatient(Patient patient) {
        queue.insert(patient);
    }

    public Patient longestWaitingPatient() {

        if (queue.isEmpty()) {
            return null;
        }

        return queue.max();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }
}