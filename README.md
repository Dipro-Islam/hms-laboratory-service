### run with local profile
mvn spring-boot:run -P local

# deploy
cd /home/somch/somch_dev/laboratory-service ; \
sudo docker compose -f laboratory-docker-compose.yml --profile dev down ; \
sudo docker image rm  shaiful365/laboratory-service-0.0.1 ; \
git pull ; \
mvn clean package ; \
sudo docker build -t shaiful365/laboratory-service-0.0.1 . ; \
sudo docker compose -f laboratory-docker-compose.yml --profile dev up -d

# swagger
http://localhost:9021/api/v1/lis/swagger-ui/index.html
