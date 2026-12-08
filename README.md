# Portafolio de Evidencias — Programación Orientada a Objetos

## Sistema de Gestión de Pedidos — Sabores de Heredia

**Universidad:** Universidad CENFOTEC  
**Curso:** SOFT-04/BISOFT-07 — Programación Orientada a Objetos  
**Período:** C3-2026  
**Docente:** Romario Salas Cerdas  
**Proyecto:** Avance final del portafolio de evidencias  
**Modalidad:** Individual

---

## 1. Descripción del proyecto

Sabores de Heredia es un sistema académico desarrollado en Java para gestionar productos, mesas y pedidos de un restaurante.

El proyecto permite demostrar los principios y las relaciones fundamentales de la Programación Orientada a Objetos, así como la organización del software mediante una arquitectura por capas, el patrón MVC, el patrón DAO, el manejo de excepciones y la persistencia de datos con MySQL.

El sistema funciona mediante la consola de Java y contiene pruebas de ejecución en su clase principal.

## 2. Objetivo general

Desarrollar un sistema de gestión de pedidos para restaurante utilizando los conceptos de Programación Orientada a Objetos, implementando encapsulamiento, abstracción, herencia, polimorfismo, interfaces, relaciones entre clases, manejo de excepciones, MVC, DAO y persistencia mediante JDBC y MySQL.

## 3. Funcionalidades

- Registrar productos en el restaurante.
- Guardar y actualizar productos en una base de datos MySQL.
- Registrar mesas y administrar su estado.
- Crear pedidos y agregar productos con cantidades.
- Validar productos y cantidades incorrectas.
- Calcular subtotales y totales de pedidos.
- Generar recibos de consumo.
- Liberar mesas.
- Calcular el total de un pedido con recargo por servicio.
- Demostrar herencia, interfaces y polimorfismo.
- Capturar excepciones personalizadas.
- Ejecutar pruebas funcionales desde `Main.java`.

## 4. Organización del código fuente

El proyecto contiene **14 clases y una interfaz Java**, organizadas de la siguiente manera:

### Clase principal

- `src/Main.java`: punto de entrada, creación de objetos y ejecución de pruebas.

### Paquete modelo

- `Restaurante.java`: administra las colecciones de productos, mesas y pedidos.
- `Producto.java`: representa un producto y su precio.
- `Mesa.java`: administra el estado de ocupación.
- `Pedido.java`: representa un pedido, administra sus detalles y calcula el total.
- `PedidoConServicio.java`: especializa un pedido y aplica un porcentaje de servicio.
- `DetallePedido.java`: representa la cantidad y el subtotal de un producto.
- `Totalizable.java`: interfaz que define el método `calcularTotal()`.

### Paquete vista

- `VistaRestaurante.java`: presenta mensajes en consola.
- `ImpresoraRecibos.java`: imprime los recibos de los pedidos.

### Paquete controlador

- `ControladorRestaurante.java`: coordina operaciones del modelo y el guardado de productos.

### Paquete dao

- `ConexionBD.java`: administra la conexión JDBC con MySQL.
- `ProductoDAO.java`: ejecuta operaciones SQL de guardado y actualización de productos.

### Paquete excepciones

- `PedidoInvalidoException.java`: representa errores de validación de productos y cantidades.
- `PersistenciaException.java`: representa errores relacionados con la conexión o persistencia de datos.

## 5. Conceptos de Programación Orientada a Objetos

### Abstracción

Las clases representan entidades y operaciones relevantes del restaurante, evitando modelar detalles innecesarios.

Por ejemplo, `Producto` representa un artículo mediante su código, nombre y precio.

### Encapsulamiento

Los atributos de las clases se declaran privados y su acceso se controla mediante constructores y métodos públicos.

Por ejemplo, `Producto` utiliza `setPrecio()` para impedir que se asigne un precio negativo.

### Herencia

La clase `PedidoConServicio` hereda de `Pedido` mediante `extends`, reutilizando los atributos y comportamientos accesibles de la clase padre.

### Polimorfismo

Un objeto `PedidoConServicio` puede utilizarse mediante una referencia de tipo `Totalizable`.

Cuando se ejecuta `calcularTotal()`, Java utiliza la implementación sobrescrita en `PedidoConServicio`.

### Interfaces

