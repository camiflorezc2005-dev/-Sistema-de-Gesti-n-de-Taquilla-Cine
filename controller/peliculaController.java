package controller;

import java.sql.*;

import model.peliculaModel;
import javax.swing.JOptionPane;
import java.util.*;
import model.conexion;


public class peliculaController {
    
    public boolean agregarPelicula(peliculaModel p){
         String sql = "INSERT INTO tblMovie (movieTitle, movieGenre, movieStatus) VALUES (?, ?, ?)";
        try (Connection conn = conexion.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, p.getMovieTitle());
            stmt.setString(2, p.getMovieGenre());
            stmt.setString(3, p.getMovieStatus());
            stmt.executeUpdate();
            return true;
    } catch (SQLException e) {
           JOptionPane.showMessageDialog(null, "Error al registrar pelicula: " + e.getMessage());
            return false;
    }
}

 public ArrayList<peliculaModel> listarPeliculas() {
        ArrayList<peliculaModel> lista = new ArrayList<>();
        String sql = "SELECT * FROM tblMovie";
        try (Connection conn = conexion.conectar();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
        while (rs.next()) {
            peliculaModel p = new peliculaModel();
            p.setMovieId(rs.getInt("movieId"));
            p.setMovieTitle(rs.getString("movieTitle"));
            p.setMovieGenre(rs.getString("movieGenre"));
            p.setMovieStatus(rs.getString("movieStatus"));
            lista.add(p);
        }
    } catch (SQLException e) {
        System.out.println( "Error al listar peliculas: " + e.getMessage());
    }

    return lista;
    }
}
 

