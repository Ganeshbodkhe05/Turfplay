# TurfDay - Production-Ready Full-Stack Architecture

## Monorepo Structure

```
Turfplay/
├── backend/                      # Spring Boot API
│   ├── src/main/java/com/turfday
│   │   ├── config                # Security, CORS, Admin seed
│   │   ├── controller            # Auth/Admin/Owner/User/File APIs
│   │   ├── dto                   # API contracts
│   │   ├── entity                # JPA entities
│   │   ├── enums                 # Roles & statuses
│   │   ├── repository            # Data access
│   │   ├── security              # JWT filter/service
│   │   ├── service               # Business services
│   │   └── util                  # Slot generator utility
│   └── src/main/resources/application.yml
└── frontend/                     # React + Vite app
    ├── src/api                   # Axios client
    ├── src/components            # Reusable UI parts
    ├── src/context               # Auth state (Context API)
    ├── src/pages                 # Public/User/Owner/Admin pages
    ├── src/routes                # Role-protected routing
    └── src/styles                # Tailwind styling
```

## Backend Highlights
- JWT authentication with BCrypt password encryption.
- Role-based access controls: ADMIN, OWNER, USER.
- CORS enabled for React frontend.
- Turf approval lifecycle (PENDING/APPROVED/REJECTED).
- Slot auto-generation utility from operating hours.
- Booking uniqueness constraint to prevent double booking.
- File upload endpoint for multiple turf images.
- Admin seeding on startup if missing.

## Default Admin Seed
- Username: `ganeshbodakhe`
- Password: `Gnb@7447719609` (BCrypt-encoded before persistence)
- Role: `ADMIN`
- Status: `ACTIVE`

> For production, move credentials to environment variables (`ADMIN_USERNAME`, `ADMIN_PASSWORD`, `ADMIN_EMAIL`).

## REST API Coverage
- Auth: `/auth/register`, `/auth/login`, `/auth/forgot-password`, `/auth/reset-password`
- Admin: `/admin/users`, `/admin/turfs`, `/admin/turf/*`, `/admin/bookings`, `/admin/dashboard`
- Owner: `/owner/turf`, `/owner/turf/{id}`, `/owner/bookings`
- User: `/turfs`, `/turfs/nearby`, `/bookings`, `/bookings/user`

## INR Currency Rule
- Price and payment fields are represented in INR (₹) across backend entities and frontend views.

## Database Schema (PostgreSQL)
See `backend/schema.sql` for DDL.

## Axios Integration Example
```js
import client from './api/client'

const { data } = await client.post('/bookings', {
  turfId: 12,
  date: '2026-09-10',
  timeSlot: '18:00-19:00',
  paymentMode: 'UPI'
})
```
