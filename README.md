# Hospital hospital.Patient Priority Management System

## Project Information

- Student: Amar Musli
- Student ID: 1008426
- Course: Data Structures
- Programming Language: Java
- IDE: IntelliJ IDEA
- Library: Princeton algs4

## Project Description

This project is a hospital patient management system that organizes patients according to their urgency levels and arrival times.

The main objective is to compare FIFO Queue and Priority Queue and understand how different data structures affect patient waiting times.

## Features

- Register new patients
- Treat patients according to their urgency
- Search patients by ID
- Display waiting and treated patients
- Find the longest-waiting treated patient
- Generate end-of-shift reports
- Generate simulated patient records
- Compare FIFO and Priority Queue
- Handle invalid user inputs

## Data Structures and Algorithms

| Data Structure / Algorithm | Purpose |
|---|---|
| FIFO Queue | Process patients by arrival order |
| MinPQ | Process patients by urgency |
| MaxPQ | Find the longest waiting time |
| Hash Table | Search patients by ID |
| Insertion Sort | Sort patient reports |
| Comparator | Compare urgency and arrival time |


## How to Run

1. Clone or download the repository.
2. Open the project in IntelliJ IDEA.
3. Configure the Java SDK.
4. Make sure `lib/algs4.jar` is connected to the project.
5. Open `src/hospital/Main.java`.
6. Run the `hospital.Main` class.
7. Select an option from the console menu.

Detailed test cases and results are available in [TestCases.md](tests/TestCases.md).


## Testing

The system was tested using 100, 500 and 1000 simulated patients.

Additional tests included duplicate patient IDs, invalid urgency levels, invalid inputs, patient searches and empty queues.

## Results

The simulation results showed that Priority Queue significantly reduces waiting times for critical patients. However, patients with lower urgency levels may wait longer.

## Conclusion

This project demonstrates how different data structures and algorithms can be used to solve a practical hospital management problem.

## References

- Princeton Algorithms: https://algs4.cs.princeton.edu/
- Java Documentation: https://docs.oracle.com/en/java/
## GitHub Repository

https://github.com/amarmusli/HospitalManagementSystem