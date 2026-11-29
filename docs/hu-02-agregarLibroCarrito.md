# HU-02: Agregar un libro al carrito

```mermaid
sequenceDiagram
    autonumber

    actor Cliente
    participant Detalles as DetallesLibro
    participant Auth0 as Auth0
    participant Hook as useAgregarCarrito
    participant Servicio as ServicioAgregarCarrito
    participant Controlador as CarritoCompraControlador
    participant Negocio as ServicioCarritoCompras
    participant RepoUsuario as RepositorioUsuario
    participant RepoLibro as repositorioLibros
    participant RepoCarrito as RepositorioCarritoCompras
    participant Usuario as Usuario
    participant Carrito as CarritoCompras
    participant Intermedia as UsuarioCarrito
    participant Libro as Libro

    Cliente->>Detalles: Selecciona la cantidad
    Cliente->>Detalles: Presiona "Agregar al Carrito"

    Detalles->>Auth0: Verifica isAuthenticated
    alt El cliente no inicio sesion
        Auth0-->>Detalles: Usuario no autenticado
        Detalles-->>Cliente: Muestra una alerta de registro
    else El cliente inicio sesion
        Auth0-->>Detalles: Usuario autenticado y user.sub disponible
        Detalles->>Hook: agregarItem(idUsuario, idLibro,<br/>cantidad, precio)
        Hook->>Auth0: Solicita el accessToken()
        Auth0-->>Hook: Access token

        alt El accessToken no esta disponible
            Hook-->>Detalles: false
            Detalles-->>Cliente: Muestra "NO se pudo agregar el libro"
        else El accessToken esta disponible
            Hook->>Servicio: AgregarItemCarrito(item, accessToken)
            Servicio->>Controlador: POST /api/carritoCompra/agregaCarrito<br/>Authorization: Bearer token<br/>Body: CarritoComprasDTO

            Controlador->>Negocio: agregaItemCarrito(entity)
            Negocio->>RepoUsuario: findByauth0ID(idUsuario)
            RepoUsuario-->>Negocio: Usuario

            Negocio->>RepoLibro: findByIdLibro(idLibro)
            RepoLibro-->>Negocio: Libro

            Negocio->>Usuario: getCarritoCompra()
            Usuario-->>Negocio: Carrito actual o null

            Negocio->>Libro: getDisponibles()
            Libro-->>Negocio: Stock disponible

            alt Stock insuficiente o cantidad menor a 1
                Negocio-->>Controlador: false
                Controlador-->>Servicio: 200 OK - false
                Servicio-->>Hook: false
                Hook-->>Detalles: false
                Detalles-->>Cliente: Muestra "NO se pudo agregar el libro"
            else Stock disponible
                alt El usuario no tiene carrito
                    Negocio->>Carrito: Crea un nuevo CarritoCompras
                    Negocio->>Intermedia: Crea UsuarioCarrito
                    Negocio->>Intermedia: Asigna cantidad y precio unitario
                    Negocio->>Intermedia: Calcula el subtotal
                    Negocio->>Intermedia: Asocia carrito y libro
                    Negocio->>Carrito: Agrega la relacion intermedia
                    Negocio->>Usuario: Asigna el nuevo carrito
                    Negocio->>RepoCarrito: save(carrito)
                    RepoCarrito-->>Negocio: Carrito guardado
                    Negocio->>RepoUsuario: save(usuario)
                    RepoUsuario-->>Negocio: Usuario actualizado
                else El usuario ya tiene carrito
                    Negocio->>Carrito: estaDentroCarrito(libro)
                    alt El libro ya esta dentro del carrito
                        Carrito-->>Negocio: true
                        Negocio-->>Controlador: false
                        Controlador-->>Servicio: 200 OK - false
                        Servicio-->>Hook: false
                        Hook-->>Detalles: false
                        Detalles-->>Cliente: Muestra "NO se pudo agregar el libro"
                    else El libro no esta dentro del carrito
                        Negocio->>Intermedia: Crea UsuarioCarrito
                        Negocio->>Intermedia: Asigna cantidad y precio unitario
                        Negocio->>Intermedia: Calcula el subtotal
                        Negocio->>Intermedia: Asocia carrito y libro
                        Negocio->>Carrito: Agrega la relacion intermedia
                        Negocio->>Carrito: Incrementa la cantidad total
                        Negocio->>RepoCarrito: save(carrito)
                        RepoCarrito-->>Negocio: Carrito actualizado
                        Negocio->>RepoUsuario: save(usuario)
                        RepoUsuario-->>Negocio: Usuario actualizado
                    end
                end

                Negocio-->>Controlador: true
                Controlador-->>Servicio: 200 OK - true
                Servicio-->>Hook: response.data
                Hook-->>Detalles: true
                Detalles-->>Cliente: Muestra "Libro agregado correctamente"
            end
        end
    end
```

## Explicación del proceso

### 1. Validación en la interfaz

- El usuario selecciona la cantidad de ejemplares y presiona el botón **Agregar al Carrito**.
- `DetallesLibro` verifica si existe una sesión activa con Auth0 antes de enviar la solicitud.
- Si el cliente no inició sesión, el sistema muestra una alerta y no realiza una petición al backend.
- Si el usuario está autenticado, se obtiene su identificador `sub` y se solicita un token de acceso.

### 2. Solicitud HTTP

- `useAgregarCarrito` prepara los datos del item: identificador del usuario, identificador del libro, cantidad y precio unitario.
- `ServicioAgregarCarrito` envía una petición `POST` al endpoint `/api/carritoCompra/agregaCarrito`.
- La petición incluye el objeto `CarritoComprasDTO` en el cuerpo y el token JWT en el encabezado `Authorization`.

### 3. Procesamiento en el backend

- `CarritoCompraControlador` recibe el DTO y delega la operación a `ServicioCarritoCompras`.
- El servicio recupera el usuario mediante su identificador Auth0 y obtiene el libro mediante su identificador.
- Después valida que exista suficiente disponibilidad para la cantidad solicitada.
- Si el usuario no tiene carrito, crea un `CarritoCompras`, una relación `UsuarioCarrito` y guarda ambos registros.
- Si el usuario ya tiene carrito, verifica que el libro no haya sido agregado previamente.

### 4. Persistencia y respuesta

- `UsuarioCarrito` almacena la cantidad solicitada, el precio unitario y el subtotal calculado.
- `RepositorioCarritoCompras` guarda el carrito y sus relaciones gracias a la configuración de persistencia en cascada.
- La operación responde `true` cuando el item se agrega correctamente y `false` cuando no hay stock, el usuario no está autenticado o el libro ya está dentro del carrito.