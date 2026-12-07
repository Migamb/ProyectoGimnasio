package VIEW;

import java.awt.BorderLayout;
import LOGIC.Observer.MatriculaPublisher;

public class FrmInicio extends javax.swing.JFrame {

    private PanelGenerarMatricula panelGenerarMatricula = new PanelGenerarMatricula();
    private PanelListaMatricula panelListaMatricula = new PanelListaMatricula();
    private final PanelGestionPagos panelGestionPagos = new PanelGestionPagos();

    public FrmInicio() {
        initComponents();
        this.pack();
        this.setLocationRelativeTo(null);

        MatriculaPublisher.getInstance().suscribir(panelListaMatricula);
        MatriculaPublisher.getInstance().suscribir(panelGestionPagos);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel7 = new javax.swing.JLabel();
        panelContenido = new javax.swing.JPanel();
        btnListaMatricula2 = new javax.swing.JButton();
        btnListaMatricula1 = new javax.swing.JButton();
        btnGenerarMatricula = new javax.swing.JButton();
        btnRegistrarCliente = new javax.swing.JButton();
        fondo3 = new javax.swing.JLabel();

        jLabel7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/FONDOS/ICONO.png"))); // NOI18N

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        panelContenido.setBackground(new java.awt.Color(255, 255, 255));
        panelContenido.setLayout(new java.awt.BorderLayout());
        getContentPane().add(panelContenido, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 0, 500, 380));

        btnListaMatricula2.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnListaMatricula2.setText("Gestion de pagos");
        btnListaMatricula2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListaMatricula2ActionPerformed(evt);
            }
        });
        getContentPane().add(btnListaMatricula2, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 200, 143, 43));

        btnListaMatricula1.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnListaMatricula1.setText("Lista matriculas");
        btnListaMatricula1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListaMatricula1ActionPerformed(evt);
            }
        });
        getContentPane().add(btnListaMatricula1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 140, 143, 43));

        btnGenerarMatricula.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnGenerarMatricula.setText("Generar matricula");
        btnGenerarMatricula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarMatriculaActionPerformed(evt);
            }
        });
        getContentPane().add(btnGenerarMatricula, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 80, 143, 43));

        btnRegistrarCliente.setFont(new java.awt.Font("Segoe UI Black", 0, 12)); // NOI18N
        btnRegistrarCliente.setText("Registrar cliente");
        btnRegistrarCliente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnRegistrarClienteActionPerformed(evt);
            }
        });
        getContentPane().add(btnRegistrarCliente, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 20, 143, 43));

        fondo3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/FONDOS/fondo1.png"))); // NOI18N
        getContentPane().add(fondo3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 170, 380));
    }// </editor-fold>//GEN-END:initComponents

    private void btnRegistrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnRegistrarClienteActionPerformed
        PanelRegistrarCliente registrarCliente = new PanelRegistrarCliente();
        registrarCliente.setSize(panelContenido.getWidth(), panelContenido.getHeight());
        registrarCliente.setLocation(0, 0);
        panelContenido.removeAll();
        panelContenido.add(registrarCliente, BorderLayout.CENTER);
        panelContenido.revalidate();
        panelContenido.repaint();
    }//GEN-LAST:event_btnRegistrarClienteActionPerformed

    private void btnGenerarMatriculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarMatriculaActionPerformed
        panelGenerarMatricula.setSize(panelContenido.getWidth(), panelContenido.getHeight());
        panelGenerarMatricula.setLocation(0, 0);
        panelContenido.removeAll();
        panelContenido.add(panelGenerarMatricula, BorderLayout.CENTER);
        panelContenido.revalidate();
        panelContenido.repaint();
    }//GEN-LAST:event_btnGenerarMatriculaActionPerformed

    private void btnListaMatricula1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListaMatricula1ActionPerformed
        panelListaMatricula.setSize(
                panelContenido.getWidth(),
                panelContenido.getHeight());
        panelListaMatricula.setLocation(0, 0);
        panelContenido.removeAll();
        panelContenido.add(panelListaMatricula, BorderLayout.CENTER);
        panelContenido.revalidate();
        panelContenido.repaint();
    }//GEN-LAST:event_btnListaMatricula1ActionPerformed

    private void btnListaMatricula2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnListaMatricula2ActionPerformed
        panelGestionPagos.setSize(
                panelContenido.getWidth(),
                panelContenido.getHeight());
        panelGestionPagos.setLocation(0, 0);
        panelContenido.removeAll();
        panelContenido.add(panelGestionPagos, BorderLayout.CENTER);
        panelContenido.revalidate();
        panelContenido.repaint();
    }//GEN-LAST:event_btnListaMatricula2ActionPerformed

    public static void main(String args[]) {
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException | InstantiationException
                | IllegalAccessException | javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(FrmInicio.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }

        // Verificar conexión antes de abrir la ventana principal
        try {
            LOGIC.Singleton.DatabaseConnection.getInstance();
        } catch (RuntimeException e) {
            javax.swing.JOptionPane.showMessageDialog(
                null,
                "No se pudo conectar a la base de datos.\n\n" +
                "Asegúrese de que MySQL esté corriendo y defina MYSQL_USER y MYSQL_PASSWORD.\n\n" +
                "Detalle: " + e.getMessage(),
                "Error de conexión",
                javax.swing.JOptionPane.ERROR_MESSAGE
            );
            System.exit(1);
        }

        java.awt.EventQueue.invokeLater(() -> new FrmInicio().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnGenerarMatricula;
    private javax.swing.JButton btnListaMatricula1;
    private javax.swing.JButton btnListaMatricula2;
    private javax.swing.JButton btnRegistrarCliente;
    private javax.swing.JLabel fondo3;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel panelContenido;
    // End of variables declaration//GEN-END:variables
}
