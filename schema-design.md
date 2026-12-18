# Smart Clinic Management System – Database Schema Design

## 1. Introduction

The Smart Clinic Management System uses **MySQL** as its primary relational database to manage patients, doctors, administrators, appointments, doctor availability, prescriptions, and payments.

**MongoDB** is used for storing flexible feedback documents submitted by patients.

The database design focuses on:
- Data consistency and integrity.
- Efficient retrieval of patient and doctor information.
- Secure management of appointments.
- Maintaining historical medical records.
- Flexible storage of patient feedback.

---

## 2. MySQL Database Design

### 2.1 Database Name

```sql
CREATE DATABASE smart_clinic;
USE smart_clinic;
```

### 2.2 Entity Relationship Overview

The database contains the following tables:

1. `patients`
2. `doctors`
3. `admin`
4. `appointments`
5. `doctor_availability`
6. `prescriptions`
7. `payments`

### 2.3 Patients Table

Stores patient registration and personal information.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Patient ID |
| first_name | VARCHAR(100) | NOT NULL | First name |
| last_name | VARCHAR(100) | NOT NULL | Last name |
| email | VARCHAR(150) | UNIQUE, NOT NULL | Email address |
| password_hash | VARCHAR(255) | NOT NULL | Encrypted password |
| phone | VARCHAR(15) | NOT NULL | Contact number |
| date_of_birth | DATE | NULL | Date of birth |
| gender | VARCHAR(20) | NULL | Gender |
| blood_group | VARCHAR(5) | NULL | Blood group |
| address | VARCHAR(500) | NULL | Residential address |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Registration date |

**Primary Key:** `id`

**Constraints:**
- Email must be unique.
- First name, last name, email, password, and phone are mandatory.
- Patient records should be retained for medical history.

### 2.4 Doctors Table

Stores doctor profiles and professional information.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Doctor ID |
| first_name | VARCHAR(100) | NOT NULL | First name |
| last_name | VARCHAR(100) | NOT NULL | Last name |
| email | VARCHAR(150) | UNIQUE, NOT NULL | Email address |
| password_hash | VARCHAR(255) | NOT NULL | Encrypted password |
| phone | VARCHAR(15) | NOT NULL | Contact number |
| specialization | VARCHAR(100) | NOT NULL | Medical specialization |
| qualification | VARCHAR(150) | NOT NULL | Professional qualification |
| license_number | VARCHAR(100) | UNIQUE, NOT NULL | Medical license number |
| experience_years | INT | DEFAULT 0 | Years of experience |
| consultation_fee | DECIMAL(10,2) | NOT NULL | Consultation charges |
| is_active | BOOLEAN | DEFAULT TRUE | Doctor account status |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Record creation date |

**Primary Key:** `id`

**Constraints:**
- Email and license number must be unique.
- Consultation fee cannot be negative.
- Experience cannot be negative.
- Inactive doctors cannot receive new appointments.
- Existing appointment history must be retained when a doctor becomes inactive.

### 2.5 Admin Table

Stores administrator login and profile information.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Admin ID |
| full_name | VARCHAR(150) | NOT NULL | Administrator name |
| email | VARCHAR(150) | UNIQUE, NOT NULL | Login email |
| password_hash | VARCHAR(255) | NOT NULL | Encrypted password |
| phone | VARCHAR(15) | NULL | Contact number |
| is_active | BOOLEAN | DEFAULT TRUE | Account status |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Account creation date |

**Primary Key:** `id`

**Constraints:**
- Email must be unique.
- Password must be stored as a secure password hash.
- Only active administrators can log in.

### 2.6 Appointments Table

Stores appointment details between patients and doctors.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Appointment ID |
| patient_id | BIGINT | FOREIGN KEY, NOT NULL | Patient reference |
| doctor_id | BIGINT | FOREIGN KEY, NOT NULL | Doctor reference |
| appointment_time | DATETIME | NOT NULL | Appointment date and time |
| reason | VARCHAR(500) | NULL | Appointment reason |
| status | VARCHAR(30) | NOT NULL | Appointment status |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Booking date |

