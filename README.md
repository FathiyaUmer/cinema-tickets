Ticket Service Implementation

## Overview

This project implements a ticket purchasing service that enforces a defined set of business rules for ticket types, pricing, and seat allocation.

The service validates incoming requests, calculates the total payment, determines the number of seats to reserve, and integrates with external systems for payment processing and seat reservation.


---

## Business Rules

The following rules are enforced:

* There are three ticket types:

  * **Adult (£25)**
  * **Child (£15)**
  * **Infant (£0)**

* A maximum of **25 tickets** can be purchased in a single transaction

* **At least one Adult ticket** must be purchased when buying Child or Infant tickets

* Each **Infant must be accompanied by one Adult**

* **Infants do not require a seat**

---

## Approach

The solution is designed with clear separation of responsibilities:

### 1. Validation

* Validates account ID and input request
* Enforces all business rules before any external calls are made

### 2. Aggregation

* Ticket requests are aggregated by type using an `EnumMap`
* This simplifies downstream validation and calculations

### 3. Calculation

* Total cost is calculated based on ticket pricing
* Seat allocation excludes infants

### 4. Integration

* Payment is delegated to `TicketPaymentService`
* Seat reservation is delegated to `SeatReservationService`

External services are only invoked after all validations pass.

---

## Design Decisions

* **Separation of Concerns**
  Each responsibility (validation, calculation, integration) is handled in dedicated methods

* **Immutability**
  `TicketTypeRequest` is treated as an immutable value object

* **Defensive Programming**
  Input validation ensures invalid requests are rejected early

* **Readability & Maintainability**

  * Small, focused methods
  * Use of constants instead of magic numbers
  * Clear method naming

---

## Assumptions

* Any account ID greater than zero is valid
* External services are reliable and always succeed
* Ticket requests contain valid ticket types

---

## How to Run

### Clone the repository

```bash
git clone https://github.com/<your-username>/cinema-tickets.git
cd ticket-service
```

### Build the project

```bash
mvn clean install
```

### Run tests

```bash
mvn test
```

---

## Example Usage

```java
TicketService ticketService = new TicketServiceImpl();

ticketService.purchaseTickets(
    1L,
    new TicketTypeRequest(TicketTypeRequest.Type.ADULT, 2),
    new TicketTypeRequest(TicketTypeRequest.Type.CHILD, 1),
    new TicketTypeRequest(TicketTypeRequest.Type.INFANT, 1)
);
```

---

## Testing

Unit tests cover:

* Valid ticket purchases
* Business rule violations
* Edge cases (e.g. exceeding ticket limits, invalid inputs)

---

## Project Structure

* `TicketServiceImpl` — Core implementation
* `TicketTypeRequest` — Immutable request object
* `thirdparty.*` — External service integrations (not modified)

---

## Notes

This implementation prioritises clarity and correctness over unnecessary abstraction.
The goal is to provide a clean, maintainable solution that adheres strictly to the specified requirements.

---

## Author

Fathiya Umer
