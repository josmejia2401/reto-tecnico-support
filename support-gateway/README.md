# Support Gateway (NestJS)

API Gateway en NestJS que expone endpoints para:
- Autenticación (`/gateway/auth/login`)
- Usuarios (`/gateway/users/...`)
- Tickets (`/gateway/tickets/...`)

Proxy transparente hacia el backend en Spring Boot.

## Configuración

- Variable de entorno opcional:
  - `BACKEND_URL` (por defecto: `http://localhost:8080/api`)

## Scripts

```bash
npm install
npm run start:dev   # desarrollo
npm run build       # compilar
npm start           # ejecutar compilado
```

## Endpoints principales

- `POST /gateway/auth/login`
- `GET /gateway/users`
- `GET /gateway/users/:id`
- `POST /gateway/users`
- `PUT /gateway/users/:id`
- `DELETE /gateway/users/:id`
- `GET /gateway/tickets`
- `GET /gateway/tickets/:id`
- `POST /gateway/tickets`
- `PUT /gateway/tickets/:id`
- `DELETE /gateway/tickets/:id`