**Primary Key:** `id`

**Foreign Keys:**
- `patient_id` references `patients(id)`.
- `doctor_id` references `doctors(id)`.

**Appointment Status Values:**
- SCHEDULED
- CONFIRMED
- COMPLETED
- CANCELLED

**Constraints:**
- Every appointment must belong to an existing patient and doctor.
- A doctor should not have overlapping appointments.
- Cancelled appointments should remain in the database for history.
- Appointment records should not be deleted when a patient or doctor is deactivated.

### 2.7 Doctor Availability Table

Stores doctor working schedules and available time slots.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Availability ID |
| doctor_id | BIGINT | FOREIGN KEY, NOT NULL | Doctor reference |
| available_date | DATE | NOT NULL | Available date |
| start_time | TIME | NOT NULL | Starting time |
| end_time | TIME | NOT NULL | Ending time |
| slot_duration | INT | NOT NULL | Slot duration in minutes |
| is_available | BOOLEAN | DEFAULT TRUE | Availability status |

**Primary Key:** `id`

**Foreign Key:**
- `doctor_id` references `doctors(id)`.

**Constraints:**
- Start time must be earlier than end time.
- Slot duration must be greater than zero.
- Availability must belong to an existing doctor.
- Overlapping availability slots should be prevented through application-level validation.

### 2.8 Prescriptions Table

Stores medicines prescribed by doctors during appointments.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Prescription ID |
| appointment_id | BIGINT | FOREIGN KEY, NOT NULL | Appointment reference |
| medication_name | VARCHAR(200) | NOT NULL | Medicine name |
| dosage | VARCHAR(100) | NOT NULL | Dosage |
| frequency | VARCHAR(100) | NOT NULL | Frequency |
| duration | VARCHAR(100) | NOT NULL | Treatment duration |
| instructions | VARCHAR(500) | NULL | Additional instructions |
| created_at | TIMESTAMP | DEFAULT CURRENT_TIMESTAMP | Prescription date |

**Primary Key:** `id`

**Foreign Key:**
- `appointment_id` references `appointments(id)`.

**Constraints:**
- Every prescription must be associated with an appointment.
- One appointment can have multiple prescription entries.
- Prescription history must be retained.

### 2.9 Payments Table

Stores payment transactions associated with appointments.

| Column | Data Type | Constraints | Description |
|---|---|---|---|
| id | BIGINT | PRIMARY KEY, AUTO_INCREMENT | Payment ID |
| appointment_id | BIGINT | FOREIGN KEY, NOT NULL | Appointment reference |
| amount | DECIMAL(10,2) | NOT NULL | Payment amount |
| payment_method | VARCHAR(50) | NOT NULL | Payment method |
| payment_status | VARCHAR(30) | NOT NULL | Payment status |
| transaction_reference | VARCHAR(150) | UNIQUE | Transaction reference |
| payment_date | TIMESTAMP | NULL | Payment date |

**Primary Key:** `id`

**Foreign Key:**
- `appointment_id` references `appointments(id)`.

**Payment Status Values:**
- PENDING
- SUCCESS
- FAILED
- REFUNDED

**Constraints:**
- Payment amount cannot be negative.
- Transaction references must be unique when provided.
- Payment history must be retained for financial auditing.

---

## 3. Relationships Between MySQL Tables

| Relationship | Type | Description |
|---|---|---|
| Patients → Appointments | One-to-Many | One patient can book multiple appointments |
| Doctors → Appointments | One-to-Many | One doctor can handle multiple appointments |
| Doctors → Doctor Availability | One-to-Many | One doctor can have multiple availability slots |
| Appointments → Prescriptions | One-to-Many | One appointment can have multiple prescribed medicines |
| Appointments → Payments | One-to-Many | An appointment can have multiple payment transactions |

### 3.1 Referential Integrity