`Totalizable` define el contrato `calcularTotal()`.

La clase `Pedido` implementa esta interfaz utilizando `implements`.

### Sobrescritura de métodos

`PedidoConServicio` utiliza `@Override` para redefinir `calcularTotal()` y agregar el recargo de servicio al importe del pedido.

### Agregación

`Restaurante` registra productos, mesas y pedidos que se crean independientemente de la clase que los administra.

### Composición

`Pedido` crea y administra sus objetos `DetallePedido`.

### Asociación

`Pedido` mantiene una referencia a `Mesa`, mientras que `DetallePedido` mantiene una referencia a `Producto`.

### Dependencia

`ImpresoraRecibos` utiliza `VistaRestaurante` para mostrar la información de los pedidos. Esta dependencia permite mantener la presentación de recibos dentro de la capa Vista, sin incorporar responsabilidades de impresión en las clases del modelo.

## 6. Arquitectura MVC

El proyecto utiliza una separación básica de responsabilidades mediante MVC:

**Modelo:** clases del paquete `modelo`, encargadas de representar las entidades y la lógica principal del restaurante.

**Vista:** clases del paquete `vista`, encargadas de presentar mensajes y recibos.

**Controlador:** `ControladorRestaurante`, que coordina operaciones de registro y comunicación con la capa de persistencia.

`Main.java` crea los objetos y ejecuta las operaciones del sistema.

## 7. Patrón DAO y persistencia de datos

El sistema incorpora persistencia de productos mediante JDBC y MySQL.

### Componentes

- `ConexionBD`: obtiene una conexión con MySQL.
- `ProductoDAO`: ejecuta instrucciones SQL mediante `PreparedStatement`.
- `ControladorRestaurante`: coordina el registro de productos y su almacenamiento.

La conexión utiliza la base de datos `sabores_heredia` y la tabla `productos`.

El guardado utiliza `INSERT ... ON DUPLICATE KEY UPDATE` para insertar productos nuevos o actualizar productos existentes cuando se repite su código.

**Alcance actual:** los productos se almacenan en MySQL. Las colecciones de mesas y pedidos se mantienen en memoria durante la ejecución.

## 8. Configuración de MySQL

Para ejecutar las operaciones de persistencia se requiere:

- MySQL Server instalado y en ejecución.
- Una base de datos denominada `sabores_heredia`.
- Una tabla denominada `productos`.
- El controlador MySQL Connector/J configurado en IntelliJ IDEA.

### Script de preparación

```sql
CREATE DATABASE IF NOT EXISTS sabores_heredia;

USE sabores_heredia;

CREATE TABLE IF NOT EXISTS productos (
    codigo INT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    precio DECIMAL(10,2) NOT NULL
);
```

### Variables de entorno

La clase `ConexionBD` obtiene las credenciales mediante:

- `DB_USER`: usuario de MySQL.
- `DB_PASSWORD`: contraseña de MySQL.

Estas variables deben configurarse en **Run → Edit Configurations** de IntelliJ IDEA.

Por seguridad, las credenciales no deben escribirse directamente en el código ni publicarse en GitHub.

## 9. Manejo de excepciones

El proyecto implementa dos tipos de excepciones personalizadas:

**`PedidoInvalidoException`**

Se utiliza cuando un producto es nulo, su cantidad es inválida o se alcanza la capacidad máxima del pedido.

El método `agregarProductoValidado()` utiliza `throw` y `throws`.

La clase `Main` demuestra su captura mediante un bloque `try/catch`.

**`PersistenciaException`**

Se utiliza para representar errores de conexión o almacenamiento en MySQL.

Las operaciones de acceso a datos emplean también `try-with-resources` para cerrar los recursos JDBC.

## 10. Ejecución del proyecto

1. Abrir `Portafolio_POO_Restaurante` en IntelliJ IDEA.
2. Verificar la configuración del JDK.
3. Confirmar que MySQL Server esté en ejecución.
4. Ejecutar el script de creación de la base de datos y tabla, si todavía no existen.
5. Verificar que MySQL Connector/J esté configurado.
6. Configurar `DB_USER` y `DB_PASSWORD` en las variables de entorno.
7. Abrir `src/Main.java`.
8. Ejecutar `Main.main()`.

## 11. Pruebas funcionales

