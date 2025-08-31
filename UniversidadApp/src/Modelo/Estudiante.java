package modelo;


import java.sql.*;
import javax.swing.table.DefaultTableModel;


public class Estudiante extends Persona {
private int id; // PK
private String carnet; // string


private Conexion cn;


public Estudiante(){}


public Estudiante(String nit, String nombres, String apellidos, String direccion, String telefono,
String fecha_nacimiento, boolean genero, String carnet) {
super(nit, nombres, apellidos, direccion, telefono, fecha_nacimiento, genero);
this.carnet = carnet;
}


public int getId() { return id; }
public void setId(int id) { this.id = id; }


public String getCarnet() { return carnet; }
public void setCarnet(String carnet) { this.carnet = carnet; }

@Override
public DefaultTableModel leer(){
DefaultTableModel m = new DefaultTableModel(
new Object[]{"ID","NIT","Nombres","Apellidos","Dirección","Teléfono","Fecha Nac.","Género","Carnet"}, 0
);
String sql = "SELECT id, nit, nombres, apellidos, direccion, telefono, fecha_nacimiento, genero, carnet FROM estudiante ORDER BY id";
cn = new Conexion(); cn.abrir_conexion();
try(PreparedStatement ps = cn.conexionBD.prepareStatement(sql); ResultSet rs = ps.executeQuery()){
while(rs.next()){
m.addRow(new Object[]{
rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
rs.getString(6), rs.getString(7), rs.getBoolean(8), rs.getString(9)
});
}
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
return m;
}

@Override
public void crear(){
String sql = "INSERT INTO estudiante (nit,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero,carnet) VALUES (?,?,?,?,?,?,?,?)";
cn = new Conexion(); cn.abrir_conexion();
try(PreparedStatement ps = cn.conexionBD.prepareStatement(sql)){
ps.setString(1, getNit());
ps.setString(2, getNombres());
ps.setString(3, getApellidos());
ps.setString(4, getDireccion());
ps.setString(5, getTelefono());
ps.setString(6, getFecha_nacimiento());
ps.setBoolean(7, isGenero());
ps.setString(8, getCarnet());
ps.executeUpdate();
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
}


@Override
public void actualizar(){
String sql = "UPDATE estudiante SET nit=?,nombres=?,apellidos=?,direccion=?,telefono=?,fecha_nacimiento=?,genero=?,carnet=? WHERE id=?";
cn = new Conexion(); cn.abrir_conexion();
try(PreparedStatement ps = cn.conexionBD.prepareStatement(sql)){
ps.setString(1, getNit());
ps.setString(2, getNombres());
ps.setString(3, getApellidos());
ps.setString(4, getDireccion());
ps.setString(5, getTelefono());
ps.setString(6, getFecha_nacimiento());
ps.setBoolean(7, isGenero());
ps.setString(8, getCarnet());
ps.setInt(9, getId());
ps.executeUpdate();
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
}


@Override
public void borrar(){
String sql = "DELETE FROM estudiante WHERE id=?";
cn = new Conexion(); cn.abrir_conexion();
try(PreparedStatement ps = cn.conexionBD.prepareStatement(sql)){
ps.setInt(1, getId());
ps.executeUpdate();
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
}
}