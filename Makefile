.PHONY: help up down logs ps test clean

help:
	@echo "PostgreSQL Server - Available commands:"
	@echo ""
	@echo "  make up                Start the PostgreSQL server"
	@echo "  make down              Stop the PostgreSQL server"
	@echo "  make logs              View server logs"
	@echo "  make ps                Show running containers"
	@echo "  make clean             Remove server and data"
	@echo "  make shell             Connect to PostgreSQL via psql"
	@echo "  make dump              Create database backup"
	@echo "  make help              Display this help message"

up:
	docker-compose up -d
	@echo "PostgreSQL server started. Waiting for health check..."
	@sleep 2
	docker-compose ps

down:
	docker-compose down

logs:
	docker-compose logs -f postgres

ps:
	docker-compose ps

clean:
	docker-compose down -v
	@echo "PostgreSQL server and data removed"

shell:
	docker-compose exec postgres psql -U postgres -d myapp

dump:
	docker-compose exec postgres pg_dump -U postgres myapp > backup_$(shell date +%Y%m%d_%H%M%S).sql
	@echo "Backup created successfully"

test:
	docker-compose exec postgres pg_isready -U postgres
