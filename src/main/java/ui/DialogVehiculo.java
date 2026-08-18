/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

import javax.swing.JOptionPane;
import modelo.AutomovilCombustion;
import modelo.AutomovilElectrico;
import modelo.EstadoVehiculo;
import modelo.Motocicleta;
import modelo.Vehiculo;

/**
 *
 * @author Ismael Sanabria <isanabria70484@ufide.ac.cr>
 */
public class DialogVehiculo extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogVehiculo.class.getName());
    
    private boolean aceptado;
    private Vehiculo resultado;
    
    public DialogVehiculo(java.awt.Frame parent, Vehiculo vehiculoExistente) {
        super(parent, true);
        
        initComponents();

        cmbTipo.addItem("Motocicleta");
        cmbTipo.addItem("Automovil Combustion");
        cmbTipo.addItem("Automovil Electrico");
        
        
        for (String estado : EstadoVehiculo.TODOS) {
            cmbEstado.addItem(estado);
        }

        aceptado = false;
        resultado = null;

        if (vehiculoExistente != null) {
            setTitle("Editar Vehiculo");
            txtPlaca.setText(vehiculoExistente.getPlaca());
            txtPlaca.setEditable(false);
            cmbTipo.setSelectedItem(vehiculoExistente.getTipo());
            cmbTipo.setEnabled(false);
            txtModelo.setText(vehiculoExistente.getModelo());
            txtCapacidad.setText(String.valueOf(vehiculoExistente.getCapacidad()));
            cmbEstado.setSelectedItem(vehiculoExistente.getEstado());
        } else {
            setTitle("Registrar Vehiculo");
        }
    }

    public boolean isAceptado() {
        return aceptado;
    }

    public Vehiculo getResultado() {
        return resultado;
    }

    private Vehiculo crearVehiculoSegunTipo(String tipo, String placa, 
            String modelo, double capacidad) {
        switch (tipo) {
            case "Motocicleta":
                return new Motocicleta(placa, modelo, capacidad, "");
            case "Automovil Combustion":
                return new AutomovilCombustion(placa, modelo, capacidad, "");
            case "Automovil Electrico":
                return new AutomovilElectrico(placa, modelo, capacidad, "");
            default:
                return null;
        }
    }
    
    /**
     * Creates new form DialogVehiculos
     */
    public DialogVehiculo() {
        initComponents();
    }

    
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbPlaca = new javax.swing.JLabel();
        lbPlaca1 = new javax.swing.JLabel();
        lbPlaca2 = new javax.swing.JLabel();
        lbPlaca3 = new javax.swing.JLabel();
        lbPlaca4 = new javax.swing.JLabel();
        txtPlaca = new javax.swing.JTextField();
        txtModelo = new javax.swing.JTextField();
        txtCapacidad = new javax.swing.JTextField();
        cmbTipo = new javax.swing.JComboBox<>();
        cmbEstado = new javax.swing.JComboBox<>();
        lbTitulo = new javax.swing.JLabel();
        btnAceptar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lbPlaca.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbPlaca.setText("Placa:");

        lbPlaca1.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbPlaca1.setText("Tipo:");

        lbPlaca2.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbPlaca2.setText("Modelo:");

        lbPlaca3.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbPlaca3.setText("Capacidad (kg):");

        lbPlaca4.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbPlaca4.setText("Estado:");

        cmbTipo.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N
        cmbTipo.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Motocicleta", "Automovil de Combustion", "Automovil Eléctrico" }));

        cmbEstado.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N
        cmbEstado.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Motocicleta", "Automovil de Combustion", "Automovil Eléctrico" }));

        lbTitulo.setFont(new java.awt.Font("Microsoft Tai Le", 1, 18)); // NOI18N
        lbTitulo.setText("Datos del Vehiculo");

        btnAceptar.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N
        btnAceptar.setText("Aceptar");
        btnAceptar.addActionListener(this::btnAceptarActionPerformed);

        btnCancelar.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N
        btnCancelar.setText("Cancelar");
        btnCancelar.addActionListener(this::btnCancelarActionPerformed);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(28, 28, 28)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(lbPlaca3)
                            .addComponent(lbPlaca2)
                            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                .addComponent(lbPlaca, javax.swing.GroupLayout.Alignment.TRAILING)
                                .addComponent(lbPlaca1))
                            .addComponent(lbPlaca4))
                        .addGap(33, 33, 33)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                            .addComponent(txtCapacidad, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                            .addComponent(txtModelo, javax.swing.GroupLayout.DEFAULT_SIZE, 240, Short.MAX_VALUE)
                            .addComponent(txtPlaca, javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(cmbTipo, 0, 240, Short.MAX_VALUE)
                            .addComponent(cmbEstado, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(178, 178, 178)
                        .addComponent(lbTitulo)))
                .addContainerGap(127, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(0, 0, Short.MAX_VALUE)
                .addComponent(btnAceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 91, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(26, 26, 26))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(lbTitulo)
                .addGap(30, 30, 30)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbPlaca)
                    .addComponent(txtPlaca, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbPlaca1)
                    .addComponent(cmbTipo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbPlaca2)
                    .addComponent(txtModelo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbPlaca3)
                    .addComponent(txtCapacidad, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbPlaca4)
                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAceptar)
                    .addComponent(btnCancelar))
                .addGap(32, 32, 32))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAceptarActionPerformed
        String placa = txtPlaca.getText().trim();
        String modelo = txtModelo.getText().trim();
        String tipo = (String) cmbTipo.getSelectedItem();

        if (placa.isEmpty() || modelo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Placa y modelo son obligatorios",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double capacidad;
        try {
            capacidad = Double.parseDouble(txtCapacidad.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "La capacidad debe ser un numero",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
            return;
        } finally {
            txtCapacidad.requestFocus();
        }

        Vehiculo vehiculo = crearVehiculoSegunTipo(tipo, placa, modelo, capacidad);
        vehiculo.setEstado((String) cmbEstado.getSelectedItem());

        resultado = vehiculo;
        aceptado = true;
        dispose();
    }//GEN-LAST:event_btnAceptarActionPerformed

    private void btnCancelarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCancelarActionPerformed
        aceptado = false;
        dispose();
    }//GEN-LAST:event_btnCancelarActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAceptar;
    private javax.swing.JButton btnCancelar;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JComboBox<String> cmbTipo;
    private javax.swing.JLabel lbPlaca;
    private javax.swing.JLabel lbPlaca1;
    private javax.swing.JLabel lbPlaca2;
    private javax.swing.JLabel lbPlaca3;
    private javax.swing.JLabel lbPlaca4;
    private javax.swing.JLabel lbTitulo;
    private javax.swing.JTextField txtCapacidad;
    private javax.swing.JTextField txtModelo;
    private javax.swing.JTextField txtPlaca;
    // End of variables declaration//GEN-END:variables
}
