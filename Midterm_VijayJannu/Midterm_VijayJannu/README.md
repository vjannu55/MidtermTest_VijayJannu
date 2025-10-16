# Midterm_VijayJannu

Java application for calculating Salary and Commission using inheritance and polymorphism.

## Structure
- `Applicant` (abstract): firstName, lastName, socialInsuranceNumber; `earnings()` abstract.
- `HourlyApplicant` extends `Applicant`: wage, hours; overrides `earnings()` → `wage * hours`.
- `CommissionApplicant` extends `Applicant`: grossSales, commissionRate; overrides `earnings()` → `grossSales * commissionRate`.
- `MainDriver`: creates 3 objects of each type and prints their details.

## Validation
- All string fields: not null/blank.
- `wage >= 0`, `0 <= hours <= 168`.
- `grossSales >= 0`, `0.0 <= commissionRate <= 1.0`.

## How to Compile & Run
```bash
cd Midterm_VijayJannu
javac -d out src/midterm/*.java
java -cp out midterm.MainDriver
```
