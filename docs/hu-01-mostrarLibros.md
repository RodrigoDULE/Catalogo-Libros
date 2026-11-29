# HU-01: Mostrar Libros

```mermaid
sequenceDiagram
    autonumber

    actor Usuario
    participant App as App
    participant Lista as useTodosLibros / useDetallesLibro
    participant Paginacion as Paginacion
    participant Buscador as BarraBuscadora
    participant ServicioFront as servicioLibros / mappearLibrosDTO
    participant Controlador as LibroControlador
    participant ServicioBack as ServicioLibro
    participant Repositorio as repositorioLibros
    participant Libro as Libro

    Note over Usuario,App: Carga inicial del catalogo

    Usuario->>App: Accede al catalogo (/)
    App->>Lista: useTodosLibros(paginacion, criterio)
    Lista->>ServicioFront: recuperaLibrosDTO(pagina, 8)
    ServicioFront->>Controlador: GET /api/publica/todos<br/>?numeroPagina=&numeroLibros=

    Controlador->>ServicioBack: librosDisponibles(pagina, numeroLibros)
    ServicioBack->>Repositorio: findAll(Pageable)
    Repositorio->>Libro: Consulta los libros disponibles
    Libro-->>Repositorio: Listado de entidades Libro
    Repositorio-->>ServicioBack: Page<Libro>

    ServicioBack->>Libro: Convierte Libro a LibroDTO
    Libro-->>ServicioBack: Datos del libro
    ServicioBack-->>Controlador: Page<LibroDTO>
    Controlador-->>ServicioFront: 200 OK<br/>Page<LibroDTO>
    ServicioFront-->>Lista: libros mapeados
    Lista-->>App: Array de LibroDTO
    App-->>Usuario: Muestra las tarjetas de libros

    opt Cambiar de pagina
        Usuario->>Paginacion: Presiona siguiente o anterior
        Paginacion->>App: setPaginacion(nuevaPagina)
        App->>Lista: useTodosLibros(nuevaPagina, "")
        Lista->>ServicioFront: recuperaLibrosDTO(nuevaPagina, 8)
        ServicioFront->>Controlador: GET /api/publica/todos
        Controlador->>ServicioBack: librosDisponibles(...)
        ServicioBack->>Repositorio: findAll(Pageable)
        Repositorio-->>ServicioBack: Nueva Page<Libro>
        ServicioBack-->>Controlador: Page<LibroDTO>
        Controlador-->>ServicioFront: 200 OK
        ServicioFront-->>Lista: libros mapeados
        Lista-->>App: Array de LibroDTO
        App-->>Usuario: Actualiza el listado
    end

    opt Buscar por criterio
        Usuario->>Buscador: Ingresa texto y presiona Enter o "Buscador"
        Buscador->>App: setCriterio(texto)
        App->>Lista: useTodosLibros(paginacion, criterio)
        Lista->>ServicioFront: recuperaLibrosCriterioDTO(criterio)
        ServicioFront->>Controlador: GET /api/publica/buscar<br/>?criterio=

        Controlador->>ServicioBack: encuentraPorCriterio(criterio)
        ServicioBack->>Repositorio: findByNomLibContainingIgnoreCase(criterio)
        Repositorio->>Libro: Busca coincidencias por titulo
        Libro-->>Repositorio: Libros encontrados
        Repositorio-->>ServicioBack: List<Libro>

        alt Se encontraron libros
            ServicioBack-->>Controlador: List<LibroDTO>
            Controlador-->>ServicioFront: 200 OK<br/>List<LibroDTO>
            ServicioFront-->>Lista: libros mapeados
            Lista-->>App: Array de LibroDTO
            App-->>Usuario: Muestra los resultados
        else No hay coincidencias
            ServicioBack-->>Controlador: List vacia
            Controlador-->>ServicioFront: 200 OK<br/>[]
            ServicioFront-->>Lista: []
            Lista-->>App: Array vacio
            App-->>Usuario: Muestra el catalogo sin coincidencias
        end
    end

    opt Ver detalles de un libro
        Usuario->>App: Hace clic en una tarjeta
        App->>Usuario: Navega a /libros/:id
        App->>Lista: useDetallesLibro(id)
        Lista->>ServicioFront: recuperaDetallesLibroDTO(id)
        ServicioFront->>Controlador: GET /api/publica/seleccionado<br/>?idLibro=

        Controlador->>ServicioBack: encuentraDetallesLibro(id)
        ServicioBack->>Repositorio: findByIdLibro(id)
        Repositorio->>Libro: Consulta el libro seleccionado

        alt El libro existe
            Libro-->>Repositorio: Entidad Libro
            Repositorio-->>ServicioBack: Libro
            ServicioBack-->>Controlador: LibroDTO
            Controlador-->>ServicioFront: 200 OK<br/>LibroDTO
            ServicioFront-->>Lista: libro mapeado
            Lista-->>App: LibroDTO seleccionado
            App-->>Usuario: Muestra portada, datos y sinopsis

            App->>Lista: Solicita libros recomendados
            Lista->>ServicioFront: recuperaXAutor(autor)
            ServicioFront->>Controlador: GET /api/publica/filtroxautor<br/>?nombreAutor=&cantidadLibros=3
            Controlador->>ServicioBack: recuperaLibrosAutor(autor, 3)
            ServicioBack->>Repositorio: findByAutorLibroContainingIgnoreCase(...)
            Repositorio-->>ServicioBack: Page<Libro>
            ServicioBack-->>Controlador: Page<LibroDTO>
            Controlador-->>ServicioFront: 200 OK
            ServicioFront-->>Lista: libros mapeados
            Lista-->>App: Recomendados por autor
            App-->>Usuario: Muestra "Mas libros" del autor
        else El libro no existe
            Libro-->>Repositorio: null
            Repositorio-->>ServicioBack: null
            ServicioBack-->>Controlador: null
            Controlador-->>ServicioFront: Respuesta sin detalle
            ServicioFront-->>Lista: []
            Lista-->>App: seleccionado = null
            App-->>Usuario: No muestra detalle del libro
        end
    end
```

## Explicación de Secuencia

---

### 1. Interacción del usuario con el flujo inicial
- La interfaz de usuario accede al hook **useTodosLibros**, el cual solicita la información necesaria y comunica los cambios de página o criterio de búsqueda al servicio **servicioLibros**.
- **servicioLibros** realiza las peticiones HTTP al backend utilizando la URL, los parámetros y, cuando corresponda, los encabezados requeridos por el endpoint.
- **LibroControlador** expone los endpoints REST, valida los parámetros recibidos y determina las operaciones HTTP admitidas, como `GET` o `POST`.
- **ServicioLibro** procesa la solicitud recibida y aplica la lógica necesaria antes de interactuar con la capa de persistencia.
- **repositorioLibros** consulta, registra, actualiza o elimina entidades `Libro` mediante JPA. La información se almacena en PostgreSQL.

### 2. Lógica de negocio y persistencia de datos
- **ServicioLibro** recibe la información enviada por el frontend. Por ejemplo, al buscar por título, solicita a **repositorioLibros** los registros que coincidan con el criterio o con el identificador indicado.
- Si existen coincidencias, el servicio transforma las entidades `Libro` en objetos **LibroDTO** antes de enviarlas al frontend.
- El uso de DTO permite controlar los datos que se exponen y evitar que la representación interna de las entidades de la base de datos sea utilizada directamente por la interfaz.

### 3. Confirmación y Finalización
- Se filtran los libros que contienen las coincidencias segun el criterio escrito por el usuario.
