# Project Card – CrewVia

Airline Staff Management System

Object-Oriented Programming in Java

## 1 Team

**Team name:** CrewVia

| **Name**       | **GitHub username**  |
|----------------|----------------------|
| Elsona Tushi   | ElsonaOna            |
| Evita Suloti   | evitasuloti          |
| Jonilda Tabaku | Jonildatabaku07-lgtm |

**Repository:** https://github.com/elsonaOna/JAVA-OOP-PROJECT

## 2 The idea

**What the program does, in two sentences:**

CrewVia is a Java-based airline staff management system that allows users to add, remove, search for and display employee records. It organizes employees by department, stores their employment status and provides a count of the airline’s registered employees.

**Who uses it, and what they want to get done:**

Airline managers and authorized HR personnel who want to maintain consistent employee records, retrieve staff information and organize employees by department.

## 3 Classes

| **Class**       | **What it is responsible for**                                                                                                                                                                                          |
|-----------------|-------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Employee        | Defines shared employee data such as ID, name, department and employment status. Provides the method `displayRoleDetails()`, which displays common employee information and can be overridden by each employee role.      |
| Pilot           | Extends Employee with pilot license details and flight hours. `flyAircraft()` simulates the pilot’s responsibility of operating the aircraft, and `performPreFlightCheck()` checks that the aircraft is ready for departure |
| CabinCrew       | Extends Employee with shared cabin crew information, including safety certification and common cabin-crew behavior. Serves as the regular parent class for cabin roles.                                                 |
| FlightAttendant | Extends CabinCrew with flight attendant training and qualifications. `servePassengers()` handles passenger service during the flight, and `assistPassengers()` helps passengers with their needs and requests               |
| CabinSupervisor | Extends CabinCrew with supervisory qualifications and experience. `conductBriefing()` conducts pre-flight briefings with the cabin crew, and `assignCrewTasks()` distributes duties and responsibilities among crew members |
| StaffManager    | Manages all employee objects through a single `ArrayList<Employee>`. Provides operations to add, search, remove and display employees, and supports department filtering and employee counting                          |

## 4 Relationships

**Hierarchy:** Employee is a concrete parent class extended by Pilot and CabinCrew. CabinCrew is also a concrete class, extended by FlightAttendant and CabinSupervisor. This hierarchy allows subclasses to reuse common attributes and methods through inheritance.

**The method each subclass does differently:** `displayRoleDetails()` displays common employee information in Employee and is overridden by subclasses to display role-specific information. Each role also has its own methods:

- **Pilot:** `flyAircraft()` simulates operating the aircraft; `performPreFlightCheck()` checks readiness for departure.

- **FlightAttendant:** `servePassengers()` handles passenger service during the flight; `assistPassengers()` helps passengers with their needs and requests.

- **CabinSupervisor:** `conductBriefing()` conducts pre-flight crew briefings; `assignCrewTasks()` distributes duties among crew members.

- **CabinCrew** provides shared cabin crew information. StaffManager calls `displayRoleDetails()` on an Employee reference, and Java selects the appropriate overridden method at runtime (polymorphism).

- **StaffManager:** Manages all employee objects through a single `ArrayList<Employee>` and provides operations to add, search, remove, and display employees, , and supports department filtering and employee counting.

- **Enum**: Department: FLIGHT_OPERATIONS and CABIN_SERVICES, each carrying a human-readable department name.

- **Enum: EmploymentStatus:** ACTIVE, ON_LEAVE, SUSPENDED and INACTIVE, each carrying a human-readable status description.

## 5 Menu

1. Add an employee.
2. Display all employees.
3. Search for an employee by ID.
4. Remove an employee.
5. Display employees by department.
6. Display total employees.
7. Exit the system.

## 6 Sprint plan

**Sprint 1:** We will create the employee class hierarchy using inheritance, apply polymorphism through method overriding, define the required enums, implement the StaffManager operations, and connect everything to the console menu. We will also integrate and test the classes, ensuring that employee registration, searching, displaying, and removal work correctly.

**Sprint 2:** We will expand the system by adding new employee roles, implementing staff scheduling and flight assignments, and creating a graphical user interface (GUI) to make the system more interactive and user-friendly. We will also test and improve the overall system. 

## 7 Who builds what first

| **Member**     | **The part they build first**                         |
|----------------|-------------------------------------------------------|
| Elsona Tushi   | Employee.java, Pilot.java, EmploymentStatus.java      |
| Evita Suloti   | CabinCrew.java, FlightAttendant.java, Department.java |
| Jonilda Tabaku | CabinSupervisor.java, StaffManager.java, Main.java    |

All three members participate in testing, debugging and project integration.
