Hospital Management System - Java OOP micro project

Run (needs JDK installed):
  javac *.java
  java Main

Concepts used:
  Abstract class : Person (extended by Doctor, Patient)
  Interface      : Billable (implemented by Appointment, LabTest)
  Exceptions     : HospitalException, PatientNotFoundException, DoctorUnavailableException
                   + try / catch / finally / throw / throws
  Composition    : Patient HAS-A MedicalRecord, Hospital HAS doctors / patients / appointments
