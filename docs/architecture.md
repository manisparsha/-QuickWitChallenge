```mermaid
graph TD
    A[Frontend - React] --> B[Backend API - Spring Boot]
    B --> C[Question Service]
    B --> D[Player Service]
    B --> E[Game Service]
    C --> F[Question Bank]
    D --> G[Player Data]
    E --> H[Game Logic]
```