# HU-04: Mostrar libros recomendados

```mermaid
sequenceDiagram
    autonumber

    actor Cliente
    participant App as App
    participant Hook as useRecomendado
    participant Mapper as mappearLibrosDTO
    participant ServicioFront as servicioLibros
    participant Controlador as LibroControlador
    participant ServicioBack as ServicioLibro
    participant Repositorio as repositorioLibros
    participant BaseDatos as PostgreSQL
    participant Panel as RecomendacionLibro

    Cliente->>App: Abre la página principal
    App->>Hook: Inicializa useRecomendado()
    Hook->>Mapper: recuperarecomendacion()
    Mapper->>ServicioFront: recuperaLibrosRecomnedados()
    ServicioFront->>Controlador: GET /api/controladorLibros/api/publica/recomendado

    Controlador->>ServicioBack: libroAleatorio()
    ServicioBack->>Repositorio: findByRandomLibro()
    Repositorio->>BaseDatos: SELECT * FROM libros<br/>ORDER BY RANDOM() LIMIT 5
    BaseDatos-->>Repositorio: Hasta 5 libros seleccionados aleatoriamente
    Repositorio-->>ServicioBack: List<Libro>

    alt Se encontraron libros
        ServicioBack->>ServicioBack: Convierte cada Libro a LibroDTO
        ServicioBack-->>Controlador: List<LibroDTO>
        Controlador-->>ServicioFront: 200 OK - List<LibroDTO>
        ServicioFront-->>Mapper: Datos de los libros
        Mapper->>Mapper: Mapea los resultados a LibroDTO del frontend
        Mapper-->>Hook: Lista de recomendaciones
        Hook->>Hook: Guarda la lista en recomendados
        Hook-->>App: recomendados e indice inicial (0)
        App->>Panel: Renderiza el libro recomendado en indice 0
        Panel-->>Cliente: Muestra título, autor, precio y disponibilidad

        opt Hay al menos dos recomendaciones
            loop Cada 5 segundos mientras el componente siga activo
                Hook->>Hook: Avanza el indice circularmente
                Hook-->>App: Nuevo indice de recomendación
                App->>Panel: Actualiza el libro mostrado
                Panel-->>Cliente: Muestra la siguiente recomendación
            end
        end

        opt El cliente selecciona "Explorar"
            Cliente->>Panel: Hace clic en "Explorar"
            Panel->>App: clickNotificacion()
            App->>Cliente: Navega a /libros/{idLibro}
        end
    else No hay libros recomendados
        ServicioBack-->>Controlador: Lista vacía o null
        Controlador-->>ServicioFront: 409 Conflict
        ServicioFront-->>Mapper: Error HTTP
        Mapper-->>Hook: No se actualiza la lista
        Hook-->>App: recomendados permanece vacío
        App-->>Cliente: No muestra el panel de recomendaciones
    end
```

## Explicación del proceso

### 1. Solicitud de recomendaciones

- Al montar la aplicación, `App` ejecuta el hook `useRecomendado`.
- El hook solicita una sola vez las recomendaciones mediante `mappearLibrosDTO.recuperarecomendacion()`.
- El servicio frontend realiza una petición `GET` al endpoint público `/api/controladorLibros/api/publica/recomendado`. Esta operación no requiere autenticación.

### 2. Selección aleatoria en el backend

- `LibroControlador` delega la solicitud a `ServicioLibro.libroAleatorio()`.
- El servicio llama a `repositorioLibros.findByRandomLibro()`.
- El repositorio ejecuta una consulta nativa a PostgreSQL que ordena los libros aleatoriamente y limita el resultado a cinco registros.
- Si existen resultados, el servicio convierte cada entidad `Libro` en un `LibroDTO` y el controlador responde con `200 OK`.
- Si no hay resultados, el controlador responde con `409 Conflict`.

### 3. Presentación y rotación

- El servicio frontend y el mapper convierten la respuesta al formato utilizado por la aplicación.
- `useRecomendado` guarda la lista y mantiene el índice del libro que se presenta.
- Cuando hay dos o más recomendaciones, el hook avanza el índice cada cinco segundos y vuelve al primero al llegar al final de la lista.
- `App` muestra el elemento actual mediante el componente `RecomendacionLibro`, con su título, autor, precio y disponibilidad.

### 4. Navegación al detalle

- Cuando el cliente presiona **Explorar**, la aplicación navega a `/libros/{idLibro}` usando el identificador de la recomendación seleccionada.