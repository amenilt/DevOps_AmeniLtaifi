# Backend - Gestion des projets (Spring Boot)

Application Spring Boot conteneurisee et deployee par un pipeline Jenkins.

## Pipeline CD
Git -> Jenkins -> Build Maven -> Docker Build -> Docker Push -> MySQL -> backend-app -> Verification (docker ps, docker logs)

## Images et conteneurs
- Image : backend-app:latest (publiee sur Docker Hub : amenilt/backend-app)
- Conteneurs : mysql, backend-app (reseau Docker app-net)
