#!/usr/bin/env bash
set -euo pipefail

DB_PASSWORD="${DB_PASSWORD:-app123}"

mkdir -p /run/mysqld
chown -R mysql:mysql /run/mysqld /var/lib/mysql

if [ ! -d /var/lib/mysql/mysql ]; then
    mariadb-install-db --user=mysql --datadir=/var/lib/mysql
fi

mariadbd --user=mysql --bind-address=0.0.0.0 &
database_pid=$!

for attempt in $(seq 1 30); do
    if mariadb-admin ping --silent; then
        break
    fi
    if [ "$attempt" -eq 30 ]; then
        echo "MariaDB no pudo iniciar"
        exit 1
    fi
    sleep 1
done

mariadb -uroot < /docker-init/schema.sql
mariadb -uroot < /docker-init/data.sql

mariadb -uroot <<SQL
CREATE USER IF NOT EXISTS '${DB_USERNAME}'@'%' IDENTIFIED BY '${DB_PASSWORD}';
ALTER USER '${DB_USERNAME}'@'%' IDENTIFIED BY '${DB_PASSWORD}';
GRANT ALL PRIVILEGES ON prueba_api.* TO '${DB_USERNAME}'@'%';
FLUSH PRIVILEGES;
SQL

if ! kill -0 "$database_pid" 2>/dev/null; then
    echo "MariaDB se detuvo durante la inicialización"
    exit 1
fi

exec java -jar /app/app.jar
