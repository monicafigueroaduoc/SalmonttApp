## Autor del proyecto
_**Nombre completo:** Mónica Figueroa
_**Sección:** 2
_**Analista Programador Computacional**

---
## Descripción general del sistema
Este proyecto Java(desarrollado en **Intellij IDEA**)
corresponde a la evaluación formativa de la semana 4 de la asignatura **Desarrollo Orientado a objetos I**.

Salmontt es una empresa ficticia perteneciente a la industria salmonera del sur de Chile.

El sistema carga información de **centros de cultivo** como:
- Nombre
- Comuna
- Toneladas producidas

Los datos se almacenan en un  archivo `centros.txt` dentro de `resources/`.
Luego, son leídos por la clase `GestorDatos`, convertidos en objetos `CentroCultivo, almacenados en un `ArrayList` y procesados desde la clase `Main`, aplicando recorrido y luego filtrado. 

## Estructura del proyecto

```SalmonttApp
├ .idea/
├ .mvn/
├ docs/
├ src/
|  └ main/
|     ├ java/
|     |  └ org.example/
|     |     ├ data/
|     |     |  └ GestorDatos.java
|     |     ├ model/
|     |     |  └ CentroCultivo.java
|     |     └ ui/
|     |        └ Main.java
|     └ resources/
|         └ centros.txt
├ test/
├ target/
├ .gitignore
├ pom.xml
└ README.md
```

## Instrucciones para clonar y ejecutar el proyecto
1. Clonar el repositorio desde GitHub.
```bash
Git clone [https://github.com/monicafigueroaduoc/SalmonttApp.git]
```
2. Habre el proyecto en IntelliJ IDEA.
3. Ejecutar la clase org.example.ui.Main.

## Conceptos aplicados
- Encapsulamiento:
Todos los atributos son privados y se accede a través de setters y getters.
- Documentación Javadoc:
Todas las clases y métodos incluyen comentarios Javadoc con @param, @return, @link y @code.
- Organización modular:
El proyecto está estructurado en paquetes (data, model y ui) para mantener una arquitectura limpia.
- Colecciones (ArrayList):
Se usa ArrrayList<CentroCultivo> para almacenar y gestionar múltiples centros de cultivo, permite recorrerlos, filtrarlos y aplicar operaciones sobre la colección.
- Lectura de archivos:
El método cargarCentros() demuestra como leer datos externos desde un archivo y convertirlos en objetos.

   
