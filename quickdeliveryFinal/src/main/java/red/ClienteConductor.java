/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package red;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;

import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;

import excepciones.ConexionPerdidaException;
import modelo.EstadoPaquete;

/**
 *
 * @author Katia
 */
public class ClienteConductor extends javax.swing.JFrame {

    private Socket socket;
    private DataInputStream entrada;
    private DataOutputStream salida;
    public ClienteConductor() {
        initComponents();

        for (String estado : EstadoPaquete.TODOS) {
            cmbEstado.addItem(estado);
        }

        conectar();
    }

    private void conectar() {
        try {
            socket = new Socket("localhost", 5000);
            entrada = new DataInputStream(socket.getInputStream());
            salida = new DataOutputStream(socket.getOutputStream());

            txtLog.append(entrada.readUTF() + "\n");

            Thread hiloEscucha = new Thread(new Runnable() {
                public void run() {
                    escucharServidor();
                }
            });
            hiloEscucha.start();

        } catch (IOException ex) {
            ConexionPerdidaException cpe = new ConexionPerdidaException(
                    "No se pudo conectar al servidor", ex);
            JOptionPane.showMessageDialog(this, cpe.getMessage() + ": " + ex.getMessage(),
                    "Error de conexion", JOptionPane.ERROR_MESSAGE);
        }
    }

    //corre en su propio hilo, leyendo lo que el servidor va enviando y mostrandolo en el log 
    private void escucharServidor() {
        try {
            boolean continuar = true;
            while (continuar) {
                final String mensaje = entrada.readUTF();


                if (mensaje.equals("FIN")) {
                    SwingUtilities.invokeLater(new Runnable() {
                    @Override
                    public void run(){
                        txtLog.append(" - Fin del listado - \n");
                    }
                });
                    continue;
                }

                SwingUtilities.invokeLater(new Runnable() {
                    public void run() {
                        txtLog.append(mensaje + "\n");
                        txtLog.setCaretPosition(txtLog.getDocument().getLength());
                    }
                });

                if (mensaje.startsWith("OK;Conexion finalizada")) {
                    continuar = false;
                }
            }
        } catch (IOException ex) {
            final ConexionPerdidaException cpe = new ConexionPerdidaException(
                    "Se perdio la conexion con el servidor", ex);
            SwingUtilities.invokeLater(new Runnable() {
                public void run() {
                    txtLog.append(cpe.getMessage() + "\n");
                }
            });
        }
    }
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        lblTitulo = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        txtLog = new javax.swing.JTextArea();
        lblCodigo = new javax.swing.JLabel();
        txtCodigo = new javax.swing.JTextField();
        lblEstado = new javax.swing.JLabel();
        cmbEstado = new javax.swing.JComboBox<>();
        btnActualizar = new javax.swing.JButton();
        btnListar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("Cliente Conductor - Quick Delivery S.A.");

        lblTitulo.setFont(new java.awt.Font("Consolas", 1, 16));
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Cliente Conductor");

        txtLog.setColumns(20);
        txtLog.setRows(8);
        txtLog.setEditable(false);
        jScrollPane1.setViewportView(txtLog);

        lblCodigo.setText("Codigo del paquete:");
        lblEstado.setText("Nuevo estado:");

        btnActualizar.setText("Actualizar Estado");
        btnActualizar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnActualizarActionPerformed(evt);
            }
        });

        btnListar.setText("Listar Paquetes");
        btnListar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnListarActionPerformed(evt);
            }
        });

        btnSalir.setText("Salir");
        btnSalir.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSalirActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(lblTitulo, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 460, Short.MAX_VALUE)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblCodigo)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lblEstado)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnActualizar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnListar)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSalir)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 180, Short.MAX_VALUE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblCodigo)
                    .addComponent(txtCodigo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblEstado)
                    .addComponent(cmbEstado, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnActualizar)
                    .addComponent(btnListar)
                    .addComponent(btnSalir))
                .addContainerGap())
        );

        pack();
    }// </editor-fold>

    private void btnActualizarActionPerformed(java.awt.event.ActionEvent evt) {
        String codigo = txtCodigo.getText().trim();
        String estado = (String) cmbEstado.getSelectedItem();

        if (codigo.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe indicar el codigo del paquete",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        try {
            salida.writeUTF("ACTUALIZAR;" + codigo + ";" + estado);
        } catch (IOException ex) {
            ConexionPerdidaException cpe = new ConexionPerdidaException(
                    "No se pudo enviar la actualizacion", ex);
            txtLog.append(cpe.getMessage() + ": " + ex.getMessage() + "\n");
        }
    }

    private void btnListarActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            salida.writeUTF("LISTAR");
        } catch (IOException ex) {
            ConexionPerdidaException cpe = new ConexionPerdidaException(
                    "No se pudo pedir el listado", ex);
            txtLog.append(cpe.getMessage() + ": " + ex.getMessage() + "\n");
        }
    }

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {
        try {
            salida.writeUTF("SALIR");
            socket.close();
        } catch (IOException ex) {
            //el socket falla
        }
        System.exit(0);
    }
    public static void main(String args[]) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new ClienteConductor().setVisible(true);
            }
        });
    }
    private javax.swing.JButton btnActualizar;
    private javax.swing.JButton btnListar;
    private javax.swing.JButton btnSalir;
    private javax.swing.JComboBox<String> cmbEstado;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel lblCodigo;
    private javax.swing.JLabel lblEstado;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JTextField txtCodigo;
    private javax.swing.JTextArea txtLog;
}
