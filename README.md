# TechStore360 v2
Java 21, Maven, JavaFX, MySQL (XAMPP, puerto 3307).

1. Respaldar la base existente en phpMyAdmin.
2. Importar actualizar.sql seleccionando techstore360. No elimina productos. Para una instalación nueva usar database.sql.
3. Abrir la carpeta con pom.xml en NetBeans y ejecutar Run (javafx:run).
4. Seleccionar un producto y pulsar Vender, ingresar cantidad. Ventas muestra registros; Historial muestra cambios de inventario desde la instalación de los triggers. Los movimientos anteriores no se reconstruyen.
5. Reportes muestra cantidad de productos, unidades y valor del inventario.

## Pruebas manuales
Registrar, buscar, actualizar y eliminar un producto de prueba; vender una unidad, comprobar stock y venta; intentar vender más que el stock; reiniciar y comprobar persistencia. Revisar historial. No se han ejecutado estas pruebas en XAMPP.

## MER lógico
categoria 1:N producto; producto 1:N venta (referencia opcional al eliminar producto); movimiento conserva una copia del nombre y los stocks para auditoría. Venta conserva nombre y precio al momento de la operación.

No incluye historial Git previo: el ZIP recibido no contenía .git. Crear repositorio o incorporar los cambios al repositorio existente sin borrar su historial. Confirmar requisitos adicionales con docente.
