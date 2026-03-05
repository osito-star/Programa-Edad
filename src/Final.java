//Alumno:Galicia López Alejandro
//Grupo:2809

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class Final {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                // Variables para compartir datos entre ventanas
                final int[] edades = new int[2];
                
                // 1. Primero abre Ventana2 (saludo)
                Ventana2 v2 = new Ventana2();
                v2.setVisible(true);
                v2.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

                v2.addWindowListener(new java.awt.event.WindowAdapter() {
                    @Override
                    public void windowClosing(java.awt.event.WindowEvent e) {
                        // No hacer nada, esperar al botón
                    }
                });

                // Configurar el botón de Ventana2 para pasar a Ventana3
                v2.setBotonListener(new java.awt.event.ActionListener() {
                    @Override
                    public void actionPerformed(java.awt.event.ActionEvent e) {
                        v2.dispose(); // cierra Ventana2

                        // 2. Abre Ventana3 para ingresar las edades
                        Ventana3 v3 = new Ventana3();
                        v3.setVisible(true);
                        v3.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

                        // Configurar el botón de Ventana3 para pasar a Ventana1
                        v3.setBotonListener(new java.awt.event.ActionListener() {
                            @Override
                            public void actionPerformed(java.awt.event.ActionEvent e) {
                                // Obtener las edades de Ventana3
                                int[] edadesIngresadas = v3.getEdades();
                                
                                if (edadesIngresadas != null) {
                                    edades[0] = edadesIngresadas[0];
                                    edades[1] = edadesIngresadas[1];
                                    
                                    v3.dispose(); // cierra Ventana3

                                    // 3. Abre Ventana1 para mostrar resultados
                                    Ventana v = new Ventana(edades[0], edades[1]);
                                    v.setVisible(true);
                                    v.setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);

                                    v.addWindowListener(new java.awt.event.WindowAdapter() {
                                        @Override
                                        public void windowClosing(java.awt.event.WindowEvent e) {
                                            v.dispose();
                                            System.exit(0);
                                        }
                                    });
                                }
                            }
                        });
                    }
                });
            }
        });
    }
}