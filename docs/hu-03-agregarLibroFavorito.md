# HU-03: Agregar un libro a favoritos

```mermaid
sequenceDiagram
    autonumber

    actor Cliente
    participant Detalles as DetallesLibro
    participant Auth0 as Auth0
    participant Hook as useAgregarFavorito
    participant Servicio as SerrvicioFavorito
    participant Controlador as FavoritoControlador
    participant Negocio as ServicioFavorito
    participant RepoUsuario as RepositorioUsuario
    participant RepoLibro as repositorioLibros
    participant RepoFavorito as RepositorioFavorito
    participant Usuario as Usuario
    participant Favorito as Favorito
    participant Libro as Libro

    Cliente->>Detalles: Presiona "Agregar a Favorito"
    Detalles->>Auth0: Verifica isAuthenticated

    alt El cliente no inicio sesion
        Auth0-->>Detalles: Usuario no autenticado
        Detalles-->>Cliente: Solicita iniciar sesion
    else El cliente inicio sesion
        Auth0-->>Detalles: Usuario autenticado y user.sub disponible
        Detalles->>Hook: agregar(seleccionado.idLibro)
        Hook->>Hook: Verifica que idLibro tenga valor

        alt El identificador del libro no es valido
            Hook-->>Detalles: false
            Detalles-->>Cliente: Muestra "El libro ya existe..." o un error
        else El identificador del libro es valido
            Hook->>Auth0: Solicita el accessToken()
            Auth0-->>Hook: Access token

            alt El accessToken no esta disponible
                Hook-->>Detalles: false
                Detalles-->>Cliente: Muestra "El libro ya existe..."
            else El accessToken esta disponible
                Hook->>Servicio: AgregarLibFavorito(FavoritoDTO, accessToken)
                Servicio->>Controlador: POST /agregarfavorito/libfav<br/>Authorization: Bearer token<br/>Body: FavoritoDTO

                Controlador->>Negocio: agregaLibroFavorito(entity)
                Negocio->>RepoUsuario: findByauth0ID(auth0ID)
                RepoUsuario-->>Negocio: Usuario
                Negocio->>RepoLibro: findByIdLibro(idLibro)
                RepoLibro-->>Negocio: Libro

                Negocio->>Usuario: getFavorito()
                Usuario-->>Negocio: Favorito actual o null

                alt El usuario no tiene apartado de favoritos
                    Negocio->>Favorito: Crea un nuevo Favorito
                    Negocio->>Favorito: setTotal_libros(1)
                    Negocio->>Favorito: setLibros(libro)
                    Negocio->>Usuario: setFavorito(favorito)
                    Negocio->>RepoFavorito: save(favorito)
                    RepoFavorito-->>Negocio: Favorito guardado
                    Negocio->>RepoUsuario: save(usuario)
                    RepoUsuario-->>Negocio: Usuario actualizado
                    Negocio-->>Controlador: true
                    Controlador-->>Servicio: 200 OK - true
                    Servicio-->>Hook: response
                    Hook-->>Detalles: true
                    Detalles-->>Cliente: Muestra "Libro agregado correctamente"
                else El usuario ya tiene favoritos
                    Negocio->>Favorito: existeDentro(libro)
                    alt El libro ya esta en favoritos
                        Favorito-->>Negocio: true
                        Negocio-->>Controlador: false
                        Controlador-->>Servicio: 200 OK - false
                        Servicio-->>Hook: false
                        Hook-->>Detalles: false
                        Detalles-->>Cliente: Muestra "El libro ya existe dentro de tus favoritos"
                    else El libro no esta en favoritos
                        Favorito-->>Negocio: false
                        Negocio->>Favorito: setTotal_libros(1)
                        Negocio->>Favorito: setLibros(libro)
                        Negocio->>RepoFavorito: save(favorito)
                        RepoFavorito-->>Negocio: Favorito actualizado
                        Negocio->>RepoUsuario: save(usuario)
                        RepoUsuario-->>Negocio: Usuario actualizado
                        Negocio-->>Controlador: true
                        Controlador-->>Servicio: 200 OK - true
                        Servicio-->>Hook: response
                        Hook-->>Detalles: true
                        Detalles-->>Cliente: Muestra "Libro agregado correctamente"
                    end
                end
            end
        end
    end
```

## Explicación del proceso

### 1. Validación en la interfaz

- El usuario selecciona el botón **Agregar a Favorito** desde la página de detalles.
- `DetallesLibro` verifica si existe una sesión activa mediante Auth0.
- Si el cliente no inició sesión, el sistema muestra una alerta y no continúa con la solicitud.
- Si el cliente está autenticado, se obtiene su identificador `sub` y el identificador del libro seleccionado.

### 2. Solicitud HTTP

- `useAgregarFavorito` valida que el identificador del libro tenga valor y solicita un token de acceso.
- `SerrvicioFavorito` envía una petición `POST` al endpoint `/agregarfavorito/libfav`.
- El cuerpo contiene un `FavoritoDTO` con `auth0ID` e `idLibroAgregar`, mientras que el token JWT se envía en el encabezado `Authorization`.

### 3. Procesamiento en el backend

- `FavoritoControlador` recibe el DTO y delega la operación a `ServicioFavorito`.
- El servicio recupera al usuario mediante su identificador Auth0 y el libro mediante su identificador.
- Si el usuario no tiene un apartado de favoritos, crea una entidad `Favorito`, agrega el libro y actualiza la relación del usuario.
- Si el usuario ya tiene favoritos, verifica si el libro está registrado para evitar duplicados.

### 4. Persistencia y respuesta

- `Favorito` mantiene la cantidad total de libros y la relación con las entidades `Libro`.
- `RepositorioFavorito` persiste el apartado de favoritos y `RepositorioUsuario` actualiza la relación del usuario.
- La operación responde `true` cuando el libro se agrega correctamente.
- Responde `false` cuando el libro ya existe en favoritos o no se puede obtener un token válido.