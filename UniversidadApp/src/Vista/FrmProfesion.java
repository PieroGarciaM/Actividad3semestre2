package vista;


import modelo.Profesion;


import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.awt.event.*;
import java.sql.SQLException;

public class FrmProfesion extends JFrame {
private JTextField txtId = new JTextField(6);
private JTextField txtProfesion = new JTextField(20);
private JButton btnNuevo = new JButton("Nuevo");
private JButton btnGuardar = new JButton("Guardar");
private JButton btnActualizar = new JButton("Actualizar");
private JButton btnEliminar = new JButton("Eliminar");
private JButton btnRecargar = new JButton("Recargar");


private JTable tbl = new JTable(new DefaultTableModel(new Object[]{"ID","Profesión"}, 0));
private Profesion current = new Profesion();
public FrmProfesion(){
setTitle("Catálogo de Profesiones");
setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
setSize(600, 400);
setLocationRelativeTo(null);


txtId.setEnabled(false);


JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT));
form.add(new JLabel("ID:")); form.add(txtId);
form.add(new JLabel("Profesión:")); form.add(txtProfesion);


JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT));
botones.add(btnNuevo); botones.add(btnGuardar); botones.add(btnActualizar);
botones.add(btnEliminar); botones.add(btnRecargar);


add(form, BorderLayout.NORTH);
add(new JScrollPane(tbl), BorderLayout.CENTER);
add(botones, BorderLayout.SOUTH);


btnNuevo.addActionListener(e -> limpiar());
btnRecargar.addActionListener(e -> cargarTabla());


btnGuardar.addActionListener(e -> {
try{
Profesion p = new Profesion(txtProfesion.getText().trim());
int id = p.insertar();
txtId.setText(String.valueOf(id));
cargarTabla();
JOptionPane.showMessageDialog(this, "Insertado con ID "+id);
} catch (SQLException ex){ mostrarError(ex);}
});


btnActualizar.addActionListener(e -> {
if (txtId.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione un registro."); return; }
try{
Profesion p = new Profesion(Integer.parseInt(txtId.getText()), txtProfesion.getText().trim());
p.actualizar();
cargarTabla();
JOptionPane.showMessageDialog(this, "Actualizado.");
}catch (SQLException ex){ mostrarError(ex);}
});

btnEliminar.addActionListener(e -> {
if (txtId.getText().isEmpty()) { JOptionPane.showMessageDialog(this, "Seleccione un registro."); return; }
int op = JOptionPane.showConfirmDialog(this, "¿Eliminar?", "Confirmar", JOptionPane.YES_NO_OPTION);
if (op == JOptionPane.YES_OPTION){
try{
Profesion p = new Profesion();
p.setId_profesion(Integer.parseInt(txtId.getText()));
p.eliminar();
limpiar();
cargarTabla();
JOptionPane.showMessageDialog(this, "Eliminado.");
}catch (SQLException ex){ mostrarError(ex);}
}
});

tbl.addMouseListener(new MouseAdapter(){
@Override public void mouseClicked(MouseEvent e){
int row = tbl.getSelectedRow();
if (row >= 0){
txtId.setText(tbl.getValueAt(row, 0).toString());
txtProfesion.setText(tbl.getValueAt(row, 1).toString());
}
}
});


cargarTabla();
}

private void cargarTabla(){
tbl.setModel(new Profesion().listar());
}


private void limpiar(){
txtId.setText("");
txtProfesion.setText("");
txtProfesion.requestFocus();
}
private void mostrarError(Exception ex){
ex.printStackTrace();
JOptionPane.showMessageDialog(this, ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
}
}