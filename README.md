
# Portafolio de Evidencias - Programación Orientada a Objetos

## Sistema de Gestión de Pedidos - Sabores de Heredia

Proyecto académico de Universidad CENFOTEC desarrollado en Java.

## Objetivo

Aplicar los principios fundamentales de Programación Orientada
a Objetos mediante un sistema de gestión de pedidos para restaurante.

## Funcionalidades

- Registrar productos.
- Registrar mesas.
- Crear pedidos.
- Agregar productos y cantidades.
- Calcular subtotales y totales.
- Mostrar recibos.
- Liberar mesas.

## Clases Java


- Main
- modelo.Restaurante
- modelo.Producto
- modelo.Mesa
- modelo.Pedido
- modelo.DetallePedido
- vista.ImpresoraRecibos
- vista.VistaRestaurante
- controlador.ControladorRestaurante
- excepciones.PedidoInvalidoException
- excepciones.PersistenciaException


## Conceptos aplicados

- Abstracción: modelado de entidades del restaurante.
- Encapsulamiento: atributos privados y métodos públicos.
- Modularidad: responsabilidades separadas por clases.
- Agregación: modelo.Restaurante con modelo.Producto, modelo.Mesa y modelo.Pedido.
- Composición: modelo.Pedido con modelo.DetallePedido.
- Asociación: modelo.Pedido con modelo.Mesa y modelo.DetallePedido con modelo.Producto.
- Dependencia: modelo.Restaurante utiliza vista.ImpresoraRecibos.

## Ejecución

1. Abrir el proyecto en IntelliJ IDEA.
2. Verificar la configuración del JDK.
3. Abrir src/Main.java.
4. Ejecutar el método main.

## Resultados esperados

- Pedido 101: CRC 8200.
- Pedido 102: CRC 4000.
- Mesa 1 liberada al finalizar.

## Documentación

La carpeta docs contiene el complemento visual y el diagrama UML.

## Herramientas

Java, IntelliJ IDEA, Draw.io, HTML, CSS, Git y GitHub.

## Repositorio

https://github.com/Gabriel96-G/Portafolio_POO_Restaurante

## Complemento visual

https://gabriel96-g.github.io/Portafolio_POO_Restaurante/