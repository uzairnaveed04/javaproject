#!/usr/bin/env bash
# wait-for-it.sh

host="$1"
shift
port="$1"
shift
timeout=60

echo "Waiting for $host:$port..."

for i in $(seq 1 $timeout); do
  nc -z "$host" "$port" && break
  sleep 1
done

echo "$host:$port is available"
exec "$@"