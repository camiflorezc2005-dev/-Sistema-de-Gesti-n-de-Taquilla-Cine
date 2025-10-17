package controller;


import java.sql.*;
import model.conexion;
import model.usuarioModel;

public class usuarioController {

     public boolean validarLogin(usuarioModel user) {
      String sql = "SELECT * FROM tblUsers WHERE userLogin=? AND userPassword=?";
        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getUserLogin());
            stmt.setString(2, user.getUserPassword());
            ResultSet rs = stmt.executeQuery();

            return rs.next(); // verdadero si hay coincidencia
        } catch (SQLException e) {
            System.out.println("❌ Error al validar usuario: " + e.getMessage());
            return false;
        }
    }
}
