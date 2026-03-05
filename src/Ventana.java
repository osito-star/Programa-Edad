//Alumno:Galicia López Alejandro
//Grupo:2809

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.JLabel;

public class Ventana extends JFrame {
    int ancho, alto;
    JTextField txtEdad;
    JButton btnAceptar;
    JPanel panelBotones;
    JLabel lblEdad, lblTitulo;
    private int edad1, edad2;

    public Ventana(int edad1, int edad2) {
        this.edad1 = edad1;
        this.edad2 = edad2;
        
        ancho = 400;
        alto = 400;
        setTitle("Resultado Final");
        setSize(ancho, alto);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        panelBotones = new JPanel();

        lblTitulo = new JLabel("=== RESULTADO FINAL DE EDADES ===");
        lblEdad = new JLabel("Las edades ingresadas son: " + edad1 + " y " + edad2);
        JLabel lblResultado1 = new JLabel("Edad 1 (" + edad1 + "): " + ((edad1 >= 18) ? "MAYOR" : "MENOR") + " de edad");
        JLabel lblResultado2 = new JLabel("Edad 2 (" + edad2 + "): " + ((edad2 >= 18) ? "MAYOR" : "MENOR") + " de edad");
        
        String mayor;
        if (edad1 > edad2) {
            mayor = "La edad mayor es: " + edad1;
        } else if (edad2 > edad1) {
            mayor = "La edad mayor es: " + edad2;
        } else {
            mayor = "Ambas edades son iguales: " + edad1;
        }
        JLabel lblMayor = new JLabel(mayor);
        
        btnAceptar = new JButton("Ver resumen completo");

        btnAceptar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String mensaje = "RESUMEN FINAL:\n\n" +
                                 "Edad 1: " + edad1 + " años - " + ((edad1 >= 18) ? "MAYOR de edad" : "MENOR de edad") + "\n" +
                                 "Edad 2: " + edad2 + " años - " + ((edad2 >= 18) ? "MAYOR de edad" : "MENOR de edad") + "\n\n" +
                                 mayor + "\n\n" +
                                 "¡Gracias por usar el programa!";
                
                JOptionPane.showMessageDialog(null, mensaje, "RESUMEN FINAL", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        panelBotones.add(lblTitulo);
        panelBotones.add(lblEdad);
        panelBotones.add(lblResultado1);
        panelBotones.add(lblResultado2);
        panelBotones.add(lblMayor);
        panelBotones.add(btnAceptar);

        add(panelBotones);
    }

    public static void main(String[] args) {
        // Este main ya no se usa, se ejecuta desde Final.java
    }
}