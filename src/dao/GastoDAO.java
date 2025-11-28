package dao;

import java.math.BigDecimal;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import modelo.Gasto;
import util.ConexionBD;

public class GastoDAO {

    public boolean registrarGasto(Gasto gasto) {
        String sql = "INSERT INTO gastos (usuario_id, motivo_gasto_id, monto, descripcion, fecha) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, gasto.getUsuarioId());
            pstmt.setInt(2, gasto.getMotivoGastoId());
            pstmt.setBigDecimal(3, gasto.getMonto());
            pstmt.setString(4, gasto.getDescripcion());
            pstmt.setDate(5, gasto.getFecha());

            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al registrar gasto: " + e.getMessage());
            return false;
        }
    }

    public List<Gasto> obtenerGastosPorUsuario(int usuarioId) {
        List<Gasto> gastos = new ArrayList<>();
        String sql = "SELECT g.id, g.usuario_id, g.motivo_gasto_id, mg.nombre as motivo_nombre, " +
                "g.monto, g.descripcion, g.fecha " +
                "FROM gastos g " +
                "INNER JOIN motivos_gasto mg ON g.motivo_gasto_id = mg.id " +
                "WHERE g.usuario_id = ? ORDER BY g.fecha DESC";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, usuarioId);
            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                Gasto gasto = new Gasto();
                gasto.setId(rs.getInt("id"));
                gasto.setUsuarioId(rs.getInt("usuario_id"));
                gasto.setMotivoGastoId(rs.getInt("motivo_gasto_id"));
                gasto.setMotivoGastoNombre(rs.getString("motivo_nombre"));
                gasto.setMonto(rs.getBigDecimal("monto"));
                gasto.setDescripcion(rs.getString("descripcion"));
                gasto.setFecha(rs.getDate("fecha"));
                gastos.add(gasto);
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener gastos: " + e.getMessage());
        }

        return gastos;
    }

    public boolean eliminarGasto(int gastoId) {
        String sql = "DELETE FROM gastos WHERE id = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, gastoId);
            int filasAfectadas = pstmt.executeUpdate();
            return filasAfectadas > 0;

        } catch (SQLException e) {
            System.err.println("Error al eliminar gasto: " + e.getMessage());
            return false;
        }
    }

    public BigDecimal obtenerTotalGastos(int usuarioId) {
        String sql = "SELECT SUM(monto) as total FROM gastos WHERE usuario_id = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, usuarioId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                BigDecimal total = rs.getBigDecimal("total");
                return total != null ? total : BigDecimal.ZERO;
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener total de gastos: " + e.getMessage());
        }

        return BigDecimal.ZERO;
    }

    public BigDecimal obtenerGastosUltimoMes(int usuarioId) {
        String sql = "SELECT SUM(monto) as total FROM gastos " +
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
            System.err.println("Error al obtener gastos del último mes: " + e.getMessage());
        }

        return BigDecimal.ZERO;
    }
    
    public BigDecimal obtenerGastosNecesidadesUltimoMes(int usuarioId) {
        String sql = "SELECT SUM(g.monto) as total FROM gastos g " +
                "INNER JOIN motivos_gasto mg ON g.motivo_gasto_id = mg.id " +
                "WHERE g.usuario_id = ? AND g.fecha >= DATE_SUB(CURDATE(), INTERVAL 1 MONTH) " +
                "AND g.fecha <= CURDATE() " +
                "AND mg.nombre NOT IN ('Entretenimiento', 'Ropa', 'Otros')";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, usuarioId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                BigDecimal total = rs.getBigDecimal("total");
                return total != null ? total : BigDecimal.ZERO;
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener gastos de necesidades del último mes: " + e.getMessage());
        }

        return BigDecimal.ZERO;
    }
    
    public BigDecimal obtenerGastosDeseosUltimoMes(int usuarioId) {
        String sql = "SELECT SUM(g.monto) as total FROM gastos g " +
                "INNER JOIN motivos_gasto mg ON g.motivo_gasto_id = mg.id " +
                "WHERE g.usuario_id = ? AND g.fecha >= DATE_SUB(CURDATE(), INTERVAL 1 MONTH) " +
                "AND g.fecha <= CURDATE() " +
                "AND mg.nombre IN ('Entretenimiento', 'Ropa', 'Otros')";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setInt(1, usuarioId);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                BigDecimal total = rs.getBigDecimal("total");
                return total != null ? total : BigDecimal.ZERO;
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener gastos de deseos del último mes: " + e.getMessage());
        }

        return BigDecimal.ZERO;
    }

    public List<String> obtenerMotivosGasto() {
        List<String> motivos = new ArrayList<>();
        String sql = "SELECT nombre FROM motivos_gasto ORDER BY nombre";

        try (Connection conn = ConexionBD.obtenerConexion();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                motivos.add(rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener motivos de gasto: " + e.getMessage());
        }

        return motivos;
    }

    public int obtenerIdMotivoGasto(String nombre) {
        String sql = "SELECT id FROM motivos_gasto WHERE nombre = ?";

        try (Connection conn = ConexionBD.obtenerConexion();
                PreparedStatement pstmt = conn.prepareStatement(sql)) {

            pstmt.setString(1, nombre);
            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return rs.getInt("id");
            }

        } catch (SQLException e) {
            System.err.println("Error al obtener ID de motivo de gasto: " + e.getMessage());
        }

        return -1;
    }
}
