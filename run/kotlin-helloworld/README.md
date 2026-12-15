# Cloud Run Kotlin Hello World

A Spring Boot WebFlux HTTP service written in Kotlin for [Cloud Run](https://cloud.google.com/run).
The service listens on the port specified by the `PORT` environment variable (default `8080`) and responds to `GET /` with `Hello <NAME>!` (default `Hello World!`).

## Prerequisites

* JDK 21 or later
* Apache Maven 3.9 or later
* [Google Cloud CLI](https://cloud.google.com/sdk/docs/install) configured with an active project
* Cloud Run Admin API, Cloud Build API, and Artifact Registry API enabled:

  ```bash
  gcloud services enable \
    run.googleapis.com \
    cloudbuild.googleapis.com \
    artifactregistry.googleapis.com
  ```

## Run locally

Start the Spring Boot server:

```bash
mvn spring-boot:run
```

Verify the endpoint from another terminal:

```bash
curl http://localhost:8080
```

Set `NAME` to customize the greeting:

```bash
NAME="Cloud Run" mvn spring-boot:run
```

## Run tests

```bash
mvn test
```

## Deploy to Cloud Run from source

Deploy using Google Cloud Buildpacks (configured for Java 21 in `project.toml`) with authentication required:

```bash
gcloud run deploy kotlin-helloworld \
  --source . \
  --region us-central1 \
  --no-allow-unauthenticated
```

Verify the deployed service through an authenticated local proxy:

```bash
gcloud run services proxy kotlin-helloworld --region us-central1
```

Open `http://localhost:8080` or run `curl http://localhost:8080` while the proxy is active.

## Build a container image with Jib

To build and push a container image directly to Artifact Registry without Docker, set `PROJECT_ID` and run Jib:

```bash
mvn compile jib:build \
  -Dimage="us-central1-docker.pkg.dev/${PROJECT_ID}/containers/kotlin-helloworld"
```

## Clean up

Delete the Cloud Run service when finished:

```bash
gcloud run services delete kotlin-helloworld --region us-central1
```
