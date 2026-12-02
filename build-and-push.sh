#!/bin/bash

DOCKER_USERNAME="2025sl93072"
REPO_DIR="/Users/I578418/disaster-recovery-platform"

SERVICES=(
  "health-monitor-service"
  "service-registry-service"
  "incident-trigger-service"
  "failover-manager-service"
  "incident-notification-service"
  "recovery-action-service"
  "gateway-service"
  "eureka-service-discovery"
  "admin-service"
)

echo "Building and pushing all images to Docker Hub as $DOCKER_USERNAME..."

for svc in "${SERVICES[@]}"; do
  echo ""
  echo "=== $svc ==="
  cd "$REPO_DIR/$svc"
  docker build -t "$DOCKER_USERNAME/drp-$svc:latest" .
  docker push "$DOCKER_USERNAME/drp-$svc:latest"
  echo "Pushed: $DOCKER_USERNAME/drp-$svc:latest"
done

echo ""
echo "All images pushed successfully!"
