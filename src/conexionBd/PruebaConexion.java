package conexionBd;

public class PruebaConexion {

    public static void main(String[] args) {
        // Instanciamos el objeto DAO que maneja las operaciones de la base de datos
        ProductoDAO dao = new ProductoDAO();
        
        System.out.println("SISTEMA: --- INICIANDO EVALUACIÓN DEL CRUD ---");
        
        // ---------------------------------------------------------------------
        // PASO A: Ejecución del CREATE (Ahora con 4 datos: Nombre, Descripción, Precio, Stock)
        // ---------------------------------------------------------------------
        System.out.println("\nEjecutando Paso 1: [CREATE]...");
        dao.crearProducto("Hamburguesa con Queso", "Con doble carne, queso cheddar y salsas", 14500.0, 30);
        dao.crearProducto("Perro Caliente Salvaje", "Salchicha americana, ripio de papa y tocino", 11000.0, 25);
        dao.crearProducto("Porción de Papas Grandes", "Papas a la francesa crocantes con sal", 6500.0, 40);
        
        // ---------------------------------------------------------------------
        // PASO B: Ejecución del READ (Ver los productos que acabamos de meter)
        // ---------------------------------------------------------------------
        System.out.println("\nEjecutando Paso 2: [READ]...");
        dao.leerProductos();
        
        // ---------------------------------------------------------------------
        // PASO C: Ejecución del UPDATE (Modificar precio y stock de un producto creado)
        // ---------------------------------------------------------------------
        System.out.println("Ejecutando Paso 3: [UPDATE]...");
        // OJO: En MySQL los ID se autoincrementan. Si es la primera vez que insertas con éxito, 
        // probablemente tus productos tomen los IDs 1, 2 y 3. Vamos a intentar actualizar el ID 1.
        dao.actualizarProducto(2, 16000.0, 15);
        
        // ---------------------------------------------------------------------
        // PASO D: Ejecución del DELETE (Eliminar el producto ID 3)
        // ---------------------------------------------------------------------
        System.out.println("\nEjecutando Paso 4: [DELETE]...");
        // Intentamos eliminar el producto con ID 3
        dao.eliminarProducto(3);
        
        // ---------------------------------------------------------------------
        // PASO E: READ Final (Comprobar el estado definitivo de la tabla)
        // ---------------------------------------------------------------------
        System.out.println("\nComprobando estado final de los datos en phpMyAdmin:");
        dao.leerProductos();
        
        System.out.println("SISTEMA: --- PRUEBA COMPLETA DEL CRUD FINALIZADA ---");
    }
}