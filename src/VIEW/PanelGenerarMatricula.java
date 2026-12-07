package VIEW;

import java.util.Date;
import javax.swing.JSpinner;
import javax.swing.SpinnerDateModel;
import java.util.Calendar;
import javax.swing.JOptionPane;
import DATA.Customer;
import DATA.Membership;
import DATA.Payment;
import LOGIC.Facade.GymFacade;
import LOGIC.Observer.MatriculaPublisher;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.time.LocalDate;
import java.time.ZoneId;

public class PanelGenerarMatricula extends javax.swing.JPanel {

    private final GymFacade facade = new GymFacade();
    private Membership matriculaActual;
    private Payment pago;

    public PanelGenerarMatricula() {
        initComponents();
        txtFiltrarDNI.getDocument().addDocumentListener(
                new DocumentListener() {

            @Override
            public void insertUpdate(DocumentEvent e) {
                invalidarPago();
            }

            @Override
            public void removeUpdate(DocumentEvent e) {
                invalidarPago();
            }

            @Override
            public void changedUpdate(DocumentEvent e) {
                invalidarPago();
            }
        }
        );
        spFechaFin.setEnabled(false);
        chkCancelado.setEnabled(false);
        txtNombre.setEditable(false);
        txtNombre.setFocusable(false);
        txtApellido.setEditable(false);
        txtApellido.setFocusable(false);
        txtDNI.setEditable(false);
        txtDNI.setFocusable(false);
        txtTelefono.setEditable(false);
        txtTelefono.setFocusable(false);

        Calendar cal = Calendar.getInstance();
        cal.set(Calendar.HOUR_OF_DAY, 0);
        cal.set(Calendar.MINUTE, 0);
        cal.set(Calendar.SECOND, 0);
        cal.set(Calendar.MILLISECOND, 0);
        Date hoy = cal.getTime();

        SpinnerDateModel modelo = new SpinnerDateModel(hoy, hoy, null, Calendar.DAY_OF_MONTH);
        spFechaInicio.setModel(modelo);
        spFechaInicio.setEditor(new JSpinner.DateEditor(spFechaInicio, "dd/MM/yyyy"));
        spFechaFin.setModel(new javax.swing.SpinnerDateModel());
        spFechaFin.setEditor(new javax.swing.JSpinner.DateEditor(spFechaFin, "dd/MM/yyyy"));

        spFechaInicio.addChangeListener(e -> {
            invalidarPago();
            actualizarFechaFin();
        });

        actualizarFechaFin();
    }

    public void setCancelado(boolean estado) {
        chkCancelado.setSelected(estado);
    }

    public void setPago(Payment p) {
        this.pago = p;
    }

    public void setMatriculaActual(Membership m) {
        this.matriculaActual = m;
    }

    private void invalidarPago() {
        pago = null;
        matriculaActual = null;
        chkCancelado.setSelected(false);
        chkCancelado.setEnabled(false);
    }

