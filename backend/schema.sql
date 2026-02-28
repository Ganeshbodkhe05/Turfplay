CREATE TABLE users (
  id BIGSERIAL PRIMARY KEY,
  username VARCHAR(255) UNIQUE NOT NULL,
  name VARCHAR(255) NOT NULL,
  email VARCHAR(255) UNIQUE NOT NULL,
  password VARCHAR(255) NOT NULL,
  role VARCHAR(20) NOT NULL,
  status VARCHAR(20) NOT NULL
);

CREATE TABLE turfs (
  id BIGSERIAL PRIMARY KEY,
  owner_id BIGINT NOT NULL,
  name VARCHAR(255) NOT NULL,
  sport_type VARCHAR(255) NOT NULL,
  location VARCHAR(255) NOT NULL,
  latitude DOUBLE PRECISION NOT NULL,
  longitude DOUBLE PRECISION NOT NULL,
  price_ininr NUMERIC(12,2) NOT NULL,
  approval_status VARCHAR(20) NOT NULL,
  status VARCHAR(20) NOT NULL,
  open_time TIME NOT NULL,
  close_time TIME NOT NULL
);

CREATE TABLE turf_features (
  turf_id BIGINT NOT NULL REFERENCES turfs(id) ON DELETE CASCADE,
  feature VARCHAR(255)
);

CREATE TABLE turf_images (
  turf_id BIGINT NOT NULL REFERENCES turfs(id) ON DELETE CASCADE,
  image_url VARCHAR(500)
);

CREATE TABLE bookings (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT NOT NULL,
  turf_id BIGINT NOT NULL,
  booking_date DATE NOT NULL,
  time_slot VARCHAR(50) NOT NULL,
  status VARCHAR(20) NOT NULL,
  payment_mode VARCHAR(20) NOT NULL,
  payment_status VARCHAR(20) NOT NULL,
  CONSTRAINT uk_turf_date_slot UNIQUE (turf_id, booking_date, time_slot)
);

CREATE TABLE password_reset_tokens (
  id BIGSERIAL PRIMARY KEY,
  user_id BIGINT NOT NULL,
  token VARCHAR(255) UNIQUE NOT NULL,
  expiry_date TIMESTAMP NOT NULL
);
