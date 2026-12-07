package VIEW;

import DATA.Customer;
import DATA.CustomerDAO;
import javax.swing.table.DefaultTableModel;
import LOGIC.Observer.MatriculaObserver;

public class PanelListaMatricula extends javax.swing.JPanel implements MatriculaObserver {

    private final CustomerDAO dao = new CustomerDAO();

    public PanelListaMatricula() {

        initComponents();

        tblMatricula.getTableHeader().setFont(
                new java.awt.Font("Arial", java.awt.Font.BOLD, 9)
        );

        cargarDatos();
    }

    public void cargarDatos() {
        DefaultTableModel modelo = new DefaultTableModel(
                new String[]{
                    "Nombre", "Apellido", "DNI", "Tlfn.",
                    "T/Matricula", "F/Inicio", "F/Fin", "Extras", "Estado"
                }, 0);

        int totalMatriculas = 0, totalVisitantes = 0;

        for (Customer c : dao.getAllCustomers()) {
            if (c.getMembership() != null) {
                String estado = c.getMembership().isExpired()
                        ? "Vencido" : "Pagado";

                String extras = c.getMembership().getExtras();
                if (extras == null) {
                    extras = "Ninguno";
                }

                modelo.addRow(new Object[]{
                    c.getName(),
                    c.getLastName(),
                    c.getDNI(),
                    c.getPhoneNumber(),
                    c.getMembership().getType(),
                    c.getMembership().getStartDate(),
                    c.getMembership().calculateEndDate(),
                    extras,
                    estado
                });

                if ("Visitante".equals(c.getMembership().getType())) {
                    totalVisitantes++;
                } else {
                    totalMatriculas++;
                }
            }
        }

        tblMatricula.setModel(modelo);
        txtTotalMatriculas.setText("Total de matrículas: " + totalMatriculas);
        txtTotalVisitantes.setText("Total de visitantes: " + totalVisitantes);
    }

    @Override
    public void actualizarDatos() {
        cargarDatos();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jComboBox1 = new javax.swing.JComboBox<>();
        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblMatricula = new javax.swing.JTable();
        txtTotalMatriculas = new javax.swing.JTextField();
        txtTotalVisitantes = new javax.swing.JTextField();
        jLabel15 = new javax.swing.JLabel();

        jComboBox1.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        jPanel2.setBackground(new java.awt.Color(255, 255, 255));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Bookman Old Style", 3, 26)); // NOI18N
        jLabel1.setText(" LISTA  -  MATRICULAS");
        jPanel2.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 30, 340, -1));

        tblMatricula.setFont(new java.awt.Font("Segoe UI", 0, 9)); // NOI18N
        tblMatricula.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Nombre", "Apellido", "DNI", "Tlfn.", "T/Matricula", "F/Inicio", "F/Fin", "Estado"
            }
        ));
        jScrollPane1.setViewportView(tblMatricula);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 90, 440, 230));

        txtTotalMatriculas.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtTotalMatriculas.setText("Total de matriculas: ");
        jPanel2.add(txtTotalMatriculas, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 330, 190, 30));

        txtTotalVisitantes.setFont(new java.awt.Font("Segoe UI", 1, 14)); // NOI18N
        txtTotalVisitantes.setText("Total de visitantes: ");
        jPanel2.add(txtTotalVisitantes, new org.netbeans.lib.awtextra.AbsoluteConstraints(270, 330, 190, 30));

        jLabel15.setIcon(new javax.swing.ImageIcon(getClass().getResource("/FONDOS/ICONO.png"))); // NOI18N
        jPanel2.add(jLabel15, new org.netbeans.lib.awtextra.AbsoluteConstraints(400, 10, 69, 68));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 500, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, 383, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JComboBox<String> jComboBox1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel15;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tblMatricula;
    private javax.swing.JTextField txtTotalMatriculas;
    private javax.swing.JTextField txtTotalVisitantes;
    // End of variables declaration//GEN-END:variables
}
