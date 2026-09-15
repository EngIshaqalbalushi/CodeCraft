# CodeCraft Auto Garage

A car garage management system for workshops in Muscat, Oman. The project is designed around the CodeStacker appointment and operations pattern, adapted for vehicle servicing, mechanic assignments, service tracking, and OMR invoicing.

## Project Status

This workspace currently contains the project requirements and seed data for the frontend and backend tracks. The application implementation can be built from these specifications and datasets.

## Project Structure

```text
.
├── FE/
│   ├── README.md
│   └── frontend-data.json
├── BE/
│   ├── README.md
│   └── backend-data.json
└── README.md
```

## Product Scope

The system should allow garage staff to:

- Manage customers and their contact information.
- Register vehicles and associate them with customers.
- Manage mechanics and their specialties.
- Create and assign service jobs.
- Track vehicles currently inside the workshop.
- Move service jobs through a controlled status flow.
- Generate invoices in OMR.
- Calculate Oman VAT automatically at 5%.
- View garage statistics, revenue, and current workshop activity.
- Support English and Arabic user interfaces.

## Core Entities

### Customer

A vehicle owner with a name, phone number, email address, and creation date. One customer may own multiple vehicles.

### Vehicle

A vehicle linked to a customer. The model includes plate number, make, model, year, color, mileage, and service history.

### Mechanic

A garage employee with a specialty such as engine repair, electrical work, diagnostics, tires, or AC and cooling.

### Service Job

A service request for a vehicle. Each job has a customer, vehicle, service type, assigned mechanic, description, status, and timestamps.

### Invoice

A bill for completed services and parts. Invoice totals are calculated in OMR and include 5% Oman VAT.

## Service Job Status Flow

Service jobs must follow this order:

```text
RECEIVED
    |
    v
IN_PROGRESS
    |
    v
READY_FOR_PICKUP
    |
    v
COMPLETED
```

Invalid status transitions should be rejected by the backend.

## Oman Plate Validation

The intended plate format is:

```text
12345 A
45678 M
89012 R
```

The plate consists of five digits, a space, and one Arabic or Latin letter. Examples such as `ABC 123`, `12345`, and `A 1234` are invalid.

## Data Files

### Frontend data

[FE/frontend-data.json](FE/frontend-data.json) contains the UI data contract, including:

- Application identity and currency settings.
- Navigation items.
- Dashboard summary values.
- Recent service jobs.
- Revenue information.
- Supported languages.

### Backend data

[BE/backend-data.json](BE/backend-data.json) contains seed records for:

- Garage information.
- Customers.
- Vehicles.
- Mechanics.
- Service jobs.
- Service types.
- Invoice-related data.

The seed data should be imported idempotently so restarting the backend does not create duplicates.

## Frontend Requirements

The frontend should provide the following screens:

- Dashboard with cars currently in the garage, active jobs, pickup-ready vehicles, completed jobs, and today's revenue.
- Customer management.
- Vehicle management and service history.
- Mechanic management and assigned jobs.
- Service job management with status updates and mechanic assignment.
- Invoice listing and invoice details.
- English and Arabic language support.
- Responsive layouts for desktop and mobile screens.

See [FE/README.md](FE/README.md) for the complete frontend challenge requirements.

## Backend Requirements

The backend should expose REST APIs for:

- Customer CRUD operations.
- Vehicle CRUD operations and service history.
- Mechanic CRUD operations and assigned jobs.
- Service job CRUD operations.
- Mechanic assignment.
- Service job status updates.
- Vehicles and jobs currently in the workshop.
- Invoice creation and retrieval.
- Dashboard statistics and revenue summaries.

See [BE/README.md](BE/README.md) for the complete backend challenge requirements.

## Invoice Calculation

All invoice amounts use OMR. The calculation should follow:

```text
subtotal = labor + parts
vat = subtotal * 0.05
total = subtotal + vat
```

The invoice response should expose the subtotal, VAT amount, VAT rate, and final total separately.

## Recommended Development Setup

The current folders contain specifications and JSON seed data. Once implementation files are added, document the exact commands in the track-specific READMEs.

A typical setup will be:

```powershell
# Frontend
cd FE
npm install
npm run dev

# Backend
cd BE
# Install the dependencies defined by the backend implementation
# Start the API using the command documented in BE/README.md
```

## Quality Expectations

- Keep frontend and backend concerns separated.
- Validate request data at the API boundary.
- Enforce valid service-job transitions.
- Calculate VAT server-side rather than trusting client totals.
- Use clear HTTP status codes and useful error responses.
- Keep seed imports repeatable and idempotent.
- Add tests for plate validation, job transitions, invoice totals, and vehicle service history.
- Do not commit generated build output or local environment files.

## License

This project is intended for educational and portfolio use.
