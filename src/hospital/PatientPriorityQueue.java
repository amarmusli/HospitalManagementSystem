package hospital;

import edu.princeton.cs.algs4.MinPQ;

public class PatientPriorityQueue {

    private MinPQ<Patient> queue =
            new MinPQ<>(new PatientComparator());

    public void addPatient(Patient patient) {
        queue.insert(patient);
    }

    public Patient nextPatient() {
        if (queue.isEmpty()) {
            return null;
        }

        return queue.delMin();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    public void showWaitingPatients() {

        if (queue.isEmpty()) {
            System.out.println("No waiting patients.");
            return;
        }

        for (Patient patient : queue) {
            System.out.println(patient);
        }
    }
}