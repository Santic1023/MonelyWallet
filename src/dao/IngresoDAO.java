package dao;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Ingreso;
import util.ConexionBD;

public class IngresoDAO {

    public boolean registrarIngreso(Ingreso ingreso) {
        String sql = "INSERT INTO ingresos (usuario_id, medio_ingreso_id, monto, descripcion, fecha) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, ingreso.getUsuarioId());
            pstmt.setInt(2, ingreso.getMedioIngresoId());
            pstmt.setBigDecimal(3, ingreso.getMonto());
            pstmt.setString(4, ingreso.getDescripcion());
            pstmt.setDate(5, ingreso.getFecha());

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al registrar ingreso: " + e.getMessage());
            return false;
        }
    }

    public List<Ingreso> obtenerIngresosPorUsuario(int usuarioId) {
        List<Ingreso> ingresos = new ArrayList<>();
        String sql = "SELECT i.id, i.usuario_id, i.medio_ingreso_id, mi.nombre as medio_nombre, " +
                "i.monto, i.descripcion, i.fecha " +
                "FROM ingresos i " +
                "INNER JOIN medios_ingreso mi ON i.medio_ingreso_id = mi.id " +
                "WHERE i.usuario_id = ? ORDER BY i.fecha DESC";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, usuarioId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Ingreso ingreso = new Ingreso();
                ingreso.setId(rs.getInt("id"));
                ingreso.setUsuarioId(rs.getInt("usuario_id"));
                ingreso.setMedioIngresoId(rs.getInt("medio_ingreso_id"));
                ingreso.setMedioIngresoNombre(rs.getString("medio_nombre"));
                ingreso.setMonto(rs.getBigDecimal("monto"));
                ingreso.setDescripcion(rs.getString("descripcion"));
                ingreso.setFecha(rs.getDate("fecha"));
                ingresos.add(ingreso);
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener ingresos: " + e.getMessage());
        }

        return ingresos;
    }

    public boolean eliminarIngreso(int ingresoId) {
        String sql = "DELETE FROM ingresos WHERE id = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, ingresoId);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar ingreso: " + e.getMessage());
            return false;
        }
    }

    public BigDecimal obtenerTotalIngresos(int usuarioId) {
        String sql = "SELECT SUM(monto) as total FROM ingresos WHERE usuario_id = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, usuarioId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                BigDecimal total = rs.getBigDecimal("total");
                return total != null ? total : BigDecimal.ZERO;
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener total de ingresos: " + e.getMessage());
        }

        return BigDecimal.ZERO;
    }

    public BigDecimal obtenerIngresosUltimoMes(int usuarioId) {
        String sql = "SELECT SUM(monto) as total FROM ingresos " +
                "WHERE usuario_id = ? AND fecha >= DATE_SUB(CURDATE(), INTERVAL 1 MONTH) " +
                "AND fecha <= CURDATE()";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, usuarioId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                BigDecimal total = rs.getBigDecimal("total");
                return total != null ? total : BigDecimal.ZERO;
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener ingresos del último mes: " + e.getMessage());
        }

        return BigDecimal.ZERO;
    }

    public List<String> obtenerMediosIngreso() {
        List<String> medios = new ArrayList<>();
        String sql = "SELECT nombre FROM medios_ingreso ORDER BY nombre";

        try (Connection conn = ConexionBD.obtenerConexion();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                medios.add(rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener medios de ingreso: " + e.getMessage());
        }

        return medios;
    }

    public int obtenerIdMedioIngreso(String nombre) {
        String sql = "SELECT id FROM medios_ingreso WHERE nombre = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nombre);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener ID de medio de ingreso: " + e.getMessage());
        }

        return -1;
    }
}
