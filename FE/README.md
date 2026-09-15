# 🏁 CodeCraft 2026 - Frontend Development Challenge

## 🚗 Car Garage Management System — Oman Edition

---

## 📋 Table of Contents

- [Background](#background)
- [Problem Statement](#problem-statement)
- [Challenge Objective](#challenge-objective)
- [Application Structure](#application-structure)
- [Part 1: Garage Dashboard](#part-1-garage-dashboard)
- [Part 2: Customer & Vehicle Management](#part-2-customer--vehicle-management)
- [Part 3: Service Job Management](#part-3-service-job-management)
- [Part 4: Invoice Management](#part-4-invoice-management)
- [Part 5: Search & Filtering](#part-5-search--filtering)
- [Part 6: Responsive Design](#part-6-responsive-design)
- [Technical Requirements](#technical-requirements)
- [API Integration](#api-integration)
- [Loading & Error States](#loading--error-states)
- [Bonus Challenges](#bonus-challenges)
- [Submission Requirements](#submission-requirements)
- [Evaluation Criteria](#evaluation-criteria)
- [Rules](#rules)

---

# 🎯 Background

**CodeCraft Garage** is a fictional automotive workshop operating in Oman.

The garage services approximately 25 vehicles per day, including:

- Oil changes
- Tire replacement
- AC repair
- Engine repair
- Electrical services
- Vehicle diagnostics
- General maintenance

The garage currently relies on paper-based processes, making it difficult to track customers, vehicles, service jobs, mechanics, and invoices.

Your mission is to build a **modern frontend application** that provides garage staff with a clear and efficient interface for managing the complete workshop workflow.

---

# ❗ Problem Statement

Garage staff need a simple system that allows them to understand what is happening inside the workshop at a glance.

The current process creates several problems:

- No clear overview of vehicles currently in the garage
- Difficult to find customer information
- Difficult to find vehicle service history
- Mechanics may not know which jobs are assigned to them
- Service job progress is unclear
- Invoice totals can be difficult to understand
- Staff cannot quickly identify vehicles ready for pickup

### Your Task

Build a **responsive Car Garage Management frontend** that allows staff to:

- View garage activity
- Manage customers
- Manage vehicles
- Manage mechanics
- Manage service jobs
- Track job status
- View invoices
- View OMR prices and VAT
- Search and filter garage data

> **⚠️ Important:** The frontend must communicate with the provided backend API. Do not hardcode the main application data.

---

# 🏆 Challenge Objective

Create a professional garage management interface that could realistically be used by a garage employee.

The application should make it possible to complete this workflow:

```text
Customer
   ↓
Vehicle
   ↓
Create Service Job
   ↓
Assign Mechanic
   ↓
Received
   ↓
In Progress
   ↓
Ready for Pickup
   ↓
Completed
   ↓
Invoice
   ↓
5% VAT
   ↓
Total in OMR
```

The application should prioritize:

- Usability
- Clear information
- Responsive design
- Good component structure
- API integration
- Error handling
- Consistent UI
- Professional visual design

---

# 🏗 Application Structure

The application should contain at least the following main areas:

```text
Dashboard
Customers
Vehicles
Mechanics
Service Jobs
Invoices
```

A navigation bar should allow users to move between the major sections.

You may use a sidebar, top navigation, or another suitable navigation pattern.

---

# 📊 Part 1: Garage Dashboard

The dashboard is the main screen of the application.

Its purpose is to give garage staff an immediate overview of the workshop.

## Required Information

Display:

- Cars currently in the garage
- Received jobs
- Jobs in progress
- Jobs ready for pickup
- Completed jobs today
- Today's revenue

Example:

```text
Cars in Garage        8
Received              2
In Progress           4
Ready for Pickup      2
Completed Today      12
Today's Revenue    245.500 OMR
```

---

## Current Workshop Jobs

Display the vehicles currently inside the workshop.

Each item should show information such as:

```text
Plate Number
Customer
Vehicle
Service Type
Mechanic
Status
```

Example:

```text
1234 A
Ahmed Ali
Toyota Camry 2022
AC Repair
Mohammed Hassan
IN PROGRESS
```

Users should be able to click a job to view its details.

---

# 👤 Part 2: Customer & Vehicle Management

## Customer List

Create a page showing all customers.

Display:

- Customer name
- Phone number
- Number of vehicles
- Registration date
- Actions

Provide:

- Search
- View details
- Edit
- Delete
- Add customer

---

## Customer Details

A customer details page should display:

```text
Customer Information
--------------------
Name
Phone Number

Vehicles
--------------------
Vehicle 1
Vehicle 2
Vehicle 3
```

Users should be able to view the customer's vehicles and their service history.

---

## Add Customer

Create a form containing:

- Name
- Phone number

Validate required fields before submitting.

---

# 🚘 Vehicle Management

Create a vehicle management page.

Each vehicle should display:

- Plate number
- Customer
- Make
- Model
- Year
- Current service status

Users should be able to:

- Add vehicle
- View vehicle
- Edit vehicle
- Delete vehicle
- Search vehicles
- View service history

---

## Vehicle Details

The vehicle details page should display:

```text
Vehicle
----------------
Plate: 1234 A
Make: Toyota
Model: Camry
Year: 2022

Owner
----------------
Ahmed Ali
99123456

Service History
----------------
AC Repair       Completed
Oil Change      Completed
Brake Service   Completed
```

---

# 🔧 Part 3: Service Job Management

Service jobs are the core workflow of the garage.

Create a page displaying all service jobs.

Each job should show:

- Job ID
- Vehicle
- Customer
- Service type
- Mechanic
- Status
- Created date

---

# 🔄 Job Status

The frontend must visually represent the job status flow:

```text
RECEIVED
    ↓
IN_PROGRESS
    ↓
READY_FOR_PICKUP
    ↓
COMPLETED
```

Use clear visual indicators such as:

- Status badges
- Progress indicators
- Timeline
- Kanban board

You may choose the UI approach.

---

# 🗂 Job Details

The job details page should show:

```text
Service Job #1024

Vehicle
Toyota Camry
1234 A

Customer
Ahmed Ali
99123456

Service
AC Repair

Description
AC is not cooling properly.

Mechanic
Mohammed Hassan

Status
IN PROGRESS

Created
15 September 2026
```

The user should be able to update the job status.

---

# 👨‍🔧 Mechanic Assignment

The interface should allow garage staff to assign a mechanic to a service job.

Example:

```text
Mechanic:
[ Mohammed Hassan ▼ ]

[ Assign Mechanic ]
```

After assignment, the mechanic should appear on the job details.

---

# 🧾 Part 4: Invoice Management

Create an invoice section displaying all invoices.

Each invoice should display:

- Invoice number
- Job
- Customer
- Vehicle
- Parts cost
- Labor cost
- Subtotal
- VAT
- Total
- Issued date

---

# 💰 Invoice Details

Create a professional invoice details page.

Example:

```text
=================================
        CODECRAFT GARAGE
          Invoice #1001
=================================

Customer: Ahmed Ali
Vehicle: Toyota Camry
Plate: 1234 A

Service
---------------------------------
AC Repair

Parts Cost:          10.000 OMR
Labor Cost:          20.000 OMR
---------------------------------
Subtotal:            30.000 OMR
VAT (5%):             1.500 OMR
---------------------------------
TOTAL:               31.500 OMR

Currency: OMR
=================================
```

The frontend must display the values returned by the backend.

> The frontend must **not calculate or hardcode the VAT as the source of truth**. The backend is responsible for the official invoice calculation.

---

# 🔎 Part 5: Search & Filtering

The application should provide useful search and filtering functionality.

## Customer Search

Allow users to search by:

- Name
- Phone number

Example:

```text
Search customers...
```

---

## Vehicle Search

Allow searching by:

- Plate number
- Make
- Model
- Customer name

---

## Job Filtering

Allow filtering by:

```text
All
Received
In Progress
Ready for Pickup
Completed
```

Users should also be able to search by:

- Plate number
- Customer
- Mechanic
- Service type

---

# 📱 Part 6: Responsive Design

The application must work on:

- Desktop
- Laptop
- Tablet
- Mobile

The interface should adapt to smaller screens without breaking the main workflow.

Examples:

```text
Desktop
┌──────────────────────────────────────┐
│ Navigation                           │
├──────────────────────────────────────┤
│ Dashboard                            │
│                                      │
│ [Cars] [Jobs] [Ready] [Revenue]     │
│                                      │
│ Workshop Jobs                        │
└──────────────────────────────────────┘
```

On mobile, cards and tables should adapt appropriately.

---

# 🎨 UI/UX Requirements

The application should have a professional automotive/garage feel.

You may use any visual style, but the design should provide:

- Clear hierarchy
- Consistent spacing
- Readable typography
- Clear buttons
- Consistent status indicators
- Good form design
- Useful empty states
- Responsive layouts

Avoid unnecessary visual complexity.

The main goal is to make the application **fast and easy for garage staff to use**.

---

# 🔌 API Integration

The frontend must consume the backend through HTTP APIs.

The backend provides functionality for:

```text
Customers
Vehicles
Mechanics
Service Jobs
Invoices
Dashboard
```

Example:

```http
GET /api/customers
GET /api/vehicles
GET /api/mechanics
GET /api/jobs
GET /api/invoices
GET /api/dashboard
```

The exact endpoint names may vary depending on the backend implementation.

---

# API Communication Requirements

Do not hardcode the main application data.

For example, this is **not allowed**:

```javascript
const customers = [
  {
    name: "Ahmed Ali",
    phone: "99123456",
  },
];
```

Instead, retrieve the information from the backend API.

Example:

```javascript
const response = await fetch("/api/customers");
const customers = await response.json();
```

You may use:

- Fetch API
- Axios
- TanStack Query
- SWR
- Another appropriate API client

---

# ⏳ Loading States

Every API-driven page should handle loading states.

Examples:

```text
Loading customers...
```

or skeleton loaders.

The application should not appear broken while waiting for an API response.

---

# ❌ Error States

The frontend must handle API errors gracefully.

Example:

```text
Unable to load customers.

Please try again.

[ Retry ]
```

Form errors should be displayed close to the relevant field.

Example:

```text
Plate Number
[ 12345 ]

⚠ Invalid Oman plate number
```

---

# 🕳 Empty States

The application should handle cases where there is no data.

Example:

```text
No service jobs found.

Create your first service job to get started.

[ + Create Job ]
```

Do not leave empty screens or broken tables.

---

# 🔄 Data Refresh

After creating, updating, or deleting data, the UI should correctly reflect the latest backend state.

For example:

```text
Create Job
    ↓
API Request
    ↓
Success
    ↓
Update Job List
```

Avoid requiring the user to manually refresh the browser.

---

# 🧩 Component Architecture

The application should be divided into reusable components.

Example:

```text
src/

├── components/
│   ├── Button
│   ├── Modal
│   ├── Input
│   ├── Table
│   ├── StatusBadge
│   ├── Loading
│   └── EmptyState
│
├── pages/
│   ├── Dashboard
│   ├── Customers
│   ├── Vehicles
│   ├── Mechanics
│   ├── Jobs
│   └── Invoices
│
├── services/
│   └── api
│
├── hooks/
│
├── types/
│
├── utils/
│
└── App
```

The exact structure is flexible.

---

# ⚙️ Technical Requirements

| Requirement | Details                                    |
| ----------- | ------------------------------------------ |
| Framework   | Any modern frontend framework              |
| Recommended | React / Next.js / Vue / Angular            |
| Language    | Any suitable frontend language             |
| API         | REST API                                   |
| Styling     | Any CSS solution                           |
| State       | Any appropriate state management solution  |
| Backend     | Must communicate with the provided backend |
| Responsive  | Required                                   |
| Git         | Required                                   |
| GitHub      | Required                                   |

### Recommended Technologies

You may use:

```text
React
Next.js
Vue
Angular
Svelte
```

For React projects, you may use:

```text
TypeScript
React Router
TanStack Query
Axios
Tailwind CSS
CSS Modules
```

There is **no mandatory frontend framework**.

Choose the technology you can use effectively within the challenge time.

---

# 📦 Data Requirements

The frontend should consume data from the backend.

Core data models include:

```text
Customer
Vehicle
Mechanic
ServiceJob
Invoice
Dashboard
```

Example customer:

```json
{
  "id": 1,
  "name": "Ahmed Ali",
  "phone": "99123456"
}
```

Example vehicle:

```json
{
  "id": 1,
  "customerId": 1,
  "plateNumber": "1234 A",
  "make": "Toyota",
  "model": "Camry",
  "year": 2022
}
```

---

# 🌍 Oman Requirements

The application is designed for a garage operating in Oman.

The UI should correctly display:

### Currency

```text
OMR
```

Example:

```text
31.500 OMR
```

### VAT

```text
5%
```

### Vehicle Plate

Support the Oman plate format used by the backend.

### Optional Arabic Support

Arabic support is optional but encouraged.

If implemented, the application should support:

```text
English
العربية
```

and correctly handle RTL layouts.

---

# ⭐ Bonus Challenges

These features are optional.

Only attempt them after completing the core requirements.

---

## 1. Kanban Service Board

Create a drag-and-drop service board:

```text
┌────────────┬──────────────┬─────────────────┬───────────┐
│ RECEIVED   │ IN PROGRESS  │ READY FOR PICKUP │ COMPLETED │
├────────────┼──────────────┼─────────────────┼───────────┤
│ Job #101   │ Job #102     │ Job #103        │ Job #98   │
│ Job #105   │ Job #104     │                 │ Job #99   │
└────────────┴──────────────┴─────────────────┴───────────┘
```

Status changes should be synchronized with the backend.

---

# 2. Revenue Chart

Create a chart showing:

- Daily revenue
- Weekly revenue
- Monthly revenue

Example:

```text
Revenue

300 ┤             █
250 ┤       █     █
200 ┤   █   █     █
150 ┤   █   █ █   █
100 ┤ █ █   █ █   █
 50 ┤ █ █ █ █ █   █
    └────────────────
      Mon Tue Wed Thu
```

---

# 3. Arabic / English

Add a language switcher:

```text
English | العربية
```

The application should correctly switch between LTR and RTL.

---

# 4. Dark Mode

Add:

```text
☀ Light
🌙 Dark
```

The selected preference should persist after refreshing the page.

---

# 5. Printable Invoice

Allow users to print an invoice:

```text
[ Print Invoice ]
```

The printed version should contain only the invoice information and be suitable for printing.

---

# 6. Vehicle Service Timeline

Create a visual service history:

```text
2026
 │
 ├── Jan 10
 │   Oil Change
 │   Completed
 │
 ├── Mar 21
 │   AC Repair
 │   Completed
 │
 └── Sep 15
     Brake Service
     In Progress
```

---

# 7. Notifications

Display notifications when important events occur.

Examples:

```text
Vehicle 1234 A is ready for pickup.

Invoice #1001 has been created.

Job #102 has been assigned to Mohammed.
```

---

# 8. Authentication

If the backend supports authentication, implement a login screen.

Example:

```text
┌─────────────────────────┐
│    CODECRAFT GARAGE     │
│                         │
│ Email                   │
│ [____________________]  │
│                         │
│ Password                │
│ [____________________]  │
│                         │
│ [ Login ]               │
└─────────────────────────┘
```

---

# 🚀 Performance

The application should avoid unnecessary API calls and rendering.

Consider:

- API caching
- Pagination
- Debounced search
- Lazy loading
- Component reuse
- Optimized images
- Efficient state management

---

# 🧪 Testing

Testing is encouraged for critical frontend functionality.

At minimum, consider testing:

- Customer form validation
- Vehicle form validation
- Job status display
- Invoice display
- Search/filter functionality
- API error handling
- Responsive behavior

---

# 📤 Submission Requirements

Participants must submit a complete and reviewable frontend project.

## 1. Public GitHub Repository

The repository must contain:

- Complete source code
- Clear project structure
- Meaningful commit history
- No unnecessary build artifacts
- No exposed secrets

---

## 2. README

The README must include:

- Project overview
- Technologies used
- Installation instructions
- Environment variables
- How to run the application
- Backend API configuration
- Project structure
- Features
- Known limitations

---

## 3. Environment Variables

API URLs and configuration should not be hardcoded.

Example:

```env
VITE_API_URL=http://localhost:8080/api
```

or:

```env
NEXT_PUBLIC_API_URL=http://localhost:8080/api
```

Do not commit sensitive credentials.

---

# 📝 Git Requirements

Use meaningful commits throughout the challenge.

Recommended commits:

```text
Initial frontend project setup

Create application layout and navigation

Build garage dashboard

Implement customer management

Implement vehicle management

Implement mechanic management

Implement service job interface

Add job status workflow

Implement invoice interface

Connect frontend to backend API

Add loading and error states

Add responsive design

Add final documentation
```

Avoid submitting the entire project as one commit.

---

# 📊 Evaluation Criteria

| Criteria                              |   Weight |
| ------------------------------------- | -------: |
| Functionality & API Integration       |      30% |
| UI/UX & Visual Design                 |      20% |
| Component Architecture & Code Quality |      15% |
| Customer / Vehicle / Job Workflow     |      15% |
| Invoice & OMR Display                 |      10% |
| Responsive Design                     |       5% |
| Git & Documentation                   |       5% |
| **Total**                             | **100%** |

---

# 👀 What Evaluators Will Look For

## Functionality

Can the evaluator successfully:

```text
Create Customer
      ↓
Register Vehicle
      ↓
Create Service Job
      ↓
Assign Mechanic
      ↓
Update Job Status
      ↓
Complete Job
      ↓
View Invoice
```

---

## UI/UX

The application should:

- Be easy to understand
- Have clear navigation
- Use consistent components
- Provide clear feedback
- Handle loading and errors
- Work on mobile and desktop

---

## API Integration

The evaluator will check that:

- Data comes from the backend
- CRUD operations work
- Changes are reflected in the UI
- Errors are handled correctly
- The frontend does not rely on hardcoded business data

---

# ⛔ Disallowed

The following are not allowed:

- Hardcoded customer/vehicle/job data as the main data source
- Hardcoded invoice totals
- Hardcoded dashboard statistics
- Fake API responses instead of the real backend
- Screenshots presented as the actual application
- Copying an entire existing garage management application

Static UI content such as labels, navigation names, and placeholder text is allowed.

---

# 🏁 Final Goal

Your final application should feel like a real garage management system.

A garage employee should be able to open the application and immediately understand:

```text
┌──────────────────────────────────────────────┐
│              CODECRAFT GARAGE                │
├──────────────────────────────────────────────┤
│                                              │
│  Cars       Jobs        Pickup      Revenue  │
│   8          6            2        245.500   │
│                                              │
├──────────────────────────────────────────────┤
│           CURRENT WORKSHOP JOBS              │
│                                              │
│  1234 A   Toyota Camry    AC Repair         │
│           Mohammed        IN PROGRESS        │
│                                              │
│  4567 B   Nissan Patrol   Oil Change        │
│           Ahmed           RECEIVED           │
│                                              │
│  8901 M   Toyota Yaris    Brake Service     │
│           Hassan          READY FOR PICKUP   │
│                                              │
└──────────────────────────────────────────────┘
```

The application should connect the complete garage workflow from **customer → vehicle → service job → mechanic → completion → invoice**.

---

# 🚗🔧 CodeCraft  2026

## Build the interface. Connect the workflow. Make the garage smarter.

**Good luck! 🇴🇲**
