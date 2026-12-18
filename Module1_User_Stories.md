# GitHub User Stories – Smart Clinic Management System

## US01 – Patient Registration
**As a** patient,  
**I want** to register with my personal details,  
**So that** I can access clinic services.

Acceptance Criteria:
- Patient can enter name, email, phone and password.
- Email must be unique.
- Required fields must be validated.
- Patient registration must be saved successfully.

## US02 – User Login
**As a** registered user,  
**I want** to log in using my credentials,  
**So that** I can access my account securely.

Acceptance Criteria:
- User enters email and password.
- System validates credentials.
- System generates a JWT token after successful login.
- Invalid credentials display an error message.

## US03 – Manage Doctors
**As an** admin,  
**I want** to add, update and delete doctor details,  
**So that** clinic doctor information remains updated.

Acceptance Criteria:
- Admin can add a doctor.
- Admin can update doctor information.
- Admin can view doctor details.
- Admin can deactivate a doctor.

## US04 – Manage Patients
**As an** admin,  
**I want** to manage patient records,  
**So that** patient information remains organized.

Acceptance Criteria:
- Admin can view patient records.
- Admin can update patient information.
- Admin can search patients.
- Admin can deactivate patient accounts.

## US05 – View Appointments
**As a** doctor,  
**I want** to view my scheduled appointments,  
**So that** I can manage my consultation schedule.

Acceptance Criteria:
- Doctor can view upcoming appointments.
- Appointment details include patient information.
- Doctor can update appointment status.

## US06 – Book Appointment
**As a** patient,  
**I want** to book an appointment with a doctor,  
**So that** I can receive medical consultation.

Acceptance Criteria:
- Patient can select a doctor.
- Patient can select an available date and time.
- System checks doctor availability.
- System prevents duplicate bookings.
- Booking confirmation is displayed.

## US07 – Cancel Appointment
**As a** patient,  
**I want** to cancel my appointment,  
**So that** I can cancel consultations I cannot attend.

Acceptance Criteria:
- Patient can view their appointments.
- Patient can cancel eligible appointments.
- Appointment status changes to CANCELLED.

## US08 – Doctor Availability
**As a** doctor,  
**I want** to manage my availability,  
**So that** patients can book available consultation slots.

Acceptance Criteria:
- Doctor can add availability.
- Doctor can update availability.
- Unavailable slots cannot be booked.

## US09 – Generate Reports
**As an** admin,  
**I want** to generate clinic reports,  
**So that** I can monitor clinic operations.

Acceptance Criteria:
- Admin can view appointment reports.
- Admin can view patient statistics.
- Admin can view doctor statistics.

## US10 – Appointment History
**As a** patient,  
**I want** to view my previous and upcoming appointments,  
**So that** I can track my consultation history.

Acceptance Criteria:
- Patient can view upcoming appointments.
- Patient can view completed appointments.
- Patient can view cancelled appointments.

## US11 – Patient Information
**As a** doctor,  
**I want** to view relevant patient information,  
**So that** I can prepare for consultations.

Acceptance Criteria:
- Doctor can view authorized patient details.
- Doctor can access relevant medical history.
- Unauthorized access must be prevented.

## US12 – Notifications
**As a** patient,  
**I want** to receive appointment notifications,  
**So that** I stay informed about appointment updates.

Acceptance Criteria:
- System records booking notifications.
- System records cancellation notifications.
- Notification details are associated with the relevant user.
