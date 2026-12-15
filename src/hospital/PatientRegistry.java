package hospital;

import edu.princeton.cs.algs4.SeparateChainingHashST;

public class PatientRegistry {

    private SeparateChainingHashST<Integer, Patient> patients =
            new SeparateChainingHashST<>();

    public void addPatient(Patient patient) {
        patients.put(patient.getId(), patient);
    }

    public Patient findPatient(int id) {
        return patients.get(id);
    }

    public boolean contains(int id) {
        return patients.contains(id);
    }

    public int size() {
        return patients.size();
    }
}