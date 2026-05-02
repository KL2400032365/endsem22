# FSAD End Exam Hotel Service

This is a Spring Boot application for hotel creation and update operations using JPA.

## Package structure
- `com.klef.fsad.exam`
  - `model.Hotel`
  - `repository.HotelRepository`
  - `service.HotelService`
  - `service.HotelServiceImpl`
  - `controller.HotelController`
  - `FsadEndExamApplication`

## Database
- H2 in-memory database named `fsadendexam`
- H2 console available at `http://localhost:8080/h2-console`

## Endpoints
- `POST /api/hotels` — add a new hotel
- `PUT /api/hotels/{id}` — update an existing hotel
- `GET /api/hotels/{id}` — retrieve a hotel by ID
- `GET /api/hotels` — list all hotels

## JSON example

### Add hotel (POST)

```json
{
  "hotelId": 101,
  "name": "Ocean View",
  "date": "2026-05-02",
  "status": "AVAILABLE",
  "location": "Goa",
  "rating": 5,
  "pricePerNight": 4500.0,
  "description": "Sea-facing rooms"
}
```

### Update hotel (PUT)

```json
{
  "hotelId": 101,
  "name": "Ocean View Deluxe",
  "date": "2026-05-02",
  "status": "BOOKED",
  "location": "Goa",
  "rating": 5,
  "pricePerNight": 5200.0,
  "description": "Updated price and status"
}
```

## Run

From the `hotel-springboot` directory:

```bash
mvn spring-boot:run
```

If Maven is not installed, install it or use your IDE to run `FsadEndExamApplication`.

## Notes
- `hotelId` is mandatory for adding hotels.
- The application uses `LocalDate` for `date` values.
