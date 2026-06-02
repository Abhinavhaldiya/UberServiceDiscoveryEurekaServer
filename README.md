# Uber Service Discovery (Eureka Server)

This repository contains a **Netflix Eureka Server** application built with Spring Boot. It acts as a Service Discovery registry for a microservices architecture, allowing individual microservices to find and communicate with each other without hardcoding hostnames or ports.

## 🚀 Features

* **Service Registration:** Microservices can register themselves with this server upon startup.
* **Service Discovery:** Services can query the registry to find the network locations of other microservices.
* **Health Monitoring:** Eureka continuously monitors the health of registered services to ensure traffic is only routed to active, healthy instances.
* **Client-Side Load Balancing:** Integrates seamlessly with Spring Cloud LoadBalancer (or Ribbon) to distribute traffic across multiple instances of a service.
