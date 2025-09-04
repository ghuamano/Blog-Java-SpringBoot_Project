# Progetto Blog

## Project Description
Progetto Blog is a web application built with Java and Spring Boot that provides a simple blogging platform. Users can manage posts, authors, and comments through a secure web interface and RESTful APIs. The project demonstrates modern Java development practices, including authentication, database integration, and template-based web views. It is designed for educational purposes and as a foundation for more advanced web applications.

This application is ideal for learning about:
- Full-stack development with Spring Boot
- Implementing CRUD operations
- User authentication and security
- Integrating SQL databases
- Building RESTful APIs and web interfaces

## Features
- User authentication and authorization
- CRUD operations for posts, authors, and comments
- REST API endpoints
- Web interface with HTML templates
- SQL database integration


## Technologies Used
* Java 21
* Spring Boot (Web, Data JPA, Security, DevTools, Test, Thymeleaf)
* ModelMapper
* MySQL Connector/J
* Maven
* Thymeleaf
* SQL (H2 or MySQL)

## Project Structure
- `src/main/java/it/aulab/progetto_blog/` - Main Java source code
- `src/main/resources/templates/` - HTML templates for web views
- `src/main/resources/static/` - Static resources (CSS, JS, images)
- `src/main/resources/application.properties` - Application configuration
- `sql/` - SQL scripts for database setup

## Getting Started
1. Clone the repository:
   ```bash
   git clone <repository-url>
   ```
2. Navigate to the project directory:
   ```bash
   cd progetto-blog
   ```
3. Run the application using Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Access the web interface at `http://localhost:8080`

## Database
- The project includes SQL scripts in the `sql/` folder for creating, dropping, and inserting initial data into the database.
- You can configure the database connection in `src/main/resources/application.properties`.

## License
This project is licensed under the MIT License.

## Author
Guillermo Huaman

---

# Progetto Blog (Italiano)

Questo è un progetto Java Spring Boot per una piattaforma di blogging semplice. L'applicazione consente agli utenti di creare, leggere, aggiornare ed eliminare post, autori e commenti. Include autenticazione, API RESTful e un'interfaccia web per la gestione dei contenuti.

## Funzionalità
- Autenticazione e autorizzazione degli utenti
- Operazioni CRUD per post, autori e commenti
- Endpoint API REST
- Interfaccia web con template HTML
- Integrazione con database SQL

## Tecnologie Utilizzate
- Java 21
- Spring Boot (Web, Data JPA, Security, DevTools, Test, Thymeleaf)
- ModelMapper
- MySQL Connector/J
- Maven
- Thymeleaf
- SQL (H2 o MySQL)

## Struttura del Progetto
- `src/main/java/it/aulab/progetto_blog/` - Codice sorgente Java principale
- `src/main/resources/templates/` - Template HTML per le viste web
- `src/main/resources/static/` - Risorse statiche (CSS, JS, immagini)
- `src/main/resources/application.properties` - Configurazione dell'applicazione
- `sql/` - Script SQL per la configurazione del database

## Avvio Rapido
1. Clona il repository:
   ```bash
   git clone <repository-url>
   ```
2. Vai nella cartella del progetto:
   ```bash
   cd progetto-blog
   ```
3. Avvia l'applicazione con Maven:
   ```bash
   ./mvnw spring-boot:run
   ```
4. Accedi all'interfaccia web su `http://localhost:8080`

## Database
- Il progetto include script SQL nella cartella `sql/` per creare, eliminare e inserire dati iniziali nel database.
- Puoi configurare la connessione al database in `src/main/resources/application.properties`.

## Licenza
Questo progetto è distribuito con licenza MIT.

## Autore
Guillermo Huaman
