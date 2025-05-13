# test-scala-spring

http://localhost:8080 \
http://localhost:8080/v2/api-docs
# Install to kind-kind:
```
curl -Lo ./kind https://kind.sigs.k8s.io/dl/latest/kind-linux-amd64
chmod +x ./kind
ls ./kind
sudo mv ./kind /usr/local/bin/kind

kind delete cluster
kind create cluster

aws ecr get-login-password --region us-east-1 | docker login --username AWS --password-stdin 274603885496.dkr.ecr.us-east-1.amazonaws.com

kubectl create secret docker-registry ecr-secret \
--docker-server=${AWS_ID}.dkr.ecr.${AWS_REGION}.amazonaws.com \
--docker-username=AWS \
--docker-password=$(aws ecr get-login-password --region us-east-1)
```
Copy k8s files from github action to /k8s
```
kubectl apply -n testing -f k8s
kubectl port-forward service/scala-spring-app-service 8080:80 -n testing

```
# Postgres

## as postgres
```
CREATE USER userapp1 WITH PASSWORD '${DB_PASS}';
GRANT userapp1 TO postgres;
CREATE DATABASE test OWNER userapp1;
GRANT USAGE, CREATE ON SCHEMA public TO userapp1;
ALTER USER userapp1 SET search_path TO public;
```
## as userapp1
```
CREATE TABLE users (
id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
username VARCHAR(255) NOT NULL,
password VARCHAR(255) NOT NULL,
enabled BOOLEAN DEFAULT TRUE,
CONSTRAINT u_username_users UNIQUE (username)
);

CREATE TABLE authorities (
id BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
username VARCHAR(255) NOT NULL,
authority VARCHAR(255) NOT NULL,
CONSTRAINT fk_authorities_users FOREIGN KEY (username) REFERENCES users (username)
);

INSERT INTO users (username, password, enabled) VALUES ('root', '$2a$12$FalV6AlqO0bo/DwHRNImvuikAvJud5Z17eYp6ShGEi6z4UBPnO4ae', true), ('user', '$2a$12$S4HyuY9tKzzf9wvkOqBAMuhQskNvmAPCdw3SvTpiEJmqoMOPaB/J.', true), ('admin', '$2a$12$gzT/XNIIhOkCvTpBAmS3CeHYHu5Q7gMOIJd2qns1TYM/QZkhVh086', true);
INSERT INTO authorities (username, authority) VALUES ('root', 'ROLE_user'), ('root', 'ROLE_admin'), ('user', 'ROLE_user'), ('admin', 'ROLE_admin');
```