    private void actualizarFechaFin() {

        Membership temporal = facade.crearMatricula(
                cboTipoMatricula.getSelectedItem().toString());

        Date fechaSeleccionada = (Date) spFechaInicio.getValue();

        LocalDate fechaInicio = java.time.Instant
                .ofEpochMilli(fechaSeleccionada.getTime())
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

        temporal.setStartDate(fechaInicio);

        spFechaFin.setValue(
                java.sql.Date.valueOf(temporal.calculateEndDate()));
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel8 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();
        jLabel12 = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        txtFiltrarDNI = new javax.swing.JTextField();
        btnBuscar = new javax.swing.JButton();
        jLabel5 = new javax.swing.JLabel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel7 = new javax.swing.JLabel();
        txtNombre = new javax.swing.JTextField();
        txtApellido = new javax.swing.JTextField();
        txtDNI = new javax.swing.JTextField();
        txtTelefono = new javax.swing.JTextField();
        cboTipoMatricula = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        spFechaInicio = new javax.swing.JSpinner();
        jLabel10 = new javax.swing.JLabel();
        spFechaFin = new javax.swing.JSpinner();
        jLabel11 = new javax.swing.JLabel();
        btnPago = new javax.swing.JButton();
        chkCancelado = new javax.swing.JCheckBox();
        btnGenerarMatricula = new javax.swing.JButton();
        jLabel13 = new javax.swing.JLabel();

        jLabel8.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel8.setText("Nombre:");

        jLabel12.setIcon(new javax.swing.ImageIcon(getClass().getResource("/FONDOS/ICONO.png"))); // NOI18N

        jPanel1.setBackground(new java.awt.Color(255, 255, 255));

        txtFiltrarDNI.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtFiltrarDNIActionPerformed(evt);
            }
        });

        btnBuscar.setText("BUSCAR");
        btnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnBuscarActionPerformed(evt);
            }
        });

        jLabel5.setFont(new java.awt.Font("Segoe UI", 0, 13)); // NOI18N
        jLabel5.setText("Filtrar cliente (DNI): ");

        jLabel1.setFont(new java.awt.Font("Bookman Old Style", 3, 26)); // NOI18N
        jLabel1.setText("GENERAR MATRICULA");

        jLabel2.setFont(new java.awt.Font("Segoe UI", 0, 18)); // NOI18N
        jLabel2.setText("-------------------------- Datos ---------------------------");

        jLabel3.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel3.setText("Teléfono:");

        jLabel4.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel4.setText("Nombre:");

        jLabel6.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel6.setText("Apellido:");

        jLabel7.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel7.setText("DNI:");

        cboTipoMatricula.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Mensual", "Trimestral", "Anual", "Visitante" }));
        cboTipoMatricula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboTipoMatriculaActionPerformed(evt);
            }
        });

        jLabel9.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel9.setText("Tipo de matricula:");

        jLabel10.setFont(new java.awt.Font("Segoe UI", 0, 14)); // NOI18N
        jLabel10.setText("Fecha inicio: ");

        jLabel11.setText("Fecha fin: ");

        btnPago.setText("PAGO");
        btnPago.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnPagoActionPerformed(evt);
            }
        });

        chkCancelado.setText("Cancelado");
        chkCancelado.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                chkCanceladoActionPerformed(evt);
            }
        });

        btnGenerarMatricula.setText("GENERAR NUEVA MATRICULA");
        btnGenerarMatricula.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarMatriculaActionPerformed(evt);
            }
        });

        jLabel13.setIcon(new javax.swing.ImageIcon(getClass().getResource("/FONDOS/ICONO.png"))); // NOI18N

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 340, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 69, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(27, 27, 27)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel4)
                            .addComponent(jLabel7))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtNombre, javax.swing.GroupLayout.DEFAULT_SIZE, 137, Short.MAX_VALUE)
                            .addComponent(txtDNI))
                        .addGap(18, 18, Short.MAX_VALUE)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel6)
                            .addComponent(jLabel3))
                        .addGap(24, 24, 24)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addComponent(txtTelefono, javax.swing.GroupLayout.DEFAULT_SIZE, 138, Short.MAX_VALUE)
                            .addComponent(txtApellido)))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addComponent(jLabel9)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel10)
                                        .addGap(117, 117, 117)))
                                .addGap(38, 38, 38)
                                .addComponent(cboTipoMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, 105, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                                .addGap(24, 24, 24)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(spFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED))
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(btnPago, javax.swing.GroupLayout.PREFERRED_SIZE, 177, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(23, 23, 23)))
                                .addComponent(jLabel11)
                                .addGap(18, 18, 18)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(chkCancelado)
                                    .addComponent(spFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, 141, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel1Layout.createSequentialGroup()
                                .addGap(9, 9, 9)
                                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel1Layout.createSequentialGroup()
                                        .addComponent(jLabel5)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(txtFiltrarDNI, javax.swing.GroupLayout.PREFERRED_SIZE, 131, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 123, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jLabel2))))
                        .addGap(0, 0, Short.MAX_VALUE)))
                .addGap(36, 36, 36))
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGap(98, 98, 98)
                .addComponent(btnGenerarMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, 295, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 68, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtFiltrarDNI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(btnBuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jLabel2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtApellido, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel6))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel1Layout.createSequentialGroup()
                        .addComponent(txtNombre, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(4, 4, 4)))
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel7)
                    .addComponent(txtDNI, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(txtTelefono, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(cboTipoMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9))
                .addGap(18, 18, 18)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel10)
                    .addComponent(spFechaFin, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel11)
                    .addComponent(spFechaInicio, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnPago, javax.swing.GroupLayout.PREFERRED_SIZE, 23, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(chkCancelado))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(btnGenerarMatricula, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(24, 24, 24))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerarMatriculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarMatriculaActionPerformed
        if (txtFiltrarDNI.getText().trim().isEmpty()
                || !txtFiltrarDNI.getText().trim().equals(txtDNI.getText().trim())) {

            JOptionPane.showMessageDialog(this,
                    "Debe buscar al cliente antes de generar la matrícula.");
            return;
        }
        if (!chkCancelado.isSelected() || pago == null
                || matriculaActual == null) {

            JOptionPane.showMessageDialog(this,
                    "Debe registrar el pago antes de generar la matrícula.");
            return;
        }

        String dni = txtFiltrarDNI.getText().trim();

        if (facade.buscarCliente(dni) == null) {
            JOptionPane.showMessageDialog(this,
                    "Cliente no encontrado.");
            return;
        }

        // Conservar la matrícula decorada y asignar el pago
        matriculaActual.setPaymentData(pago);

        if (facade.guardarMatricula(dni, matriculaActual)) {

            // Notificar a los observadores
            MatriculaPublisher.getInstance().notificar();

            JOptionPane.showMessageDialog(this,
                    "Matrícula generada correctamente.");

            chkCancelado.setSelected(false);
            chkCancelado.setEnabled(false);
            pago = null;
            matriculaActual = null;

        } else {
            JOptionPane.showMessageDialog(this,
                    "Error al guardar la matrícula.");
        }


    }//GEN-LAST:event_btnGenerarMatriculaActionPerformed

    private void chkCanceladoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_chkCanceladoActionPerformed

    }//GEN-LAST:event_chkCanceladoActionPerformed

    private void btnPagoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPagoActionPerformed
        if (txtFiltrarDNI.getText().trim().isEmpty()
                || !txtFiltrarDNI.getText().trim().equals(txtDNI.getText().trim())) {

            JOptionPane.showMessageDialog(this,
                    "Debe buscar al cliente antes de realizar el pago.");
            return;
        }
        String dni = txtFiltrarDNI.getText().trim();

        if (facade.buscarCliente(dni) == null) {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
            return;
        }

        // Reiniciar el pago anterior
        pago = null;
        chkCancelado.setSelected(false);
        chkCancelado.setEnabled(false);

        // Crear matrícula base
        matriculaActual = facade.crearMatricula(
                cboTipoMatricula.getSelectedItem().toString());

