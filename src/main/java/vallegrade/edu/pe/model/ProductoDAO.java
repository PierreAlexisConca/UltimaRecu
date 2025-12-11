package vallegrade.edu.pe.model;

import vallegrade.edu.pe.database.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoDAO {

    private static final String TABLE = "productos";

    // ========================= LISTAR =========================
    public List<Producto> listar() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE;

        try (Connection con = ConexionBD.getConexion();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );
                lista.add(p);
            }
            System.out.println("✅ Se obtuvieron " + lista.size() + " productos de la BD");

        } catch (Exception e) {
            System.out.println("❌ Error en listar(): " + e.getMessage());
            e.printStackTrace();
        }

        return lista;
    }

    // ========================= AGREGAR =========================
    public boolean agregar(Producto p) {
        String sql = "INSERT INTO " + TABLE + " (nombre, precio, stock) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());

            int resultado = ps.executeUpdate();
            if (resultado > 0) {
                System.out.println("✅ Producto agregado correctamente");
            }
            return resultado > 0;

        } catch (Exception e) {
            System.out.println("❌ Error en agregar(): " + e.getMessage());
            e.printStackTrace();
        }
        return false;
    }

    // ======================= BUSCAR POR ID ======================
    public Producto buscarPorId(int id) {
        String sql = "SELECT * FROM " + TABLE + " WHERE id = ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );
            }

        } catch (Exception e) {
            System.out.println("❌ Error en buscarPorId(): " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }

    // ========================= ACTUALIZAR =========================
    public boolean actualizar(Producto p) {
        String sql = "UPDATE " + TABLE + " SET nombre=?, precio=?, stock=? WHERE id=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getNombre());
            ps.setDouble(2, p.getPrecio());
            ps.setInt(3, p.getStock());
            ps.setInt(4, p.getId());

            int resultado = ps.executeUpdate();
            if (resultado > 0) {
                System.out.println("✅ Producto actualizado correctamente");
            }
            return resultado > 0;

        } catch (Exception e) {
            System.out.println("❌ Error en actualizar(): " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // ========================= ELIMINAR =========================
    public boolean eliminar(int id) {
        String sql = "DELETE FROM " + TABLE + " WHERE id=?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            int resultado = ps.executeUpdate();

            if (resultado > 0) {
                System.out.println("✅ Producto eliminado correctamente");
            }
            return resultado > 0;

        } catch (Exception e) {
            System.out.println("❌ Error en eliminar(): " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }

    // ========================= BUSCAR TEXTO =========================
    public List<Producto> buscar(String texto) {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM " + TABLE +
                " WHERE nombre LIKE ?";

        try (Connection con = ConexionBD.getConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {

            String filtro = "%" + texto + "%";
            ps.setString(1, filtro);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Producto p = new Producto(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getDouble("precio"),
                        rs.getInt("stock")
                );
                lista.add(p);
            }

        } catch (Exception e) {
            System.out.println("❌ Error en buscar(): " + e.getMessage());
            e.printStackTrace();
        }

        return lista;
    }
}