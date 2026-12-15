package hospital;

import java.util.Random;

public class PatientGenerator {

    public static Patient[] generatePatients(int count) {

        Random random = new Random(42);
        Patient[] patients = new Patient[count];

        for (int i = 0; i < count; i++) {

            int id = i + 1;
            String name = "hospital.Patient " + id;
            int urgency = random.nextInt(5) + 1;
            long arrivalTime = i * 60000L;

            patients[i] = new Patient(
                    id, name, urgency, arrivalTime);
        }

        return patients;
    }
}