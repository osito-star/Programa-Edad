//Alumno:Galicia López Alejandro
//Grupo:2809

import java.awt.BorderLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JLabel;

public class Ventana2 extends JFrame {
    JButton btnSaludar;
    JButton btnContinuar;
    JPanel panel;
    JLabel lblMensaje;
    private ActionListener continuarListener;
    
    public Ventana2() {
        setTitle("Saludo Inicial");
        setSize(400, 400);
        setDefaultCloseOperation(3);
        
        panel = new JPanel();
        lblMensaje = new JLabel("¡Bienvenido! Vamos a verificar edades.");
        btnSaludar = new JButton("Saludar");
        btnContinuar = new JButton("Continuar a ingresar edades");
        
        btnSaludar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(null, "¡Hola! Prepárate para ingresar las edades.");
            }
        });
        
        btnContinuar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (continuarListener != null) {
                    continuarListener.actionPerformed(e);
                }
            }
        });
        
        panel.add(lblMensaje);
        panel.add(btnSaludar);
        panel.add(btnContinuar);
        add(panel, BorderLayout.CENTER);
    }
    
    public void setBotonListener(ActionListener listener) {
        this.continuarListener = listener;
    }
    
    public static void main(String[] args) {
        Ventana2 v2 = new Ventana2();
        v2.setVisible(true);
    }
}