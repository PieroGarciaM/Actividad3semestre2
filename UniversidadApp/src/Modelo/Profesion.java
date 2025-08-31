package modelo;


import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import javax.swing.table.DefaultTableModel;


public class Profesion {
private int id_profesion;
private String profesion;


private Conexion cn;


public Profesion(){}
public Profesion(String profesion){ this.profesion = profesion; }
public Profesion(int id_profesion, String profesion){
this.id_profesion = id_profesion; this.profesion = profesion;
}


public int getId_profesion() { return id_profesion; }
public void setId_profesion(int id_profesion) { this.id_profesion = id_profesion; }
public String getProfesion() { return profesion; }
public void setProfesion(String profesion) { this.profesion = profesion; }


public int insertar() throws SQLException {
String sql = "INSERT INTO profesion (profesion) VALUES (?)";
cn = new Conexion(); cn.abrir_conexion();
try (PreparedStatement ps = cn.conexionBD.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)){
ps.setString(1, profesion);
ps.executeUpdate();
try(ResultSet rs = ps.getGeneratedKeys()){
if(rs.next()) return rs.getInt(1);
}
} finally { cn.cerrar_conexion(); }
return -1;
}


public void actualizar() throws SQLException {
String sql = "UPDATE profesion SET profesion=? WHERE id_profesion=?";
cn = new Conexion(); cn.abrir_conexion();
try (PreparedStatement ps = cn.conexionBD.prepareStatement(sql)){
ps.setString(1, profesion);
ps.setInt(2, id_profesion);
ps.executeUpdate();
} finally { cn.cerrar_conexion(); }
}


public void eliminar() throws SQLException {
String sql = "DELETE FROM profesion WHERE id_profesion=?";
cn = new Conexion(); cn.abrir_conexion();
try (PreparedStatement ps = cn.conexionBD.prepareStatement(sql)){
ps.setInt(1, id_profesion);
ps.executeUpdate();
} finally { cn.cerrar_conexion(); }
}
public DefaultTableModel listar(){
DefaultTableModel m = new DefaultTableModel(new Object[]{"ID","Profesión"}, 0);
String sql = "SELECT id_profesion, profesion FROM profesion ORDER BY id_profesion";
cn = new Conexion(); cn.abrir_conexion();
try (PreparedStatement ps = cn.conexionBD.prepareStatement(sql); ResultSet rs = ps.executeQuery()){
while(rs.next()) m.addRow(new Object[]{ rs.getInt(1), rs.getString(2) });
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
return m;
}
}