
# Hospital Management System - Test Cases

Student: Amar Musli
Student ID: 1008426

## Test 1 - hospital.Patient Registration
- Input: ID 101, Name Ali, Urgency 3
- Expected: hospital.Patient is successfully registered.

## Test 2 - Priority Queue
- Input: Three patients with urgency levels 5, 1 and 3.
- Expected: Patients are treated in order 1, 3, 5.

## Test 3 - Duplicate hospital.Patient ID
- Input: Register two patients with ID 101.
- Expected: Duplicate registration is rejected.

## Test 4 - Invalid Urgency
- Input: Urgency level 6.
- Expected: Invalid patient information message.

## Test 5 - Empty Queue
- Input: Treat a patient when the queue is empty.
- Expected: No waiting patients message.

## Test 6 - hospital.Patient Search
- Input: Search for an existing ID and a non-existing ID.
- Expected: Existing patient information is displayed.
  Non-existing patient produces a not found message.

## Test 7 - Performance Comparison
- Input: 100, 500 and 1000 simulated patients.
- Expected: FIFO and Priority Queue waiting times
  and execution times are displayed.

## Test 8 - End of Shift Report
- Input: Register and treat patients, then request a report.
- Expected: hospital.Patient statistics are displayed.


## Actual Test Results

| Test | Actual Result | Status |
|---|---|---|
| hospital.Patient Registration | hospital.Patient registered successfully | PASSED |
| Priority Queue | Treatment order: 1, 3, 5 | PASSED |
| Duplicate hospital.Patient ID | hospital.Patient already exists | PASSED |
| Invalid Urgency | Invalid patient information | PASSED |
| Empty Queue | No waiting patients | PASSED |
| hospital.Patient Search | Existing and missing IDs handled correctly | PASSED |
| Performance Comparison | 100, 500 and 1000 patients tested | PASSED |
| End of Shift Report | 3 registered, 3 treated, 0 waiting | PASSED |

## Performance Results

| Patients | FIFO (ns) | Priority Queue (ns) |
|---|---:|---:|
| 100 | 72300 | 388400 |
| 500 | 271700 | 907500 |
| 1000 | 556700 | 562200 |

## Conclusion

All 8 manual test cases passed successfully.
No errors were observed during these tests.
The Priority Queue reduced waiting times for critical patients.