// Obtener la fecha seleccionada
        Date fechaSeleccionada = (Date) spFechaInicio.getValue();

        LocalDate fechaInicio = java.time.Instant
                .ofEpochMilli(fechaSeleccionada.getTime())
                .atZone(ZoneId.systemDefault())
                .toLocalDate();

// Asignar la fecha a la matrícula
        matriculaActual.setStartDate(fechaInicio);

// Actualizar la fecha final
        spFechaFin.setValue(
                java.sql.Date.valueOf(matriculaActual.calculateEndDate()));

        // Abrir ventana de servicios adicionales
        dlgExtras ventanaExtras = new dlgExtras(
                null, true, matriculaActual);

        ventanaExtras.setLocationRelativeTo(this);
        ventanaExtras.setVisible(true);

        if (!ventanaExtras.isConfirmado()) {
            matriculaActual = null;
            return;
        }

        // Recuperar matrícula decorada
        matriculaActual = ventanaExtras.getMatriculaDecorada();

        // Abrir ventana de pago
        dlgPago ventanaPago = new dlgPago(null, true, this);

        ventanaPago.cargarDatos(
                txtNombre.getText(),
                txtApellido.getText(),
                dni,
                matriculaActual);

        ventanaPago.setLocationRelativeTo(this);
        ventanaPago.setVisible(true);
    }//GEN-LAST:event_btnPagoActionPerformed

    private void cboTipoMatriculaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboTipoMatriculaActionPerformed

        invalidarPago();
        actualizarFechaFin();
    }//GEN-LAST:event_cboTipoMatriculaActionPerformed

    private void btnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnBuscarActionPerformed
        pago = null;
        matriculaActual = null;
        chkCancelado.setSelected(false);
        chkCancelado.setEnabled(false);
        String dni = txtFiltrarDNI.getText().trim();
        if (dni.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Ingrese un DNI.");
            return;
        }

        Customer c = facade.buscarCliente(dni);
        if (c != null) {
            txtNombre.setText(c.getName());
            txtApellido.setText(c.getLastName());
            txtDNI.setText(c.getDNI());
            txtTelefono.setText(c.getPhoneNumber());
        } else {
            JOptionPane.showMessageDialog(this, "Cliente no encontrado.");
            txtNombre.setText("");
            txtApellido.setText("");
            txtDNI.setText("");
            txtTelefono.setText("");
        }
    }//GEN-LAST:event_btnBuscarActionPerformed

    private void txtFiltrarDNIActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtFiltrarDNIActionPerformed

    }//GEN-LAST:event_txtFiltrarDNIActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnBuscar;
    private javax.swing.JButton btnGenerarMatricula;
    private javax.swing.JButton btnPago;
    private javax.swing.JComboBox<String> cboTipoMatricula;
    private javax.swing.JCheckBox chkCancelado;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JSpinner spFechaFin;
    private javax.swing.JSpinner spFechaInicio;
    private javax.swing.JTextField txtApellido;
    private javax.swing.JTextField txtDNI;
    private javax.swing.JTextField txtFiltrarDNI;
    private javax.swing.JTextField txtNombre;
    private javax.swing.JTextField txtTelefono;
    // End of variables declaration//GEN-END:variables
}
