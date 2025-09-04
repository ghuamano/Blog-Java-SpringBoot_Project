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
