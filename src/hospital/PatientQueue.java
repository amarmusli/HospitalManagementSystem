package hospital;

import edu.princeton.cs.algs4.Queue;

public class PatientQueue {

    private Queue<Patient> queue = new Queue<>();

    public void addPatient(Patient patient) {
        queue.enqueue(patient);
    }

    public Patient nextPatient() {
        if (queue.isEmpty()) {
            return null;
        }

        return queue.dequeue();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }
}