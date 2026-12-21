# Free Deployment Guide (No Credit Card Required)

This project is pre-configured to deploy **100% free without a credit card** using:
- **MySQL**: [Aiven for MySQL](https://aiven.io/) (Free tier)
- **Apache Kafka**: [Aiven for Apache Kafka](https://aiven.io/) (Free tier)
- **Redis (GEO)**: [Upstash Redis](https://upstash.com/) or [Redis Cloud](https://redis.io/try-free/) (Free tier)
- **3 Spring Boot Microservices**: [Render](https://render.com/) (Free Docker Web Services)

---

## Step 1: Push Your Code to GitHub
Make sure your latest changes (including the `Dockerfile`s and env-var configs) are pushed to a GitHub repository.

> Your local MySQL password is no longer hardcoded in `ride-service/src/main/resources/application.yaml`.
> To run locally with a custom MySQL password, set `DB_PASSWORD` in your terminal/IDE:
> ```powershell
> $env:DB_PASSWORD="your-local-password"
> ```

---

## Step 2: Create Free Managed Services

### 2A. Redis (Upstash)
1. Sign up on **Upstash** with GitHub (no card required).
2. Create a **Redis** database (Free tier).
3. Copy:
   - **Host** (`REDIS_HOST`)
   - **Port** (`REDIS_PORT`, usually `6379`)
   - **Password** (`REDIS_PASSWORD`)
   - Set `REDIS_USERNAME=default` and `REDIS_SSL=true` (Upstash requires TLS/SSL).

### 2B. MySQL (Aiven)
1. Sign up on **Aiven** with GitHub/Google (no card required).
2. Create a **MySQL** service (Free plan).
3. Copy the JDBC URL format:
   - `DB_URL`: `jdbc:mysql://<HOST>:<PORT>/<DB_NAME>?sslMode=REQUIRED`
   - `DB_USERNAME`: `avnadmin`
   - `DB_PASSWORD`: `<your-aiven-mysql-password>`

### 2C. Apache Kafka (Aiven)
1. Inside the same Aiven project, create an **Apache Kafka** service (Free plan).
2. Enable **SASL authentication** (or copy your SASL/SSL credentials).
3. Copy:
   - `KAFKA_BOOTSTRAP_SERVERS`: `<HOST>:<PORT>`
   - `KAFKA_SECURITY_PROTOCOL`: `SASL_SSL`
   - `KAFKA_SASL_MECHANISM`: `SCRAM-SHA-256` *(check your Aiven service settings)*
   - `KAFKA_SASL_JAAS_CONFIG`:
     ```
     org.apache.kafka.common.security.scram.ScramLoginModule required username="<USER>" password="<PASSWORD>";
     ```
4. Create two Kafka topics in Aiven (if auto-create is disabled):
   - `ride.requested` (3 partitions)
   - `ride.matched` (3 partitions)

---

## Step 3: Deploy the 3 Services on Render

Sign up on **Render** with GitHub (no card required). Create **3 Web Services**, selecting **Docker** runtime and **Free** plan for each.

### 1. `location-service`
- **Root Directory**: `location-service`
- **Dockerfile Path**: `./Dockerfile`
- **Environment Variables**:
  | Key | Value |
  |---|---|
  | `REDIS_HOST` | `<upstash-host>` |
  | `REDIS_PORT` | `6379` |
  | `REDIS_USERNAME` | `default` |
  | `REDIS_PASSWORD` | `<upstash-password>` |
  | `REDIS_SSL` | `true` |

Copy the deployed URL (e.g., `https://location-service-xxxx.onrender.com`).

### 2. `matching-service`
- **Root Directory**: `matching-service`
- **Dockerfile Path**: `./Dockerfile`
- **Environment Variables**:
  | Key | Value |
  |---|---|
  | `LOCATION_SERVICE_URL` | `https://location-service-xxxx.onrender.com` |
  | `KAFKA_BOOTSTRAP_SERVERS` | `<aiven-kafka-host>:<port>` |
  | `KAFKA_SECURITY_PROTOCOL` | `SASL_SSL` |
  | `KAFKA_SASL_MECHANISM` | `SCRAM-SHA-256` |
  | `KAFKA_SASL_JAAS_CONFIG` | `org.apache.kafka.common.security.scram.ScramLoginModule required username="..." password="...";` |

### 3. `ride-service`
- **Root Directory**: `ride-service`
- **Dockerfile Path**: `./Dockerfile`
- **Environment Variables**:
  | Key | Value |
  |---|---|
  | `DB_URL` | `jdbc:mysql://<host>:<port>/<db>?sslMode=REQUIRED` |
  | `DB_USERNAME` | `avnadmin` |
  | `DB_PASSWORD` | `<aiven-mysql-password>` |
  | `KAFKA_BOOTSTRAP_SERVERS` | `<aiven-kafka-host>:<port>` |
  | `KAFKA_SECURITY_PROTOCOL` | `SASL_SSL` |
  | `KAFKA_SASL_MECHANISM` | `SCRAM-SHA-256` |
  | `KAFKA_SASL_JAAS_CONFIG` | `org.apache.kafka.common.security.scram.ScramLoginModule required username="..." password="...";` |

*(Render automatically injects `PORT` — all 3 services read `${PORT:...}`.)*

---

## Step 4: Verify Live Deployment
1. Open each service's `/actuator/health` URL (first request on Render free tier takes ~30–50 seconds to wake up).
2. `POST https://<location-url>/api/v1/locations/drivers/update` to add a driver.
3. `POST https://<ride-url>/api/v1/rides/request` to request a ride.
4. `GET https://<ride-url>/api/v1/rides/<rideId>` to confirm status moves to `ACCEPTED` with `driverId` assigned!
