/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

import java.util.ArrayList;
import javax.swing.JOptionPane;
import modelo.Cliente;
import modelo.EstadoPaquete;
import modelo.Paquete;
import modelo.Vehiculo;

/**
 *
 * @author Ismael Sanabria <isanabria70484@ufide.ac.cr>
 */
public class DialogPaquete extends javax.swing.JDialog {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(DialogPaquete.class.getName());

    /**
     * Creates new form DialogPaquetes
     */
    public DialogPaquete(java.util.ArrayList<modelo.Cliente> clientesDisponibles, java.util.ArrayList<modelo.Vehiculo> vehiculosDisponibles) {
        initComponents();
        this.clientesDisponibles = clientesDisponibles;
        this.vehiculosDisponibles = vehiculosDisponibles;
    }

    private boolean aceptado;
    private Paquete resultado;
    private final ArrayList<Cliente> clientesDisponibles;
    private final ArrayList<Vehiculo> vehiculosDisponibles;
    
    
    public DialogPaquete(
            java.awt.Frame parent,
            ArrayList<Cliente> clientes,
            ArrayList<Vehiculo> vehiculos, 
            Paquete paqueteExistente) 
    {
        super(parent, true);
        
        this.clientesDisponibles = clientes;
        this.vehiculosDisponibles = vehiculos;
        initComponents();

        for (Cliente c : clientes) {
            cmbCliente.addItem(c.getNombre());
        }
        cmbVehiculo.addItem("Sin asignar");
        for (Vehiculo v : vehiculos) {
            cmbVehiculo.addItem(v.getPlaca() + " - " + v.getTipo() +
                    " (" + v.getCapacidad() + " kg)");
        }
        for (String estado : EstadoPaquete.TODOS) {
            cmbEstado.addItem(estado);
        }

        aceptado = false;
        resultado = null;

        if (paqueteExistente != null) {
            setTitle("Editar Paquete");
            txtCodigo.setText(paqueteExistente.getCodigo());
            txtCodigo.setEditable(false);
            cmbCliente.setSelectedItem(paqueteExistente.getNombreCliente());
            txtDestino.setText(paqueteExistente.getDestino());
            txtPeso.setText(String.valueOf(paqueteExistente.getPeso()));
            cmbEstado.setSelectedItem(paqueteExistente.getEstado());
            if (paqueteExistente.getVehiculoAsignado() != null) {
                Vehiculo v = paqueteExistente.getVehiculoAsignado();
                cmbVehiculo.setSelectedItem(v.getPlaca() + " - " + v.getTipo() 
                        + " (" + v.getCapacidad() + " kg)");
            }
        } else {
            setTitle("Registrar Paquete");
        }
    }

    public boolean isAceptado() {
        return aceptado;
    }

    public Paquete getResultado() {
        return resultado;
    }

    private Cliente buscarClientePorNombre(String nombre) {
        for (Cliente c : clientesDisponibles) {
            if (c.getNombre().equals(nombre)) {
                return c;
            }
        }
        return null;
    }

    private Vehiculo buscarVehiculoPorPlaca(String textoCombo) {
        if (textoCombo == null || textoCombo.equals("Sin asignar")) {
            return null;
        }
        String placa = textoCombo.split(" - ")[0].trim();
        for (Vehiculo v : vehiculosDisponibles) {
            if (v.getPlaca().equals(placa)) {
                return v;
            }
        }
        return null;
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lbTitulo = new javax.swing.JLabel();
        lbNombre1 = new javax.swing.JLabel();
        lbNombre2 = new javax.swing.JLabel();
        lbNombre3 = new javax.swing.JLabel();
        lbCodigo = new javax.swing.JLabel();
        lbNombre5 = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        txtDestino = new javax.swing.JTextField();
        txtPeso = new javax.swing.JTextField();
        cmbVehiculo = new javax.swing.JComboBox<>();
        cmbEstado = new javax.swing.JComboBox<>();
        cmbCliente = new javax.swing.JComboBox<>();
        lbNombre6 = new javax.swing.JLabel();
        btnAceptar = new javax.swing.JButton();
        btnCancelar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);