- Foreign keys maintain relationships between tables.
- Patient and doctor records should not be physically deleted if historical appointments exist.
- Deactivating a doctor or patient is preferred over deleting their records.
- Appointment cancellation should update the status instead of deleting the appointment.
- Prescription and payment records should be retained for historical reference.

### 3.2 Appointment Scheduling Rules

The application must validate appointment scheduling before saving a booking:

1. The selected doctor must be active.
2. The requested appointment must fall within the doctor's available schedule.
3. The appointment must not conflict with another active appointment.
4. Cancelled appointments must not block future bookings.
5. The appointment must be stored with the correct patient and doctor references.

---

## 4. MongoDB Collection Design

### 4.1 Collection Name

`feedback`

MongoDB is used to store patient feedback because feedback documents may contain different optional fields and can evolve over time.

### 4.2 Feedback Collection Structure

Example MongoDB document:

```json
{
  "_id": "675a1234567890abcdef1234",
  "patientId": 101,
  "doctorId": 201,
  "appointmentId": 301,
  "rating": 5,
  "comments": "The doctor was very helpful and professional.",
  "category": "Doctor Consultation",
  "submittedAt": "2026-12-18T10:30:00Z",
  "response": {
    "message": "Thank you for your feedback.",
    "respondedAt": "2026-12-18T12:00:00Z"
  },
  "status": "REVIEWED"
}
```

### 4.3 Feedback Fields

| Field | Data Type | Description |
|---|---|---|
| _id | ObjectId | Unique feedback document ID |
| patientId | Number | Reference to MySQL patient ID |
| doctorId | Number | Reference to MySQL doctor ID |
| appointmentId | Number | Reference to MySQL appointment ID |
| rating | Number | Rating from 1 to 5 |
| comments | String | Patient feedback |
| category | String | Feedback category |
| submittedAt | Date | Submission timestamp |
| response | Object | Optional administrator response |
| status | String | Feedback review status |

### 4.4 MongoDB Validation Rules

- `patientId` must reference an existing patient in MySQL.
- `doctorId` must reference an existing doctor in MySQL.
- `appointmentId` must reference an existing appointment.
- Rating must be between 1 and 5.
- Comments should have a reasonable maximum length.
- Feedback submission date must be recorded.
- Feedback documents should not embed complete patient or doctor records.

### 4.5 Indexing Strategy

Recommended MongoDB indexes:

```javascript
db.feedback.createIndex({ patientId: 1 });

db.feedback.createIndex({ doctorId: 1 });

db.feedback.createIndex({ appointmentId: 1 });

db.feedback.createIndex({ submittedAt: -1 });

db.feedback.createIndex({ status: 1 });
```

These indexes improve feedback retrieval by patient, doctor, appointment, date, and review status.

### 4.6 Schema Evolution

MongoDB provides flexible document structures.

Future versions may include:
- Feedback images.
- Multiple feedback categories.
- Doctor replies.
- Administrator review notes.
- Feedback moderation status.

New optional fields can be introduced without changing existing documents.

---

## 5. Database Design Decisions

### Why MySQL?

MySQL is suitable for the core clinic database because:
- It supports relational data and foreign keys.
- It maintains data integrity.
- It supports transactions.
- It provides reliable SQL queries and stored procedures.
- It is suitable for appointment and payment management.

### Why MongoDB?

MongoDB is suitable for feedback because:
- Feedback structures may change over time.
- It supports flexible JSON-like documents.
- It allows optional nested fields.
- It supports efficient document-based retrieval.

### Security Considerations

- Passwords must be stored using secure hashing such as BCrypt.
- Sensitive patient information must be protected.
- Role-based access control must restrict administrator, doctor, and patient operations.
- Database credentials must not be committed to GitHub.
- API endpoints must validate user permissions before accessing records.

---

## 6. Conclusion

The Smart Clinic Management System database design combines MySQL and MongoDB to support clinic operations.

MySQL manages structured information such as patients, doctors, appointments, availability, prescriptions, and payments. MongoDB stores flexible patient feedback documents.

This design provides data consistency, referential integrity, security, scalability, and support for future enhancements.
