package modelo;


import javax.swing.table.DefaultTableModel;


public abstract class Persona {
private String nit;
private String nombres;
private String apellidos;
private String direccion;
private String telefono; // mismo patrón que tu ZIP (String)
private String fecha_nacimiento; // en tu tarea es string
private boolean genero; // true/false (se almacenará como 1/0 en MySQL)


public Persona(){}


public Persona(String nit, String nombres, String apellidos, String direccion, String telefono,
String fecha_nacimiento, boolean genero) {
this.nit = nit;
this.nombres = nombres;
this.apellidos = apellidos;
this.direccion = direccion;
this.telefono = telefono;
this.fecha_nacimiento = fecha_nacimiento;
this.genero = genero;
}


// Getters/Setters
public String getNit() { return nit; }
public void setNit(String nit) { this.nit = nit; }


public String getNombres() { return nombres; }
public void setNombres(String nombres) { this.nombres = nombres; }


public String getApellidos() { return apellidos; }
public void setApellidos(String apellidos) { this.apellidos = apellidos; }


public String getDireccion() { return direccion; }
public void setDireccion(String direccion) { this.direccion = direccion; }


public String getTelefono() { return telefono; }
public void setTelefono(String telefono) { this.telefono = telefono; }


public String getFecha_nacimiento() { return fecha_nacimiento; }
public void setFecha_nacimiento(String fecha_nacimiento) { this.fecha_nacimiento = fecha_nacimiento; }


public boolean isGenero() { return genero; }
public void setGenero(boolean genero) { this.genero = genero; }


// Stubs (igual idea que tu ZIP)
protected void crear(){}
protected DefaultTableModel leer(){ return null; }
protected void actualizar(){}
protected void borrar(){}
}