package hospital;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        HospitalManagement hospital = new HospitalManagement();

        while (true) {

            System.out.println("\n--- Hospital Management System ---");
            System.out.println("1. Register patient");
            System.out.println("2. Treat next patient");
            System.out.println("3. Search patient");
            System.out.println("4. Show treated patients");
            System.out.println("5. Show waiting count");
            System.out.println("6. Compare FIFO and Priority Queue");
            System.out.println("7. Show waiting patients");
            System.out.println("8. Show longest waiting patient");
            System.out.println("9. End of shift report");
            System.out.println("0. Exit");

            try {

                System.out.print("Choose an option: ");
                int choice = Integer.parseInt(scanner.nextLine());

                switch (choice) {

                    case 1:
                        System.out.print("hospital.Patient ID: ");
                        int id = Integer.parseInt(scanner.nextLine());

                        System.out.print("hospital.Patient name: ");
                        String name = scanner.nextLine();

                        System.out.print("Urgency (1-5): ");
                        int urgency = Integer.parseInt(scanner.nextLine());

                        Patient patient = new Patient(
                                id, name, urgency,
                                System.currentTimeMillis());

                        hospital.registerPatient(patient);
                        break;

                    case 2:
                        hospital.treatPatient();
                        break;

                    case 3:
                        System.out.print("hospital.Patient ID: ");
                        hospital.searchPatient(
                                Integer.parseInt(scanner.nextLine()));
                        break;

                    case 4:
                        hospital.showTreatedPatients();
                        break;

                    case 5:
                        hospital.showWaitingCount();
                        break;

                    case 6:
                        System.out.print("Number of patients: ");
                        int count = Integer.parseInt(scanner.nextLine());

                        if (count > 0) {
                            QueueComparison.compare(count);
                        } else {
                            System.out.println("Invalid patient count.");
                        }
                        break;

                    case 7:
                        hospital.showWaitingPatients();
                        break;

                    case 8:
                        hospital.showLongestWaitingPatient();
                        break;

                    case 9:
                        hospital.showShiftReport();
                        break;

                    case 0:
                        System.out.println("Program closed.");
                        scanner.close();
                        return;

                    default:
                        System.out.println("Invalid option.");
                }

            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Enter a number.");
            }
        }
    }
}