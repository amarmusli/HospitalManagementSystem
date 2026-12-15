package hospital;

public class QueueComparison {

    public static void compare(int count) {
        simulate(count, false);
        simulate(count, true);
    }

    private static void simulate(int count, boolean priority) {

        Patient[] patients = PatientGenerator.generatePatients(count);

        PatientQueue fifo = new PatientQueue();
        PatientPriorityQueue pq = new PatientPriorityQueue();

        long[] total = new long[6];
        long[] maximum = new long[6];
        int[] treated = new int[6];

        long time = 0;
        int index = 0;

        long start = System.nanoTime();

        while (index < patients.length ||
                !fifo.isEmpty() || !pq.isEmpty()) {

            while (index < patients.length &&
                    patients[index].getArrivalTime() <= time) {

                if (priority) {
                    pq.addPatient(patients[index]);
                } else {
                    fifo.addPatient(patients[index]);
                }

                index++;
            }

            Patient patient = priority
                    ? pq.nextPatient()
                    : fifo.nextPatient();

            if (patient == null) {
                time = patients[index].getArrivalTime();
                continue;
            }

            long waiting = (time - patient.getArrivalTime()) / 60000;
            int level = patient.getUrgency();

            total[level] += waiting;
            maximum[level] = Math.max(maximum[level], waiting);
            treated[level]++;

            time += 180000;
        }

        long end = System.nanoTime();

        System.out.println(priority ? "\nPriority Queue" : "\nFIFO Queue");

        for (int i = 1; i <= 5; i++) {
            double average = treated[i] == 0 ? 0 :
                    (double) total[i] / treated[i];

            System.out.printf(
                    "Urgency %d | Average: %.2f min | Max: %d min%n",
                    i, average, maximum[i]);
        }

        System.out.println("Execution time: " +
                (end - start) + " ns");
    }
}