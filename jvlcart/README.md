\# JVLCart – E-Commerce Backend Application



A backend e-commerce application developed using Java and Spring Boot, integrated with MySQL, containerized using Docker, and deployed on AWS EC2.



\## Project Overview



JVLCart is a REST API-based e-commerce backend designed to manage product-related operations and database interactions.



This project demonstrates practical experience in backend development, database integration, application security, containerization, and cloud deployment.



\## Technologies Used



\- \*\*Programming Language:\*\* Java 17

\- \*\*Backend Framework:\*\* Spring Boot

\- \*\*Security:\*\* Spring Security

\- \*\*ORM:\*\* Spring Data JPA, Hibernate

\- \*\*Database:\*\* MySQL 8.0

\- \*\*Build Tool:\*\* Maven

\- \*\*Containerization:\*\* Docker, Docker Compose

\- \*\*Container Registry:\*\* Docker Hub

\- \*\*Cloud Platform:\*\* AWS EC2

\- \*\*Operating System:\*\* Amazon Linux 2023

\- \*\*Version Control:\*\* Git and GitHub



\## Key Features



\- RESTful API development

\- Product management APIs

\- Product search and pagination

\- Database integration using Spring Data JPA and Hibernate

\- Spring Security configuration

\- Product image handling

\- Docker-based application deployment

\- MySQL container with persistent volume storage

\- Cloud deployment using AWS EC2



\## Project Architecture



The backend application runs inside a Docker container and communicates with a MySQL database container through a Docker network.



The application and database are deployed on an AWS EC2 instance.



\## Docker Deployment



The project includes:



\- Dockerfile for building the Spring Boot application image

\- Docker Compose configuration for backend and MySQL services

\- Persistent MySQL storage using Docker volumes

\- Environment variables for database configuration



\*\*Docker Hub Image:\*\*



`celsiajuvanitta/jvlcart-backend:v1`



\## AWS Deployment



The application was deployed on an Amazon EC2 instance using Amazon Linux 2023.



Deployment activities included:



\- EC2 instance configuration

\- Linux server setup

\- Docker installation and configuration

\- Pulling the backend image from Docker Hub

\- Running backend and MySQL containers

\- Configuring application connectivity

\- Transferring and serving product images



\## Running Locally



\### Prerequisites



\- Java 17

\- Maven

\- Docker Desktop

\- Git



\### Setup



1\. Clone this repository.

2\. Create a local `.env` file using the variable names defined in `.env.example`.

3\. Configure your database credentials locally.

4\. Start the services using:



```bash

docker compose up -d --build

```



5\. Access the backend API at:



`http://localhost:8081`



\### API Testing



Example product API:



`GET /api/products`



\## Project Scope



This repository contains the backend implementation. A separate frontend application has not yet been developed.



\## Author



\*\*Celsia Juvanitta J\*\*



Java Backend Development | Spring Boot | Docker | AWS
