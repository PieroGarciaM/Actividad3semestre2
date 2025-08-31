package modelo;


import java.sql.*;
import javax.swing.DefaultComboBoxModel;
import javax.swing.table.DefaultTableModel;

public class Docente extends Persona {
private int id; // PK tabla docente
private String codigo; // string
private float salario; // float
private int id_profesion; // FK → profesion


private Conexion cn;


public Docente(){}


public Docente(String nit, String nombres, String apellidos, String direccion, String telefono,
String fecha_nacimiento, boolean genero,
String codigo, float salario, int id_profesion) {
super(nit, nombres, apellidos, direccion, telefono, fecha_nacimiento, genero);
this.codigo = codigo; this.salario = salario; this.id_profesion = id_profesion;
}
//getters and setters 
public int getId() { return id; }
public void setId(int id) { this.id = id; }


public String getCodigo() { return codigo; }
public void setCodigo(String codigo) { this.codigo = codigo; }


public float getSalario() { return salario; }
public void setSalario(float salario) { this.salario = salario; }


public int getId_profesion() { return id_profesion; }
public void setId_profesion(int id_profesion) { this.id_profesion = id_profesion; }


public DefaultComboBoxModel<String> leer_profesion(){
DefaultComboBoxModel<String> combo = new DefaultComboBoxModel<>();
combo.addElement("0) Elija profesión");
cn = new Conexion(); cn.abrir_conexion();
String sql = "SELECT id_profesion, profesion FROM profesion ORDER BY profesion";
try(PreparedStatement ps = cn.conexionBD.prepareStatement(sql); ResultSet rs = ps.executeQuery()){
while(rs.next()){
combo.addElement(rs.getInt(1) + ") " + rs.getString(2));
}
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
return combo;
}

@Override
public DefaultTableModel leer(){
DefaultTableModel m = new DefaultTableModel(
new Object[]{"ID","Código","NIT","Nombres","Apellidos","Dirección","Teléfono","Fecha Nac.","Género","Profesión","Salario","id_profesion"}, 0
);
String sql = "SELECT d.id, d.codigo, d.nit, d.nombres, d.apellidos, d.direccion, d.telefono, d.fecha_nacimiento, d.genero, p.profesion, d.salario, d.id_profesion\n"+
"FROM docente d INNER JOIN profesion p ON d.id_profesion = p.id_profesion ORDER BY d.id";
cn = new Conexion(); cn.abrir_conexion();
try(PreparedStatement ps = cn.conexionBD.prepareStatement(sql); ResultSet rs = ps.executeQuery()){
while(rs.next()){
m.addRow(new Object[]{
rs.getInt(1), rs.getString(2), rs.getString(3), rs.getString(4), rs.getString(5),
rs.getString(6), rs.getString(7), rs.getString(8), rs.getBoolean(9), rs.getString(10),
rs.getFloat(11), rs.getInt(12)
});
}
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
return m;
}

@Override
public void crear(){
String sql = "INSERT INTO docente (nit,nombres,apellidos,direccion,telefono,fecha_nacimiento,genero,codigo,salario,id_profesion)"+
" VALUES (?,?,?,?,?,?,?,?,?,?)";
cn = new Conexion(); cn.abrir_conexion();
try(PreparedStatement ps = cn.conexionBD.prepareStatement(sql)){
ps.setString(1, getNit());
ps.setString(2, getNombres());
ps.setString(3, getApellidos());
ps.setString(4, getDireccion());
ps.setString(5, getTelefono());
ps.setString(6, getFecha_nacimiento());
ps.setBoolean(7, isGenero());
ps.setString(8, getCodigo());
ps.setFloat(9, getSalario());
ps.setInt(10, getId_profesion());
ps.executeUpdate();
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
}

@Override
public void actualizar(){
String sql = "UPDATE docente SET nit=?,nombres=?,apellidos=?,direccion=?,telefono=?,fecha_nacimiento=?,genero=?,codigo=?,salario=?,id_profesion=? WHERE id=?";
cn = new Conexion(); cn.abrir_conexion();
try(PreparedStatement ps = cn.conexionBD.prepareStatement(sql)){
ps.setString(1, getNit());
ps.setString(2, getNombres());
ps.setString(3, getApellidos());
ps.setString(4, getDireccion());
ps.setString(5, getTelefono());
ps.setString(6, getFecha_nacimiento());
ps.setBoolean(7, isGenero());
ps.setString(8, getCodigo());
ps.setFloat(9, getSalario());
ps.setInt(10, getId_profesion());
ps.setInt(11, getId());
ps.executeUpdate();
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
}

@Override
public void borrar(){
String sql = "DELETE FROM docente WHERE id=?";
cn = new Conexion(); cn.abrir_conexion();
try(PreparedStatement ps = cn.conexionBD.prepareStatement(sql)){
ps.setInt(1, getId());
ps.executeUpdate();
} catch(Exception ex){ System.out.println("Error: "+ex.getMessage()); }
finally { cn.cerrar_conexion(); }
}
}