        lbTitulo.setFont(new java.awt.Font("Microsoft Tai Le", 1, 18)); // NOI18N
        lbTitulo.setText("Datos del Paquete");

        lbNombre1.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbNombre1.setText("Cliente:");

        lbNombre2.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbNombre2.setText("Estado:");

        lbNombre3.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbNombre3.setText("Peso (kg):");

        lbCodigo.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbCodigo.setText("Codigo:");

        lbNombre5.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbNombre5.setText("Vehiculo asignado:");

        txtCodigo.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N

        txtDestino.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N

        txtPeso.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N

        cmbVehiculo.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N

        cmbEstado.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N

        cmbCliente.setFont(new java.awt.Font("Microsoft Tai Le", 0, 12)); // NOI18N

        lbNombre6.setFont(new java.awt.Font("Microsoft Tai Le", 0, 14)); // NOI18N
        lbNombre6.setText("Destino:");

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
                .addGap(166, 166, 166)
                .addComponent(lbTitulo)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(81, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(lbCodigo)
                                    .addComponent(lbNombre1)
                                    .addComponent(lbNombre3)
                                    .addComponent(lbNombre6))
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(txtPeso, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtDestino, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(cmbCliente, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(txtCodigo, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lbNombre2)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lbNombre5)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(cmbVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, 235, javax.swing.GroupLayout.PREFERRED_SIZE)))
                        .addGap(70, 70, 70))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addComponent(btnAceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 103, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(19, 19, 19))))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(9, 9, 9)
                .addComponent(lbTitulo)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(36, 36, 36)
                        .addComponent(lbNombre1))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(lbCodigo)
                            .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbCliente, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addGap(16, 16, 16)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNombre6)
                    .addComponent(txtDestino, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(17, 17, 17)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNombre3)
                    .addComponent(txtPeso, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNombre2)
                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lbNombre5)
                    .addComponent(cmbVehiculo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 44, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnAceptar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnCancelar, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(30, 30, 30))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnAceptarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAceptarActionPerformed
        String codigo = txtCodigo.getText().trim();
        String destino = txtDestino.getText().trim();
        String nombreCliente = (String) cmbCliente.getSelectedItem();

        if (codigo.isEmpty() || destino.isEmpty() || nombreCliente == null) {
            JOptionPane.showMessageDialog(this, 
                    "Codigo, cliente y destino son obligatorios",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        double peso;
        try {
            peso = Double.parseDouble(txtPeso.getText().trim());
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "El peso debe ser un numero",
                    "Error de formato", JOptionPane.ERROR_MESSAGE);
            return;
        } finally {
            txtPeso.requestFocus();
        }

        Cliente cliente = buscarClientePorNombre(nombreCliente);
        Paquete paquete = new Paquete(codigo, cliente, destino, peso);
        paquete.setEstado((String) cmbEstado.getSelectedItem());

        Vehiculo vehiculo = buscarVehiculoPorPlaca((String) 
                cmbVehiculo.getSelectedItem());
        paquete.setVehiculoAsignado(vehiculo);

        resultado = paquete;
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
    private javax.swing.JComboBox<String> cmbCliente;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JComboBox<String> cmbVehiculo;
    private javax.swing.JLabel lbCodigo;
    private javax.swing.JLabel lbNombre1;
    private javax.swing.JLabel lbNombre2;
    private javax.swing.JLabel lbNombre3;
    private javax.swing.JLabel lbNombre5;
    private javax.swing.JLabel lbNombre6;
    private javax.swing.JLabel lbTitulo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextField txtDestino;
    private javax.swing.JTextField txtPeso;
    // End of variables declaration//GEN-END:variables
}
