## Solucion EF

## Cómo ejecutar cada pregunta en GitHub Codespaces

1. Sube este contenido a un repositorio de GitHub y ábrelo en **GitHub Codespaces**.
2. En la terminal de Codespaces, entra a la carpeta de la pregunta que deseas ejecutar y corre `mvn spring-boot:run`:

### Pregunta 1: Módulo MVC de Gestión de Cursos (`Pregunta_1_MVC_Cursos`)
```bash
cd Pregunta_1_MVC_Cursos
mvn spring-boot:run
```
- **Ruta web:** `http://localhost:8080/cursos`

### Pregunta 2: Spring Security + Login Personalizado (`Pregunta_2_Spring_Security`)
```bash
cd Pregunta_2_Spring_Security
mvn spring-boot:run
```
- **Ruta web:** `http://localhost:8080/login` (redirige a `/citas`)
- **Credenciales:** `admin` / `admin123` o `coordinador` / `edutec2026`

### Pregunta 3: Persistencia con Spring Data JPA (`Pregunta_3_Spring_Data_JPA`)
```bash
cd Pregunta_3_Spring_Data_JPA
mvn spring-boot:run
```
- **Ruta web:** `http://localhost:8080/jpa/cursos`

### Pregunta 4: Reporte de Cursos por Estado (`Pregunta_4_Reporte_Cursos`)
```bash
cd Pregunta_4_Reporte_Cursos
mvn spring-boot:run
```
- **Ruta web:** `http://localhost:8080/reportes/cursos`
