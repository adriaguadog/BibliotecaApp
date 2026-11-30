# Biblioteca Stephen King (JavaFX)

Aplicación de escritorio hecha con **JavaFX** que permite registrarse, iniciar sesión y gestionar una biblioteca de libros de Stephen King. Importa el catálogo desde una API pública, busca libros por ID y guarda una lista de favoritos que se puede exportar e importar desde un fichero.

## Funcionalidades

- **Registro de usuarios:** formulario con nombre, apellidos, email, DNI, edad, sexo y contraseña. Valida que no falte ningún dato.
- **Inicio de sesión:** comprueba email y contraseña contra los usuarios registrados.
- **Menú de usuario:**
    - Importar el catálogo de libros desde la API.
    - Buscar información de un libro por ID, haciendo una petición a la API.
    - Guardar un libro del catálogo en favoritos por ID.
    - Ver y eliminar la lista de favoritos.
    - Exportar e importar favoritos a un fichero.
    - Cerrar sesión y volver al login.
- **Interfaz con estilo propio:** todas las vistas comparten una hoja de estilos CSS (`styles.css`).

## Tecnologías

| Área | Tecnología |
|---|---|
| Lenguaje | Java (JDK 23 o superior) |
| Interfaz | JavaFX 25 (FXML + CSS) |
| Peticiones HTTP | `java.net.http.HttpClient` |
| JSON | `org.json` y Gson |
| Persistencia de favoritos | Serialización de objetos de Java (`ObjectOutputStream`) |
| API | [Stephen King API](https://stephen-king-api.onrender.com/api/) |

## Estructura del proyecto
src/main
├── java/org/example/proyectoss_javafx
│ ├── HelloApplication.java
│ ├── controller
│ │ ├── LoginController.java # Inicio de sesión
│ │ ├── FormController.java # Registro de usuarios
│ │ ├── MenuController.java # Menú principal y cierre de sesión
│ │ ├── APIController.java # Peticiones a la API
│ │ ├── BibliotecaController.java # Lógica de favoritos
│ │ └── FileController.java # Exportar e importar favoritos
│ ├── data/DataSet.java # Lista de usuarios en memoria
│ ├── model/ # Usuario, Libro, Biblioteca
│ └── utils/ # AlertCreation, DialogCreation
└── resources/org/example/proyectoss_javafx
├── login-view.fxml
├── form-view.fxml
├── menu-view.fxml
└── styles.css


## Requisitos

- JDK 23 o superior.
- Maven, con las dependencias de JavaFX, Gson y `org.json` ya definidas en el `pom.xml`.
- Conexión a internet para importar el catálogo y buscar libros.

## Cómo ejecutarlo

1. Descarga o clona este repositorio y ábrelo en tu IDE (por ejemplo, IntelliJ IDEA).
2. Deja que Maven descargue las dependencias.
3. Ejecuta la clase `HelloApplication`, o desde la terminal:
   ```bash
   mvn clean javafx:run
   ```

## Cómo se usa

1. Al abrir la aplicación aparece el **login**. Si no tienes cuenta, pulsa **Registrarse**.
2. Rellena el formulario de registro y pulsa **Enviar**. Volverás al login.
3. Inicia sesión con el email y la contraseña que registraste.
4. En el menú:
    - **Importar libros** carga el catálogo desde la API.
    - **Guardar libro en favoritos (id)** añade un libro del catálogo a tu lista. Primero tienes que importar el catálogo.
    - **Buscar información sobre un libro (id)** consulta un libro en la API.
    - Marca **ver favoritos** para mostrar la lista, y usa **Eliminar de la lista** para quitar un libro.
    - **Exportar favoritos** e **Importar favoritos** guardan y recuperan la lista en `src/main/resources/favoritos.obj`.
    - **Cerrar sesión** te devuelve al login.

## Notas y limitaciones

- Los usuarios se guardan **solo en memoria** (`DataSet`). Al cerrar la aplicación se pierden.
- El catálogo y la lista de favoritos viven en la sesión del menú. Si cierras sesión sin exportar los favoritos, se pierden.
- Las contraseñas se guardan en texto plano. Es un proyecto educativo y no debe usarse tal cual en producción.
- La API está alojada en un servicio gratuito, así que la primera petición puede tardar unos segundos en responder.

## Posibles mejoras

- Guardar usuarios en una base de datos y cifrar las contraseñas.
- Mostrar el catálogo completo en una tabla o lista, y no solo los favoritos.
- Guardar los favoritos de forma automática por usuario.

## Autor

Adriana · [github.com/adriaguadog](https://github.com/adriaguadog)