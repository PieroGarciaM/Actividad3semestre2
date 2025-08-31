package vista;


import modelo.Estudiante;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;


public class FrmEstudiante extends JFrame {
private JLabel lblId = new JLabel();
private JTextField txtNit = new JTextField(12);
private JTextField txtNombres = new JTextField(15);
private JTextField txtApellidos = new JTextField(15);
private JTextField txtDireccion = new JTextField(20);
private JTextField txtTelefono = new JTextField(10);
private JTextField txtFechaNac = new JTextField(10);
private JCheckBox chkGenero = new JCheckBox("Masculino? (true/false)");
private JTextField txtCarnet = new JTextField(12);


private JButton btnNuevo = new JButton("Nuevo");
private JButton btnAgregar = new JButton("Agregar");
private JButton btnActualizar = new JButton("Actualizar");
private JButton btnEliminar = new JButton("Eliminar");
private JButton btnRecargar = new JButton("Recargar");


private JTable tbl = new JTable(new DefaultTableModel());
private Estudiante e = new Estudiante();

public FrmEstudiante(){
setTitle("Gestión de Estudiantes");
setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
setSize(900, 520);
setLocationRelativeTo(null);


JPanel form = new JPanel(new GridLayout(0,4,8,8));
form.add(new JLabel("ID:")); form.add(lblId); form.add(new JLabel("")); form.add(new JLabel(""));
form.add(new JLabel("NIT:")); form.add(txtNit);
form.add(new JLabel("Nombres:")); form.add(txtNombres);
form.add(new JLabel("Apellidos:")); form.add(txtApellidos);
form.add(new JLabel("Dirección:")); form.add(txtDireccion);
form.add(new JLabel("Teléfono:")); form.add(txtTelefono);
form.add(new JLabel("Fecha Nac. (texto):")); form.add(txtFechaNac);
form.add(new JLabel("Género:")); form.add(chkGenero);
form.add(new JLabel("Carnet:")); form.add(txtCarnet);


JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
botones.add(btnNuevo); botones.add(btnAgregar); botones.add(btnActualizar);
botones.add(btnEliminar); botones.add(btnRecargar);


add(form, BorderLayout.NORTH);
add(new JScrollPane(tbl), BorderLayout.CENTER);
add(botones, BorderLayout.SOUTH);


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
txtNit.setText(tbl.getValueAt(row,1).toString());
txtNombres.setText(tbl.getValueAt(row,2).toString());
txtApellidos.setText(tbl.getValueAt(row,3).toString());
txtDireccion.setText(tbl.getValueAt(row,4).toString());
txtTelefono.setText(tbl.getValueAt(row,5).toString());
txtFechaNac.setText(tbl.getValueAt(row,6).toString());
chkGenero.setSelected(Boolean.parseBoolean(tbl.getValueAt(row,7).toString()));
txtCarnet.setText(tbl.getValueAt(row,8).toString());
}
}
});


recargar();
}
private void recargar(){ tbl.setModel(e.leer()); }


private void limpiar(){
lblId.setText(""); txtNit.setText(""); txtNombres.setText(""); txtApellidos.setText("");
txtDireccion.setText(""); txtTelefono.setText(""); txtFechaNac.setText("");
chkGenero.setSelected(false); txtCarnet.setText("");
}


private void agregar(){
try{
Estudiante x = new Estudiante(
txtNit.getText().trim(),
txtNombres.getText().trim(),
txtApellidos.getText().trim(),
txtDireccion.getText().trim(),
txtTelefono.getText().trim(),
txtFechaNac.getText().trim(),
chkGenero.isSelected(),
txtCarnet.getText().trim()
);
x.crear(); recargar(); limpiar();
JOptionPane.showMessageDialog(this, "Estudiante agregado");
} catch(Exception ex){ mostrarError(ex);}
}

private void actualizar(){
if (lblId.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione un registro"); return; }
try{
Estudiante x = new Estudiante(
txtNit.getText().trim(),
txtNombres.getText().trim(),
txtApellidos.getText().trim(),
txtDireccion.getText().trim(),
txtTelefono.getText().trim(),
txtFechaNac.getText().trim(),
chkGenero.isSelected(),
txtCarnet.getText().trim()
);
x.setId(Integer.parseInt(lblId.getText()));
x.actualizar(); recargar(); limpiar();
JOptionPane.showMessageDialog(this, "Estudiante actualizado");
} catch(Exception ex){ mostrarError(ex);}
}


private void eliminar(){
if (lblId.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione un registro"); return; }
int op = JOptionPane.showConfirmDialog(this, "¿Eliminar?", "Confirmar", JOptionPane.YES_NO_OPTION);
if (op == JOptionPane.YES_OPTION){
try{
Estudiante x = new Estudiante();
x.setId(Integer.parseInt(lblId.getText()));
x.borrar(); recargar(); limpiar();
JOptionPane.showMessageDialog(this, "Estudiante eliminado");
} catch(Exception ex){ mostrarError(ex);}
}
}

private void mostrarError(Exception ex){
ex.printStackTrace();
JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}
}