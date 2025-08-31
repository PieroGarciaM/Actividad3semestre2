package vista;


import javax.swing.*;


public class Main {
public static void main(String[] args) {
SwingUtilities.invokeLater(() -> {
new FrmProfesion().setVisible(true); // abre catálogo de profesiones
new FrmDocente().setVisible(true); // abre docentes
new FrmEstudiante().setVisible(true);// abre estudiantes
});
}
}