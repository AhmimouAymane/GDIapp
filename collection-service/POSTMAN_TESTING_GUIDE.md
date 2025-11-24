# Postman Testing Guide - Collection Service API

## Base URL
```
http://localhost:8081/api
```

---

## 1. Driver Endpoints

### Create a Driver
**POST** `http://localhost:8081/api/drivers`

**Body (JSON):**
```json
{
  "nom": "Dupont",
  "prenom": "Jean",
  "numeroPermis": "DL123456",
  "telephone": "+33123456789",
  "email": "jean.dupont@example.com",
  "dateEmbauche": "2024-01-15",
  "status": "AVAILABLE"
}
```

### Get All Drivers
**GET** `http://localhost:8081/api/drivers`

### Get Driver by ID
**GET** `http://localhost:8081/api/drivers/{id}`
Example: `http://localhost:8081/api/drivers/1`

### Get Driver by Email
**GET** `http://localhost:8081/api/drivers/email/{email}`
Example: `http://localhost:8081/api/drivers/email/jean.dupont@example.com`

### Get Drivers by Status
**GET** `http://localhost:8081/api/drivers/status/{status}`
Example: `http://localhost:8081/api/drivers/status/AVAILABLE`
Status values: `AVAILABLE`, `BUSY`, `OFF_DUTY`

### Update Driver
**PUT** `http://localhost:8081/api/drivers/{id}`

**Body (JSON):**
```json
{
  "nom": "Dupont",
  "prenom": "Jean",
  "numeroPermis": "DL123456",
  "telephone": "+33123456789",
  "email": "jean.dupont@example.com",
  "dateEmbauche": "2024-01-15",
  "status": "BUSY"
}
```

### Delete Driver
**DELETE** `http://localhost:8081/api/drivers/{id}`

---

## 2. Truck Endpoints

### Create Truck
**POST** `http://localhost:8081/api/trucks`

**Body (JSON):**
```json
{
  "immatriculation": "AB-123-CD",
  "marque": "Mercedes",
  "modele": "Actros",
  "capaciteMaximale": 15000,
  "dateAchat": "2023-06-01",
  "dateDernierEntretien": "2024-11-01",
  "status": "AVAILABLE"
}
```

### Get All Trucks
**GET** `http://localhost:8081/api/trucks`

### Get Truck by ID
**GET** `http://localhost:8081/api/trucks/{id}`

### Get Truck by Immatriculation
**GET** `http://localhost:8081/api/trucks/immatriculation/{immatriculation}`
Example: `http://localhost:8081/api/trucks/immatriculation/AB-123-CD`

### Get Trucks by Status
**GET** `http://localhost:8081/api/trucks/status/{status}`
Status values: `AVAILABLE`, `IN_USE`, `MAINTENANCE`

### Update Truck
**PUT** `http://localhost:8081/api/trucks/{id}`

### Delete Truck
**DELETE** `http://localhost:8081/api/trucks/{id}`

---

## 3. Collection Route Endpoints

### Create Route
**POST** `http://localhost:8081/api/routes`

**Body (JSON):**
```json
{
  "nom": "Route Centre-Ville",
  "description": "Collecte dans le centre-ville de Paris",
  "dateDebut": "2024-11-23T08:00:00",
  "dateFin": "2024-11-23T12:00:00",
  "distanceEstimee": 45.5,
  "dureeEstimee": 240,
  "nombreConteneurs": 25,
  "optimise": true,
  "driverId": 1,
  "truckId": 1
}
```

**Note:** Use `driverId` and `truckId` (not nested objects). These must reference existing driver and truck IDs.

### Get All Routes
**GET** `http://localhost:8081/api/routes`

### Get Route by ID
**GET** `http://localhost:8081/api/routes/{id}`

### Get Routes by Driver
**GET** `http://localhost:8081/api/routes/driver/{driverId}`

### Get Routes by Truck
**GET** `http://localhost:8081/api/routes/truck/{truckId}`

### Get Routes by Optimise Status
**GET** `http://localhost:8081/api/routes/optimise/{true|false}`

### Update Route
**PUT** `http://localhost:8081/api/routes/{id}`

### Delete Route
**DELETE** `http://localhost:8081/api/routes/{id}`

---

## 4. Schedule Endpoints

### Create Schedule
**POST** `http://localhost:8081/api/schedules`

**Body (JSON):**
```json
{
  "dateHeureDebut": "2024-11-23T08:00:00",
  "dateHeureFin": "2024-11-23T16:00:00",
  "notes": "Collecte matin et après-midi",
  "status": "PLANNED",
  "driverId": 1,
  "truckId": 1,
  "routeId": 1
}
```

**Note:** Use `driverId`, `truckId`, and `routeId` (not nested objects). `routeId` is optional, but `driverId` and `truckId` are required.

### Get All Schedules
**GET** `http://localhost:8081/api/schedules`

### Get Schedule by ID
**GET** `http://localhost:8081/api/schedules/{id}`

### Get Schedules by Status
**GET** `http://localhost:8081/api/schedules/status/{status}`
Status values: `PLANNED`, `IN_PROGRESS`, `COMPLETED`, `CANCELLED`

### Get Schedules by Driver
**GET** `http://localhost:8081/api/schedules/driver/{driverId}`

### Get Schedules by Truck
**GET** `http://localhost:8081/api/schedules/truck/{truckId}`

### Update Schedule
**PUT** `http://localhost:8081/api/schedules/{id}`

### Delete Schedule
**DELETE** `http://localhost:8081/api/schedules/{id}`

---

## Testing Workflow

### Step 1: Create a Driver
1. Use POST `/api/drivers` with the driver JSON
2. Note the `id` from the response

### Step 2: Create a Truck
1. Use POST `/api/trucks` with the truck JSON
2. Note the `id` from the response

### Step 3: Create a Route (optional)
1. Use POST `/api/routes` with driver and truck IDs
2. Note the `id` from the response

### Step 4: Create a Schedule
1. Use POST `/api/schedules` with driver, truck, and optionally route IDs

### Step 5: Test Queries
- Get all drivers: GET `/api/drivers`
- Get all trucks: GET `/api/trucks`
- Get schedules by driver: GET `/api/schedules/driver/{driverId}`

---

## Postman Collection Setup

1. **Create a new Collection** in Postman named "Collection Service API"
2. **Set Base URL variable:**
   - Go to Variables tab
   - Add variable: `base_url` = `http://localhost:8081/api`
3. **Use the variable in requests:** `{{base_url}}/drivers`

---

## Headers

All requests should include:
```
Content-Type: application/json
Accept: application/json
```

---

## Status Codes

- `200 OK` - Successful GET, PUT requests
- `201 Created` - Successful POST requests
- `204 No Content` - Successful DELETE requests
- `404 Not Found` - Resource not found
- `400 Bad Request` - Invalid request data
- `500 Internal Server Error` - Server error

