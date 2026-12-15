package hospital;

import edu.princeton.cs.algs4.Queue;

public class HospitalManagement {

    private PatientRegistry registry = new PatientRegistry();

    private PatientPriorityQueue priorityQueue =
            new PatientPriorityQueue();

    private PatientMaxQueue maxQueue = new PatientMaxQueue();

    private Queue<Patient> treatedPatients = new Queue<>();

    public void registerPatient(Patient patient) {

        if (patient.getId() <= 0 ||
                patient.getName().trim().isEmpty() ||
                patient.getUrgency() < 1 ||
                patient.getUrgency() > 5) {

            System.out.println("Invalid patient information.");
            return;
        }

        if (registry.contains(patient.getId())) {
            System.out.println("hospital.Patient already exists.");
            return;
        }

        registry.addPatient(patient);
        priorityQueue.addPatient(patient);

        System.out.println("hospital.Patient registered.");
    }

    public void treatPatient() {

        Patient patient = priorityQueue.nextPatient();

        if (patient == null) {
            System.out.println("No waiting patients.");
            return;
        }

        long waitingTime = Math.max(0,
                System.currentTimeMillis() -
                        patient.getArrivalTime());

        patient.setWaitingTime(waitingTime);
        patient.setStatus("Treated");

        treatedPatients.enqueue(patient);
        maxQueue.addPatient(patient);

        System.out.println("Treated: " + patient);

        System.out.printf("Waiting time: %.2f seconds%n",
                waitingTime / 1000.0);
    }

    public void searchPatient(int id) {

        Patient patient = registry.findPatient(id);

        if (patient == null) {
            System.out.println("hospital.Patient not found.");
        } else {
            System.out.println(patient);
        }
    }

    public void showTreatedPatients() {

        if (treatedPatients.isEmpty()) {
            System.out.println("No treated patients.");
            return;
        }

        Patient[] patients = new Patient[treatedPatients.size()];

        int index = 0;

        for (Patient patient : treatedPatients) {
            patients[index++] = patient;
        }

        PatientInsertionSort.sort(patients);

        for (Patient patient : patients) {
            System.out.println(patient);
        }
    }

    public void showWaitingCount() {
        System.out.println("Waiting patients: " +
                priorityQueue.size());
    }

    public void showWaitingPatients() {
        priorityQueue.showWaitingPatients();
    }

    public void showLongestWaitingPatient() {

        Patient patient = maxQueue.longestWaitingPatient();

        if (patient == null) {
            System.out.println("No treated patients.");
            return;
        }

        System.out.println("Longest waiting patient: " + patient);

        System.out.printf("Waiting time: %.2f seconds%n",
                patient.getWaitingTime() / 1000.0);
    }

    public void showShiftReport() {

        System.out.println("\n--- End of Shift Report ---");

        System.out.println("Registered patients: " +
                registry.size());

        System.out.println("Treated patients: " +
                treatedPatients.size());

        System.out.println("Waiting patients: " +
                priorityQueue.size());

        long[] total = new long[6];
        long[] maximum = new long[6];
        int[] count = new int[6];

        for (Patient patient : treatedPatients) {

            int level = patient.getUrgency();
            long wait = patient.getWaitingTime();

            total[level] += wait;
            maximum[level] = Math.max(maximum[level], wait);
            count[level]++;
        }

        for (int i = 1; i <= 5; i++) {

            if (count[i] == 0) {
                System.out.println("Urgency " + i +
                        ": No treated patients.");
                continue;
            }

            double average = (double) total[i] / count[i];

            System.out.printf(
                    "Urgency %d | Average: %.2f sec | Max: %.2f sec%n",
                    i, average / 1000.0, maximum[i] / 1000.0);
        }

        showLongestWaitingPatient();
        showTreatedPatients();
    }
}