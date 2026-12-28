# Azimut API

## Iniciar la API con Tomcat local

El proyecto genera un WAR y utiliza Codehaus Cargo para desplegarlo y arrancar una instalación existente de Tomcat 8.5. Se requiere Java 11, Maven y acceso a los repositorios de dependencias configurados en el `pom.xml`.

### Configuración inicial

Desde el directorio que contiene el `pom.xml`, copiá el archivo de ejemplo.

```powershell
Copy-Item tomcat-local.properties.example tomcat-local.properties
```

Editá `tomcat-local.properties` para indicar la carpeta de tu instalación de Tomcat.

```properties
tomcat.home=C:/software/apache-tomcat-8.5.32
```

En Windows usá `/` como separador de rutas. El archivo local está excluido de Git, por lo que cada desarrollador puede configurar su propia ruta sin modificar el `pom.xml`.

La API lee `conf/connection-azimut.properties` desde esa instalación mediante `catalina.home`. Verificá que el archivo exista y apunte a la base de datos del entorno que querés usar. El puerto HTTP se define en `conf/server.xml` de Tomcat y debe estar disponible. Para acceder por el puerto 8080, verificá que el conector HTTP esté configurado con ese puerto.

### Arranque

```powershell
mvn -Ptomcat-local package cargo:run
```

Maven compila el WAR y Cargo lo despliega en el `webapps` de la instalación configurada. Si ya existe un despliegue llamado `azimut-api`, Cargo puede reemplazarlo. Usá una instalación local destinada a desarrollo y evitá arrancar otra instancia de Tomcat en los mismos puertos.

Con el conector HTTP en 8080, la API queda bajo [http://localhost:8080/azimut-api/](http://localhost:8080/azimut-api/). La raíz puede devolver 404 si no hay un endpoint definido para `/`.

Para detener el proceso, presioná `Ctrl+C` en la terminal donde se ejecuta Maven.

El perfil `tomcat-local` lee el archivo de propiedades durante la fase `initialize`. Por eso el comando incluye `package` antes de `cargo:run`.
