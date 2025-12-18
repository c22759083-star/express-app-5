# PostgreSQL Server Setup

A Docker-based PostgreSQL server setup with automatic initialization and health checks.

## Prerequisites

- Docker
- Docker Compose

## Quick Start

### 1. Clone or navigate to the project directory

```bash
cd /path/to/project
```

### 2. Configure environment variables (optional)

Copy `.env.example` to `.env` and customize settings:

```bash
cp .env.example .env
```

Default credentials:
- **User**: postgres
- **Password**: postgres
- **Database**: myapp
- **Port**: 5432

### 3. Start the PostgreSQL server

```bash
docker-compose up -d
```

### 4. Verify the server is running

```bash
docker-compose ps
docker-compose logs postgres
```

### 5. Connect to PostgreSQL

#### Using psql CLI

```bash
psql -h localhost -p 5432 -U postgres -d myapp
```

#### Using Docker

```bash
docker-compose exec postgres psql -U postgres -d myapp
```

#### Using a connection string

```
postgresql://postgres:postgres@localhost:5432/myapp
```

## Configuration

### Environment Variables

Edit the `.env` file to configure:

- `POSTGRES_USER`: PostgreSQL username
- `POSTGRES_PASSWORD`: PostgreSQL password
- `POSTGRES_DB`: Default database name
- `POSTGRES_PORT`: Port to expose PostgreSQL on
- `POSTGRES_INITDB_ARGS`: Additional initialization arguments

### Initialization Scripts

SQL scripts in the `init-scripts/` directory are executed automatically when the container starts for the first time. Add `.sql` files to this directory to initialize your database schema.

**Important**: Initialization scripts only run on first startup. To re-run them, delete the `postgres_data/` volume.

## Common Tasks

### Stop the server

```bash
docker-compose down
```

### Remove the server and data

```bash
docker-compose down -v
```

### View logs

```bash
docker-compose logs -f postgres
```

### Create a database dump

```bash
docker-compose exec postgres pg_dump -U postgres myapp > backup.sql
```

### Restore from a dump

```bash
docker-compose exec -T postgres psql -U postgres myapp < backup.sql
```

### Create a new database

```bash
docker-compose exec postgres createdb -U postgres new_database_name
```

### Create a new user

```bash
docker-compose exec postgres createuser -U postgres --interactive
```

## Architecture

- **Image**: postgres:16-alpine (lightweight PostgreSQL 16)
- **Volume**: `postgres_data/` - persists database files
- **Network**: `postgres_network` - bridge network for container communication
- **Health Check**: Automatic verification every 10 seconds
- **Restart Policy**: Automatic restart unless manually stopped

## Security Considerations

⚠️ **Important for Production:**

1. Change default credentials in `.env`
2. Use strong, complex passwords
3. Never commit `.env` to version control (add to `.gitignore`)
4. Consider using Docker secrets for sensitive data
5. Restrict network access using firewall rules
6. Enable SSL/TLS connections for production

## Troubleshooting

### Port already in use

If port 5432 is already in use, change `POSTGRES_PORT` in `.env`:

```bash
POSTGRES_PORT=5433
```

### Cannot connect to server

Check if the container is running:

```bash
docker-compose ps
```

View logs for errors:

```bash
docker-compose logs postgres
```

### Initialization scripts not running

Initialization scripts only run on first container startup. To rerun them:

```bash
docker-compose down -v
docker-compose up -d
```

### Permission denied errors

Ensure Docker daemon is running and you have sufficient permissions:

```bash
docker ps
```

## Additional Resources

- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Docker Documentation](https://docs.docker.com/)
- [Docker Compose Documentation](https://docs.docker.com/compose/)
