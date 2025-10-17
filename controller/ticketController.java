package controller;

import model.conexion;
import model.ticketModel;
import java.sql.*;
import java.util.*;
import javax.swing.JOptionPane;


public class ticketController {

    public boolean registrarTicket(ticketModel t){
        String sql = "INSERT INTO tblTicket (ticketDate, ticketStatus, ticketMovie, ticketTotalValue) VALUES (?, ?, ?, ?)";  
        try(Connection conn = conexion.conectar();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, t.getTicketDate());
            ps.setString(2, t.getTicketStatus());
            ps.setString(3, t.getTicketMovie());
            ps.setDouble(4, t.getTicketTotalValue());
            ps.executeUpdate();

            JOptionPane.showMessageDialog(null, "Ticket registrado correctamente");
             return true;

        }catch (SQLException e){

            JOptionPane.showMessageDialog(null, "Error al registrar ticket: " + e.getMessage());
            return false;

        }
    }

    public ArrayList<ticketModel> listarTickets(){
        ArrayList<ticketModel> lista = new ArrayList<>();
        String sql = "SELECT * FROM tblTicket";

        try(Connection conn = conexion.conectar();
        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery(sql)) {

            while(rs.next()){
                lista.add(new ticketModel(
                    rs.getString("ticketDate"),
                    rs.getString("ticketStatus"),
                    rs.getString("ticketMovie"),
                    rs.getDouble("ticketTotalValue")
                ));
            }

        }catch (SQLException e){
            System.out.println("Error al listar tickets: " + e.getMessage());
        }

        return lista;
    }

}
