package conexionBd;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class ProductoDAO {

	// =========================================================================
    // 1. CREATE: Método para registrar un producto nuevo (Corregido con Descripción)
    // =========================================================================
    public void crearProducto(String nombre, String descripcion, double precio, int stock) {
        ConexionBD con = new ConexionBD();
        Connection cn = con.obtenerConexion();
        
        // Agregamos 'descripcion' a la sentencia SQL y un cuarto signo de interrogación (?)
        String sql = "INSERT INTO producto (nombre_producto, descripcion, precio_unitario, stock) VALUES (?, ?, ?, ?);";
        
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, descripcion); // <-- Nueva línea para la descripción
            ps.setDouble(3, precio);
            ps.setInt(4, stock);
            
            ps.executeUpdate();
            System.out.println("CRUD [CREATE]: ¡Producto '" + nombre + "' registrado correctamente!");
            
            ps.close();
            cn.close();
        } catch (SQLException e) {
            System.out.println("CRUD ERROR en CREATE: " + e.getMessage());
        }
    }

    // =========================================================================
    // 2. READ: Método para consultar y listar todos los productos
    // =========================================================================
    public void leerProductos() {
        ConexionBD con = new ConexionBD();
        Connection cn = con.obtenerConexion();
        
        String sql = "SELECT * FROM producto;";
        
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            System.out.println("\n===== LISTA ACTUAL DE PRODUCTOS EN BD =====");
            while (rs.next()) {
                int id = rs.getInt("id_producto");
                String nom = rs.getString("nombre_producto");
                double pre = rs.getDouble("precio_unitario");
                int stk = rs.getInt("stock");
                
                System.out.println("ID: " + id + " | Producto: " + nom + " | Precio: $" + pre + " | Inventario: " + stk);
            }
            System.out.println("===========================================\n");
            
            rs.close();
            ps.close();
            cn.close();
        } catch (SQLException e) {
            System.out.println("CRUD ERROR en READ: " + e.getMessage());
        }
    }

    // =========================================================================
    // 3. UPDATE: Método para modificar el precio y stock de un producto por su ID
    // =========================================================================
    public void actualizarProducto(int idProducto, double nuevoPrecio, int nuevoStock) {
        ConexionBD con = new ConexionBD();
        Connection cn = con.obtenerConexion();
        
        String sql = "UPDATE producto SET precio_unitario = ?, stock = ? WHERE id_producto = ?;";
        
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setDouble(1, nuevoPrecio);
            ps.setInt(2, nuevoStock);
            ps.setInt(3, idProducto);
            
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("CRUD [UPDATE]: ¡Producto con ID " + idProducto + " actualizado con éxito!");
            } else {
                System.out.println("CRUD [UPDATE]: No se encontró ningún producto con el ID " + idProducto);
            }
            
            ps.close();
            cn.close();
        } catch (SQLException e) {
            System.out.println("CRUD ERROR en UPDATE: " + e.getMessage());
        }
    }

 // =========================================================================
    // 4. DELETE: Método para eliminar un producto del sistema por su ID
    // =========================================================================
    public void eliminarProducto(int idProducto) {
        ConexionBD con = new ConexionBD();
        Connection cn = con.obtenerConexion();
        
        String sql = "DELETE FROM producto WHERE id_producto = ?;";
        
        try {
            PreparedStatement ps = cn.prepareStatement(sql);
            ps.setInt(1, idProducto);
            
            int filasAfectadas = ps.executeUpdate();
            if (filasAfectadas > 0) {
                System.out.println("CRUD [DELETE]: ¡Producto con ID " + idProducto + " eliminado del sistema!");
            } else {
                System.out.println("CRUD [DELETE]: No se encontró ningún producto con el ID " + idProducto);
            }
            
            ps.close();
            cn.close();
        } catch (SQLException e) {
            System.out.println("CRUD ERROR en DELETE: " + e.getMessage());
        }
    }
}