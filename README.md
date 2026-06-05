# Load Balancer Demo (Polyglot)

This repository contains load balancer demonstrations using Nginx and Docker Compose across three different backend technologies:

1. **[Node.js (Express)](file:///c:/Users/premm/Desktop/Projects/Being_Infinity/Docker_exercise/node-server)** - Runs Nginx at `http://localhost:7070`
2. **[Python (Flask)](file:///c:/Users/premm/Desktop/Projects/Being_Infinity/Docker_exercise/python-server)** - Runs Nginx at `http://localhost:8080`
3. **[Spring Boot (Java)](file:///c:/Users/premm/Desktop/Projects/Being_Infinity/Docker_exercise/springboot-server)** - Runs Nginx at `http://localhost:9090`

## Structure

Each directory is a self-contained demonstration:
- `docker-compose.yaml`: Configures three instances of the backend service (`backend1`, `backend2`, `backend3`) and one Nginx load balancer (`loadbalancer`).
- `nginx.conf`: Nginx configuration to round-robin proxy traffic across the three replicas.
- `app/`: Contains the backend source code and `Dockerfile`.

## How to Run

Navigate into any server directory and run:

```bash
docker-compose up --build
```

### Demonstration
Open your browser at the specified local port, and refresh to see Nginx distribute requests across the three backends in round-robin fashion. Each backend displays its unique hostname (container ID) in a random color generated at startup.
