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

public class Ventana3 extends JFrame implements ActionListener {
    JTextField numUno, numDos;
    JButton btnOperar, btnContinuar;
    JPanel panel01;
    JLabel lblEdad1, lblEdad2, lblTitulo;
    private ActionListener continuarListener;
    private int edad1, edad2;

    public Ventana3() {
        setTitle("Ingresar Edades");
        setSize(400, 250);
        setDefaultCloseOperation(3);

        panel01 = new JPanel();
        
        lblTitulo = new JLabel("=== INGRESE LAS DOS EDADES ===");
        lblEdad1 = new JLabel("Edad 1:");
        lblEdad2 = new JLabel("Edad 2:");
        numUno = new JTextField(5);
        numDos = new JTextField(5);
        btnOperar = new JButton("Comparar edades");
        btnContinuar = new JButton("Continuar a resultado final");
        
        btnOperar.addActionListener(this);
        
        btnContinuar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (continuarListener != null) {
                    continuarListener.actionPerformed(e);
                }
            }
        });
        
        panel01.add(lblTitulo);
        panel01.add(lblEdad1);
        panel01.add(numUno);
        panel01.add(lblEdad2);
        panel01.add(numDos);
        panel01.add(btnOperar);
        panel01.add(btnContinuar);
        
        add(panel01);
        
        // Deshabilitar botón continuar hasta que se comparen las edades
        btnContinuar.setEnabled(false);
    }

    public static void main(String[] args) {
        Ventana3 v3 = new Ventana3();
        v3.setVisible(true);
    }
    
    public void setBotonListener(ActionListener listener) {
        this.continuarListener = listener;
    }
    
    public int[] getEdades() {
        return new int[]{edad1, edad2};
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String n1 = numUno.getText().trim();
        String n2 = numDos.getText().trim();

        if (n1.isEmpty() || n2.isEmpty()) {
            JOptionPane.showMessageDialog(null, "Por favor ingresa ambas edades.",
                "Campos vacíos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            edad1 = Integer.parseInt(n1);
            edad2 = Integer.parseInt(n2);

            if (edad1 < 0 || edad1 > 120 || edad2 < 0 || edad2 > 120) {
                JOptionPane.showMessageDialog(null, "Por favor ingresa edades válidas (0-120).",
                    "Edad inválida", JOptionPane.WARNING_MESSAGE);
                return;
            }

            // Determinar cuál es mayor
            String mayor;
            if (edad1 > edad2) {
                mayor = "La primera edad (" + edad1 + ") es mayor.";
            } else if (edad2 > edad1) {
                mayor = "La segunda edad (" + edad2 + ") es mayor.";
            } else {
                mayor = "Ambas edades son iguales (" + edad1 + ").";
            }

            // Verificar mayor o menor de edad para cada uno
            String estadoUno = (edad1 >= 18) ? "MAYOR de edad" : "MENOR de edad";
            String estadoDos = (edad2 >= 18) ? "MAYOR de edad" : "MENOR de edad";

            JOptionPane.showMessageDialog(null,
                mayor + "\n\n" +
                "Edad 1 (" + edad1 + "): " + estadoUno + "\n" +
                "Edad 2 (" + edad2 + "): " + estadoDos,
                "Resultado de comparación", JOptionPane.INFORMATION_MESSAGE);
            
            // Habilitar botón continuar después de comparar
            btnContinuar.setEnabled(true);

        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(null, "Por favor ingresa solo números.",
                "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
}