package vista;


import modelo.Docente;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;


public class FrmDocente extends JFrame {
private JLabel lblId = new JLabel();
private JTextField txtCodigo = new JTextField(10);
private JTextField txtNit = new JTextField(12);
private JTextField txtNombres = new JTextField(15);
private JTextField txtApellidos = new JTextField(15);
private JTextField txtDireccion = new JTextField(20);
private JTextField txtTelefono = new JTextField(10);
private JTextField txtFechaNac = new JTextField(10);
private JCheckBox chkGenero = new JCheckBox("Masculino? (true/false)");
private JTextField txtSalario = new JTextField(8);
private JComboBox<String> cmbProfesion = new JComboBox<>();


private JButton btnNuevo = new JButton("Nuevo");
private JButton btnAgregar = new JButton("Agregar");
private JButton btnActualizar = new JButton("Actualizar");
private JButton btnEliminar = new JButton("Eliminar");
private JButton btnRecargar = new JButton("Recargar");


private JTable tbl = new JTable(new DefaultTableModel());
private Docente d = new Docente();

public FrmDocente(){
setTitle("Gestión de Docentes");
setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
setSize(900, 550);
setLocationRelativeTo(null);


JPanel form = new JPanel(new GridLayout(0,4,8,8));
form.add(new JLabel("ID:")); form.add(lblId); form.add(new JLabel("")); form.add(new JLabel(""));
form.add(new JLabel("Código:")); form.add(txtCodigo);
form.add(new JLabel("NIT:")); form.add(txtNit);
form.add(new JLabel("Nombres:")); form.add(txtNombres);
form.add(new JLabel("Apellidos:")); form.add(txtApellidos);
form.add(new JLabel("Dirección:")); form.add(txtDireccion);
form.add(new JLabel("Teléfono:")); form.add(txtTelefono);
form.add(new JLabel("Fecha Nac. (texto):")); form.add(txtFechaNac);
form.add(new JLabel("Género:")); form.add(chkGenero);
form.add(new JLabel("Salario (float):")); form.add(txtSalario);
form.add(new JLabel("Profesión:")); form.add(cmbProfesion);


JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
botones.add(btnNuevo); botones.add(btnAgregar); botones.add(btnActualizar);
botones.add(btnEliminar); botones.add(btnRecargar);


add(form, BorderLayout.NORTH);
add(new JScrollPane(tbl), BorderLayout.CENTER);
add(botones, BorderLayout.SOUTH);

// Eventos
btnNuevo.addActionListener(e -> limpiar());
btnRecargar.addActionListener(e -> recargar());
btnAgregar.addActionListener(e -> agregar());
btnActualizar.addActionListener(e -> actualizar());
btnEliminar.addActionListener(e -> eliminar());


tbl.addMouseListener(new MouseAdapter(){
@Override public void mouseClicked(MouseEvent e){
int row = tbl.getSelectedRow();
if (row >= 0){
lblId.setText(tbl.getValueAt(row,0).toString());
txtCodigo.setText(tbl.getValueAt(row,1).toString());
txtNit.setText(tbl.getValueAt(row,2).toString());
txtNombres.setText(tbl.getValueAt(row,3).toString());
txtApellidos.setText(tbl.getValueAt(row,4).toString());
txtDireccion.setText(tbl.getValueAt(row,5).toString());
txtTelefono.setText(tbl.getValueAt(row,6).toString());
txtFechaNac.setText(tbl.getValueAt(row,7).toString());
chkGenero.setSelected(Boolean.parseBoolean(tbl.getValueAt(row,8).toString()));
// col 9 es nombre de profesión, col 10 salario, col 11 id_profesion
txtSalario.setText(tbl.getValueAt(row,10).toString());
seleccionarComboPorId(tbl.getValueAt(row,11).toString());
}
}
});

// carga inicial
cmbProfesion.setModel(d.leer_profesion());
recargar();
}


private void recargar(){ tbl.setModel(d.leer()); }


private void limpiar(){
lblId.setText(""); txtCodigo.setText(""); txtNit.setText(""); txtNombres.setText("");
txtApellidos.setText(""); txtDireccion.setText(""); txtTelefono.setText("");
txtFechaNac.setText(""); chkGenero.setSelected(false); txtSalario.setText("");
cmbProfesion.setSelectedIndex(0);
}


private int idProfesionSeleccionado(){
// items con formato "id) nombre"
Object sel = cmbProfesion.getSelectedItem();
if (sel == null) return 0;
String s = sel.toString();
int idx = s.indexOf(')');
if (idx > 0) return Integer.parseInt(s.substring(0, idx));
return 0;
}
private void seleccionarComboPorId(String id){
for (int i=0;i<cmbProfesion.getItemCount();i++){
String s = cmbProfesion.getItemAt(i);
int idx = s.indexOf(')');
if (idx>0 && s.substring(0,idx).equals(id)){
cmbProfesion.setSelectedIndex(i); return;
}
}
}

private void agregar(){
try{
Docente x = new Docente(
txtNit.getText().trim(),
txtNombres.getText().trim(),
txtApellidos.getText().trim(),
txtDireccion.getText().trim(),
txtTelefono.getText().trim(),
txtFechaNac.getText().trim(),
chkGenero.isSelected(),
txtCodigo.getText().trim(),
Float.parseFloat(txtSalario.getText().trim()),
idProfesionSeleccionado()
);
x.crear();
recargar(); limpiar();
JOptionPane.showMessageDialog(this, "Docente agregado");
} catch(Exception ex){ mostrarError(ex);}
}

private void actualizar(){
if (lblId.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione un registro"); return; }
try{
Docente x = new Docente(
txtNit.getText().trim(),
txtNombres.getText().trim(),
txtApellidos.getText().trim(),
txtDireccion.getText().trim(),
txtTelefono.getText().trim(),
txtFechaNac.getText().trim(),
chkGenero.isSelected(),
txtCodigo.getText().trim(),
Float.parseFloat(txtSalario.getText().trim()),
idProfesionSeleccionado()
);
x.setId(Integer.parseInt(lblId.getText()));
x.actualizar();
recargar(); limpiar();
JOptionPane.showMessageDialog(this, "Docente actualizado");
} catch(Exception ex){ mostrarError(ex);}
}


private void eliminar(){
if (lblId.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione un registro"); return; }
int op = JOptionPane.showConfirmDialog(this, "¿Eliminar?", "Confirmar", JOptionPane.YES_NO_OPTION);
if (op == JOptionPane.YES_OPTION){
try{
Docente x = new Docente();
x.setId(Integer.parseInt(lblId.getText()));
x.borrar();
recargar(); limpiar();
JOptionPane.showMessageDialog(this, "Docente eliminado");
} catch(Exception ex){ mostrarError(ex);}
}
}


private void mostrarError(Exception ex){
ex.printStackTrace();
JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}
}