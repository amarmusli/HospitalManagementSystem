package hospital;

public class PatientInsertionSort {

    public static void sort(Patient[] patients) {

        PatientComparator comparator = new PatientComparator();

        for (int i = 1; i < patients.length; i++) {

            Patient key = patients[i];
            int j = i - 1;

            while (j >= 0 && comparator.compare(patients[j], key) > 0) {
                patients[j + 1] = patients[j];
                j--;
            }

            patients[j + 1] = key;
        }
    }
}