Se realizaron pruebas manuales desde la consola de IntelliJ IDEA.

| Prueba | Resultado esperado | Resultado observado |
|---|---|---|
| Conexión JDBC | Conexión exitosa | Correcto |
| Registro de productos | Guardado en MySQL | Correcto |
| Registro de mesas | Dos mesas registradas | Correcto |
| Pedido 101 | ₡8.200 | ₡8.200 |
| Pedido 102 | ₡4.000 | ₡4.000 |
| Cantidad inválida | Rechazo del producto | Correcto |
| Excepción personalizada | Captura mediante `try/catch` | Correcto |
| Pedido con servicio del 10 % | ₡1.320 | ₡1.320 |
| Liberación de mesa | Mesa 1 libre | Correcto |
| Finalización | Exit code 0 | Correcto |

Estas pruebas verifican las funcionalidades principales; no sustituyen una batería completa de pruebas automatizadas.


### Evidencias de las pruebas funcionales

- [Salida real de ejecución de Java y MySQL](evidencias/salida_terminal_verificada_2026-12-07.txt)
- [Resumen de las verificaciones funcionales](evidencias/verificaciones.txt)
- [Script SQL de la base de datos](sql_schema.sql)

Estas evidencias documentan la ejecución del programa, la conexión JDBC, el registro de productos, las validaciones, el manejo de excepciones y los resultados obtenidos.

## 12. Diagrama UML

El proyecto contiene diagramas de clases realizados con draw.io.

La versión actualizada representa:

- Las entidades del restaurante.
- Relaciones de agregación, composición, asociación y dependencia.
- La interfaz `Totalizable`.
- La herencia entre `Pedido` y `PedidoConServicio`.
- Los componentes MVC.
- Los componentes DAO y MySQL.
- Las excepciones personalizadas.

**[Abrir diagrama UML actualizado](docs/uml/Diagrama_UML_Restaurante_ACTUALIZADO.drawio)**

El diagrama original del primer avance se conserva como referencia de la evolución del proyecto.

## 13. Complemento digital

El portafolio cuenta con un complemento visual desarrollado con HTML y CSS.

**[Visitar complemento digital](https://gabriel96-g.github.io/Portafolio_POO_Restaurante/)**

Su propósito es presentar los objetivos del proyecto, los conceptos de POO, las relaciones entre clases, el UML, las funcionalidades y las evidencias del proceso de aprendizaje.

## 14. Tecnologías y herramientas

- Java.
- IntelliJ IDEA.
- MySQL Server.
- MySQL Connector/J.
- JDBC.
- Git y GitHub.
- draw.io / diagrams.net.
- Mermaid.
- HTML y CSS.

## 15. Reflexión y aprendizaje

El desarrollo de Sabores de Heredia permitió evolucionar desde un sistema básico de clases y objetos hasta una solución con mayores responsabilidades y componentes diferenciados.

Durante el proceso se aplicaron conceptos de encapsulamiento, abstracción, relaciones entre objetos, herencia, interfaces y polimorfismo.

También se incorporó el manejo de errores mediante excepciones personalizadas, el uso de MVC para organizar responsabilidades y DAO para establecer una separación entre operaciones del sistema y almacenamiento de datos.

La integración con MySQL permitió comprender cómo una aplicación Java puede comunicarse con una base de datos mediante JDBC.

Como oportunidades de mejora, se identifican una mayor separación entre la presentación y el modelo, así como la ampliación de la persistencia hacia pedidos y mesas.

## 16. Repositorio GitHub

**[Portafolio POO — Sabores de Heredia](https://github.com/Gabriel96-G/Portafolio_POO_Restaurante)**

El repositorio conserva el historial de cambios realizados durante el desarrollo, incluyendo la reorganización por paquetes, la integración MVC/DAO/MySQL, la implementación de herencia e interfaces y la actualización de los diagramas UML.




### Documento final del portafolio

**[Consultar el portafolio final en PDF](docs/Portafolio_POO_Final_OFICIAL.pdf)**

El documento contiene las evidencias del proyecto, los conceptos de programación orientada a objetos, la arquitectura MVC, el patrón DAO, la persistencia MySQL, los diagramas UML, las pruebas funcionales y la reflexión sobre el aprendizaje.

---

**Universidad CENFOTEC — Programación Orientada a Objetos — C3-2026**