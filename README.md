# Catálogo de libros (Backend-Focused)

An online bookstore web application powered by a **Spring Boot** backend and a **React + TypeScript** frontend. Users can browse the catalog, filter books by title, save books to their favorites, and manage quantities in a shopping cart. Authentication and role-based access control are handled via **Auth0**.

---

##  Features

-  **Search & Filter:** Find books by title.
-  **Favorites:** Save books to a personal favorites list.
-  **Shopping Cart:** Add books and adjust item quantities.
-  **Authentication & Roles:** Secure login and role-based access using Auth0 and Spring Security.

---

##  Tech Stack

| Layer | Technologies |
| :--- | :--- |
| **Backend** | Java 17+, Spring Boot, Spring Web, Spring Security, Spring Data JPA, Maven |
| **Frontend** | React, TypeScript, HTML, CSS (Vite) |
| **Database** | PostgreSQL |
| **Auth** | Auth0 |

---

##  Prerequisites

Make sure you have the following installed before running the project:

- [Java 17+](https://adoptium.net/)
- [Maven](https://maven.apache.org/)
- [Node.js & npm](https://nodejs.org/)
- [PostgreSQL](https://www.postgresql.org/)
- A free [Auth0](https://auth0.com/) account

---

## Getting Started

### 1. Clone the Repository

```bash
git clone [https://github.com/RodrigoDULE/Catalogo-Libros](https://github.com/RodrigoDULE/Catalogo-Libros)
cd Catalogo-Libros
```

### 2. Configure Auth0

1. Create an account on [Auth0](https://auth0.com/) and register a **Single Page Application** to get your **Domain** and **Client ID**.
2. In the Auth0 dashboard, create an **API** and copy its **Identifier** (e.g., `https://mi-api-spring.com`). This will be your `audience`.
3. Authorize your application to access the API.

### 3. Configure the Frontend

Navigate to the frontend directory:

```bash
cd frontend_cat
```

Create a `.env` file in `frontend_cat/` with the following environment variables:

```env
VITE_CONTRASENA_DOMINIO="your-domain.auth0.com"
VITE_CLIENTE_ID="your-client-id"
VITE_API_AUDIENCE="[https://mi-api-spring.com](https://mi-api-spring.com)"
VITE_AUTHO_ROLES_CLAIM="[https://catalogo.example/roles](https://catalogo.example/roles)"
```

>  **Security Note:** Never commit your `.env` file to version control. Make sure it is listed in `.gitignore`.

### 4. Configure the Backend & Database

1. Create a new database in **PostgreSQL**.
2. Open `src/main/resources/application.properties` and update your database credentials:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/your_database_name
spring.datasource.username=your_username
spring.datasource.password=your_password
```

3. Run the backend once (Step 6) so JPA generates the tables, then optionally seed the `libros` table with sample data:

<details>
<summary> Click to view sample SQL seed data</summary>

```sql
INSERT INTO libros (en_stock, precio, autor_libro, titulo_libro, sinopsis_libro, url_imagen)
VALUES
(50, 21.50, 'Yuval Noah Harari', 'Sapiens: De animales a dioses', 'Un recorrido fascinante por la historia de la humanidad desde la evolución hasta la era moderna.', '[https://covers.openlibrary.org/b/isbn/9788499926223-L.jpg](https://covers.openlibrary.org/b/isbn/9788499926223-L.jpg)'),
(35, 18.99, 'Frank Herbert', 'Dune', 'En el desértico planeta Arrakis, el joven Paul Atreides debe sobrevivir a traiciones políticas y liderar a los fremen.', '[https://covers.openlibrary.org/b/isbn/9780441172719-L.jpg](https://covers.openlibrary.org/b/isbn/9780441172719-L.jpg)'),
(80, 14.50, 'Stephen King', 'El resplandor', 'Un escritor acepta un trabajo como cuidador de invierno en un hotel aislado donde fuerzas sobrenaturales acechan a su familia.', '[https://covers.openlibrary.org/b/isbn/9780307743657-L.jpg](https://covers.openlibrary.org/b/isbn/9780307743657-L.jpg)'),
(45, 24.00, 'Isaac Asimov', 'Fundación', 'Un matemático desarrolla la psicohistoria para predecir la caída del Imperio Galáctico y preservar el conocimiento humano.', '[https://covers.openlibrary.org/b/isbn/9780553293357-L.jpg](https://covers.openlibrary.org/b/isbn/9780553293357-L.jpg)'),
(60, 16.20, 'Isabel Allende', 'La casa de los espíritus', 'La saga de la familia Trueba a lo largo de cuatro generaciones en un país sudamericano marcado por cambios políticos.', '[https://covers.openlibrary.org/b/isbn/9788401352898-L.jpg](https://covers.openlibrary.org/b/isbn/9788401352898-L.jpg)'),
(110, 12.99, 'James Clear', 'Hábitos atómicos', 'Una guía práctica sobre cómo pequeños cambios diarios pueden transformar tus hábitos y generar resultados extraordinarios.', '[https://covers.openlibrary.org/b/isbn/9780735211292-L.jpg](https://covers.openlibrary.org/b/isbn/9780735211292-L.jpg)'),
(25, 29.50, 'Patrick Rothfuss', 'El nombre del viento', 'La historia de Kvothe, un hombre legendario que relata su vida desde su infancia como artista itinerante hasta convertirse en mago.', '[https://covers.openlibrary.org/b/isbn/9788401337208-L.jpg](https://covers.openlibrary.org/b/isbn/9788401337208-L.jpg)'),
(70, 15.80, 'Agatha Christie', 'Diez negritos', 'Diez personas sin relación aparente son invitadas a una isla aislada donde comienzan a ser asesinadas una por una.', '[https://covers.openlibrary.org/b/isbn/9780062073488-L.jpg](https://covers.openlibrary.org/b/isbn/9780062073488-L.jpg)'),
(40, 19.90, 'Haruki Murakami', 'Tokio blues (Norwegian Wood)', 'Un joven recuerda su época universitaria en el Tokio de los años sesenta y su compleja relación con dos mujeres muy distintas.', '[https://covers.openlibrary.org/b/isbn/9788483835043-L.jpg](https://covers.openlibrary.org/b/isbn/9788483835043-L.jpg)'),
(95, 13.50, 'Juan Rulfo', 'Pedro Páramo', 'Un hombre viaja al pueblo fantasma de Comala en busca de su padre, descubriendo que todos sus habitantes están muertos.', '[https://covers.openlibrary.org/b/isbn/9788437604183-L.jpg](https://covers.openlibrary.org/b/isbn/9788437604183-L.jpg)');
```

*Replace `libros` with your actual table name if different.*

</details>

### 5. Install Frontend Dependencies

```bash
cd frontend_cat
npm install
```

### 6. Run the Project

**Start the Backend** (from the root directory):

```bash
mvn clean compile
mvn spring-boot:run
```

**Start the Frontend** (in a separate terminal):

```bash
cd frontend_cat
npm run dev
```

Open the local URL displayed by Vite in your browser (typically `http://localhost:5173`).

---

##  Project Structure

```text
Catalogo-Libros/
├── frontend_cat/          # React + TypeScript app (Vite)
├── src/
│   └── main/
│       ├── java/          # Backend source code (Spring Boot)
│       └── resources/     # application.properties
└── pom.xml                # Maven dependencies & configuration
```
## Author ;)

**Rodrigo Duque León** — [@RodrigoDULE](https://github.com/RodrigoDULE)
