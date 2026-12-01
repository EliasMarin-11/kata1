# Kata 1 — Familiarización con IntelliJ IDEA y flujo básico de trabajo

## Objetivo de la entrega

Automatizar el uso cotidiano de **IntelliJ IDEA**, la compilación con **Maven**, la depuración mediante *breakpoints*, la refactorización segura y el flujo de control de versiones con **Git y GitHub** mediante repetición deliberada de alcance equivalente. A nivel de diseño, el microproyecto busca separar responsabilidades entre clases de dominio (con estado encapsulado, validación de datos de entrada y métodos de cálculo derivado) y una clase `Main` limitada a orquestar y mostrar la salida por consola..

## Requisitos, JDK y dependencias

* **JDK:** Java 21 configurado en el proyecto y en Maven (`pom.xml`).
* **Herramienta de construcción:** Apache Maven (`pom.xml`).
* **Dependencias externas:** Ninguna; el microproyecto utiliza únicamente la librería estándar de Java.
* **Nota de entorno:** Si al abrir el proyecto en el IDE no hay un SDK seleccionado o se produce un desajuste entre la versión del IDE y Maven, asigna el JDK 21 en la configuración del proyecto y recarga Maven. Asimismo, si al ejecutar `mvn...` desde una terminal del sistema no se reconoce el comando o falla `JAVA_HOME`, comprueba que la carpeta `bin` de Maven esté incluida en `PATH`, que `JAVA_HOME` apunte a un runtime/JDK válido (sin incluir `bin`) y abre una nueva ventana de terminal para que se apliquen los cambios.

## Cómo compilar y ejecutar

### Desde terminal con Maven

```bash
mvn clean compile
java -cp target/classes software.ulpgc.kata1.Main
```

### Desde IntelliJ IDEA
    1. Abre el proyecto desde su carpeta raíz reconociendo el pom.xml.

    2. Abre src/main/java/software/ulpgc/kata1/Main.java.

    3. Ejecuta el método main desde la configuración de ejecución o con el atajo de ejecución del IDE.

## Estructura del proyecto y clases principales

## Estructura del proyecto y clases principales

```text
kata1/
├── .gitignore
├── pom.xml
├── README.md
└── src/
    └── main/
        └── java/
            └── software/
                └── ulpgc/
                    └── kata1/
                        ├── Main.java
                        ├── Person.java
                        ├── Task.java
                        └── Student.java
```
* **software.ulpgc.kata1.Main**: punto de entrada que instancia las clases de dominio, invoca sus operaciones y muestra los resultados por consola sin concentrar reglas de negocio.

* **software.ulpgc.kata1.Person**: entidad de dominio con estado privado, validación en la construcción y cálculo derivado asociado a la persona.

* **software.ulpgc.kata1.Task**: entidad de dominio orientada a tareas con validación de datos y cálculo derivado sobre su estado o vencimiento.

* **software.ulpgc.kata1.Student**: entidad de dominio con validación de campos y cálculo derivado sobre el resultado académico.

## Repeticiones y variaciones realizadas

La kata se ha repetido **tres veces** manteniendo un alcance equivalente (clase de dominio con estado encapsulado y validación, cálculo derivado, clase `Main` limitada a orquestar y mostrar salida por consola, uso de *breakpoints* y refactorización desde el IDE), trabajando en `develop`, integrando en `master` y haciendo *push* a GitHub en cada ciclo:

* **Repetición 1 (`Person`):** construcción inicial del microproyecto con validación de datos personales y cálculo derivado asociado a la persona, practicando atajos básicos de navegación, ejecución y depuración.
* **Repetición 2 (`Task`):** variación de entidad y cálculo derivado orientado al estado o vencimiento de una tarea, reforzando la agilidad con atajos del IDE, la inspección de variables en el depurador y la refactorización con *Rename*.
* **Repetición 3 (`Student`):** variación de entidad y cálculo derivado sobre el resultado académico, consolidando el ritmo de trabajo, la limpieza del código y la sincronización ordenada del repositorio.

## Flujo Git y GitHub utilizado

* **Ramas principales:** `develop` como rama de trabajo iterativo para las repeticiones y `master` como rama principal con la versión final estable y evaluable.
* **Commits e integración:** cada repetición se desarrolla mediante commits descriptivos en `develop`, se integra en `master` mediante *merge* (`git merge develop`) y se publica en el repositorio remoto con `git push origin master develop`.
* **Higiene del repositorio:** el archivo `.gitignore` excluye directorios y artefactos generados (`target/`, `out/`, `build/`, `bin/`, `*.class`, `*.jar`, `*.war`, `*.zip`, `*.exe`, `*.log`) así como archivos temporales o locales del entorno, manteniendo el repositorio libre de rutas absolutas personales y credenciales.

## Verificación en clonado limpio

Para comprobar que el proyecto compila y se ejecuta desde cero fuera del directorio de trabajo habitual:

1. Clona el repositorio en un directorio independiente (por ejemplo, en una carpeta temporal o en el escritorio) y entra en él:

```bash
git clone https://github.com/EliasMarin-11/kata1.git kata1-check
cd kata1-check
```

2.  Compila con Maven y ejecuta la clase principal:

```bash
mvn clean compile
java -cp target/classes software.ulpgc.kata1.Main
```
(Nota: requiere tener java (JDK 21) y mvn en el PATH del sistema; alternativamente, puede ejecutarse Main directamente desde IntelliJ IDEA)

Revisa que la compilación finalice sin errores, que la salida por consola sea la esperada y que el repositorio no incluya carpetas ni artefactos de compilación (``target/, out/, build/, bin/, *.class, *.jar, *.war, *.zip, *.exe, *.log``), rutas absolutas locales ni credenciales.

## Evidencias de verificación y vídeo explicativo

* **Verificación técnica y de clonado limpio:** se comprobó la compilación con Maven (`mvn clean compile`), la ejecución desde consola (`java -cp target/classes software.ulpgc.kata1.Main`) y desde IntelliJ IDEA, así como el clonado y compilación en un directorio externo verificando la ausencia de artefactos (`target/`, `out/`, `build/`, `bin/`, `*.class`, `*.jar`, `*.war`, `*.zip`, `*.exe`, `*.log`), rutas absolutas personales y credenciales.
* **Práctica en el IDE, depuración y refactorización:** se utilizaron atajos de teclado habituales del IDE para navegar y ejecutar con agilidad, *breakpoints* para inspeccionar variables durante la construcción/validación y el cálculo derivado, y refactorizaciones asistidas como el renombrado seguro de símbolos.
* **Vídeo explicativo:** https://drive.google.com/file/d/1gM2zmCfHbBzvpE7YktOj9pSanHjhzxHC/view?usp=drive_link.
