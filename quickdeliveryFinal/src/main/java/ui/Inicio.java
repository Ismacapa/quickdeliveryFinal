/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

import excepciones.QuickDeliveryException;
import java.text.SimpleDateFormat;
import java.util.logging.Level;
import java.util.Date;
import javax.swing.JOptionPane;
import javax.swing.SwingUtilities;
import javax.swing.table.DefaultTableModel;
import modelo.Cliente;
import modelo.Incidencia;
import modelo.Paquete;
import modelo.Usuario;
import modelo.Vehiculo;
import red.ServidorListener;
import red.ServidorPaquetes;
import servicio.GestorClientes;
import servicio.GestorIncidencias;
import servicio.GestorPaquetes;
import servicio.GestorVehiculos;

/**
 *
 * @author Ismael Sanabria <isanabria70484@ufide.ac.cr>
 */
public class Inicio extends javax.swing.JFrame   implements ServidorListener {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(Inicio.class.getName());
    
    private static final int PUERTO_SERVIDOR = 5000;

    private final Usuario usuarioActual;
    private final GestorVehiculos gestorVehiculos;
    private final GestorClientes gestorClientes;
    private final GestorPaquetes gestorPaquetes;
    private final GestorIncidencias gestorIncidencias;
    private ServidorPaquetes servidorPaquetes;

    private DefaultTableModel modeloTabla;
    private String vistaActual;
    
    public Inicio(Usuario usuarioActual) {
        this.usuarioActual = usuarioActual;
        this.gestorVehiculos = new GestorVehiculos();
        this.gestorClientes = new GestorClientes();
        this.gestorPaquetes = new GestorPaquetes();
        this.gestorIncidencias = new GestorIncidencias();
        initComponents();

        modeloTabla = new DefaultTableModel(null, new String[]{}) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        tblDatos.setModel(modeloTabla);

        setTitle("Quick Delivery S.A. - Sesion: " + 
                usuarioActual.getNombreCompleto() + " (" + 
                usuarioActual.getRol() + ")");

        mostrarVehiculos();
        iniciarServidor();
    }

    /**
     * Punto unico para manejar cualquier error que no sea uno de negocio
     * esperado (QuickDeliveryException). Registra el detalle completo en
     * el log del sistema y le muestra al usuario un mensaje claro, sin
     * dejar que la excepcion se propague y cierre la aplicacion.
     */
    private void manejarErrorInesperado(Exception ex, String operacion) {
        logger.log(Level.SEVERE, "Error inesperado durante: " + operacion, ex);
        JOptionPane.showMessageDialog(this,
                "Ocurrio un error inesperado durante " + operacion + ".\n"
                + "Detalle: " + ex.getMessage(),
                "Error del sistema", JOptionPane.ERROR_MESSAGE);
    }

    private void iniciarServidor() {
        servidorPaquetes = new ServidorPaquetes(PUERTO_SERVIDOR, gestorPaquetes, this);
        Thread hiloServidor = new Thread(servidorPaquetes);
        hiloServidor.setDaemon(true);
        hiloServidor.start();
    }

    @Override
    public void onEvento(String mensaje) {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                String hora = new SimpleDateFormat("HH:mm:ss").format(new Date());
                txtBitacora.append("[" + hora + "] " + mensaje + "\n");
                txtBitacora.setCaretPosition(txtBitacora.getDocument().getLength());
            }
        });
    }

    @Override
    public void onPaqueteActualizado() {
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                if ("PAQUETES".equals(vistaActual)) {
                    mostrarPaquetes();
                }
            }
        });
    }

    private void mostrarVehiculos() {
        vistaActual = "VEHICULOS";
        lblTitulo.setText("Gestion de Vehiculos");
        String encabezado[] = {"Placa", "Tipo", "Modelo", "Capacidad (kg)", 
            "Estado", "Conductor"};
        modeloTabla.setDataVector(null, encabezado);
        for (Vehiculo v : gestorVehiculos.listarVehiculos()) {
            Object fila[] = {v.getPlaca(), v.getTipo(), v.getModelo(), 
                v.getCapacidad(), v.getEstado(), v.getConductorAsignado()};
            modeloTabla.addRow(fila);
        }
    }

    private void mostrarClientes() {
        vistaActual = "CLIENTES";
        lblTitulo.setText("Gestion de Clientes");
        String encabezado[] = {"Nombre", "Telefono", "Direccion"};
        modeloTabla.setDataVector(null, encabezado);
        for (Cliente c : gestorClientes.listarClientes()) {
            Object fila[] = {c.getNombre(), c.getTelefono(), c.getDireccion()};
            modeloTabla.addRow(fila);
        }
    }

    private void mostrarPaquetes() {
        vistaActual = "PAQUETES";
        lblTitulo.setText("Gestion de Paquetes");
        String encabezado[] = {"Codigo", "Cliente", "Destino", "Peso (kg)", 
            "Estado", "Vehiculo"};
        modeloTabla.setDataVector(null, encabezado);
        for (Paquete p : gestorPaquetes.listarPaquetes()) {
            Object fila[] = {p.getCodigo(), p.getNombreCliente(), 
                p.getDestino(), p.getPeso(), p.getEstado(), p.getPlacaVehiculo()};
            modeloTabla.addRow(fila);
        }
    }
    
    private void mostrarIncidencias() {
        vistaActual = "INCIDENCIAS";
        lblTitulo.setText("Gestion de Incidencias");
        String encabezado[] = {"Codigo", "Paquete", "Tipo", "Descripcion"};
        modeloTabla.setDataVector(null, encabezado);
        for (Incidencia i : gestorIncidencias.listarIncidencias()) {
            Object fila[] = {i.getCodigo(), i.getPaquete().getCodigo(), 
                i.getTipoIncidencia(), i.getDescripcion()};
            modeloTabla.addRow(fila);
        }
    }

    private void accionRegistrarVehiculo() {
        DialogVehiculo dialog = new DialogVehiculo(this, null);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        if (dialog.isAceptado()) {
            try {
                gestorVehiculos.registrarVehiculo(dialog.getResultado());
                JOptionPane.showMessageDialog(this, "Vehiculo registrado correctamente",
                        "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            } catch (QuickDeliveryException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Error al registrar", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                manejarErrorInesperado(ex, "el registro del vehiculo");
            } finally {
                mostrarVehiculos();
            }
        }
    }

    private void accionEditarVehiculo(String placa) {
        Vehiculo existente = gestorVehiculos.buscarVehiculo(placa);
        if (existente == null) {
            JOptionPane.showMessageDialog(this, "No existe un vehiculo con esa placa",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        DialogVehiculo dialog = new DialogVehiculo(this, existente);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        if (dialog.isAceptado()) {
            try {
                Vehiculo actualizado = dialog.getResultado();
                actualizado.setPlaca(placa);
                gestorVehiculos.editarVehiculo(actualizado);
            } catch (QuickDeliveryException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Error al editar", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                manejarErrorInesperado(ex, "la edicion del vehiculo");
            } finally {
                mostrarVehiculos();
            }
        }
    }

    private void accionEliminarVehiculo(String placa) {
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "Esta seguro que desea eliminar el vehiculo " + placa + "?",
                "Confirmar eliminacion", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            gestorVehiculos.eliminarVehiculo(placa);
        } catch (QuickDeliveryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error al eliminar", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            manejarErrorInesperado(ex, "la eliminacion del vehiculo");
        } finally {
            mostrarVehiculos();
        }
    }

    private void accionRegistrarCliente() {
        DialogCliente dialog = new DialogCliente(this, null);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
        
        if (dialog.isAceptado()) {
            try {
                gestorClientes.registrarCliente(dialog.getResultado());
                JOptionPane.showMessageDialog(this, "Cliente registrado correctamente",
                        "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            } catch (QuickDeliveryException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Error al registrar", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                manejarErrorInesperado(ex, "el registro del cliente");
            } finally {
                mostrarClientes();
            }
        }
    }

    private void accionEditarCliente(String nombre) {
        Cliente existente = gestorClientes.buscarCliente(nombre);
        if (existente == null) {
            JOptionPane.showMessageDialog(this, "No existe un cliente con ese nombre",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        DialogCliente dialog = new DialogCliente(this, existente);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        if (dialog.isAceptado()) {
            try {
                gestorClientes.editarCliente(nombre, dialog.getResultado());
            } catch (QuickDeliveryException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Error al editar", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                manejarErrorInesperado(ex, "la edicion del cliente");
            } finally {
                mostrarClientes();
            }
        }
    }

    private void accionEliminarCliente(String nombre) {
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "Esta seguro que desea eliminar al cliente " + nombre + "?",
                "Confirmar eliminacion", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            gestorClientes.eliminarCliente(nombre);
        } catch (QuickDeliveryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error al eliminar", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            manejarErrorInesperado(ex, "la eliminacion del cliente");
        } finally {
            mostrarClientes();
        }
    }

    private void accionRegistrarPaquete() {
        if (gestorClientes.listarClientes().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe existir al menos un cliente registrado",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DialogPaquete dialog = new DialogPaquete(this, gestorClientes.listarClientes(),
                gestorVehiculos.listarVehiculos(), null);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        if (dialog.isAceptado()) {
            try {
                gestorPaquetes.registrarPaquete(dialog.getResultado());
                JOptionPane.showMessageDialog(this, "Paquete registrado correctamente",
                        "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            } catch (QuickDeliveryException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Error al registrar", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                manejarErrorInesperado(ex, "el registro del paquete");
            } finally {
                mostrarPaquetes();
            }
        }
    }

    private void accionEditarPaquete(String codigo) {
        Paquete existente = gestorPaquetes.buscarPaquete(codigo);
        if (existente == null) {
            JOptionPane.showMessageDialog(this, "No existe un paquete con ese codigo",
                    "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        DialogPaquete dialog = new DialogPaquete(this, gestorClientes.listarClientes(),
                gestorVehiculos.listarVehiculos(), existente);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        if (dialog.isAceptado()) {
            try {
                Paquete actualizado = dialog.getResultado();
                actualizado.setCodigo(codigo);
                gestorPaquetes.editarPaquete(actualizado);
            } catch (QuickDeliveryException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Error al editar", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                manejarErrorInesperado(ex, "la edicion del paquete");
            } finally {
                mostrarPaquetes();
            }
        }
    }

    private void accionEliminarPaquete(String codigo) {
        int confirmacion = JOptionPane.showConfirmDialog(this,
                "Esta seguro que desea eliminar el paquete " + codigo + "?",
                "Confirmar eliminacion", JOptionPane.YES_NO_OPTION);
        if (confirmacion != JOptionPane.YES_OPTION) {
            return;
        }
        try {
            gestorPaquetes.eliminarPaquete(codigo);
        } catch (QuickDeliveryException ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(),
                    "Error al eliminar", JOptionPane.ERROR_MESSAGE);
        } catch (Exception ex) {
            manejarErrorInesperado(ex, "la eliminacion del paquete");
        } finally {
            mostrarPaquetes();
        }
    }

    private void accionEditarSeleccionado() {
        int fila = tblDatos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una fila de la tabla",
                    "Sin seleccion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String clave = String.valueOf(modeloTabla.getValueAt(fila, 0));
        switch (vistaActual) {
            case "VEHICULOS":
                accionEditarVehiculo(clave);
                break;
            case "CLIENTES":
                accionEditarCliente(clave);
                break;
            case "PAQUETES":
                accionEditarPaquete(clave);
                break;
            default:
                break;
        }
    }

    private void accionEliminarSeleccionado() {
        int fila = tblDatos.getSelectedRow();
        if (fila == -1) {
            JOptionPane.showMessageDialog(this, "Debe seleccionar una fila de la tabla",
                    "Sin seleccion", JOptionPane.WARNING_MESSAGE);
            return;
        }
        String clave = String.valueOf(modeloTabla.getValueAt(fila, 0));
        switch (vistaActual) {
            case "VEHICULOS":
                accionEliminarVehiculo(clave);
                break;
            case "CLIENTES":
                accionEliminarCliente(clave);
                break;
            case "PAQUETES":
                accionEliminarPaquete(clave);
                break;
            default:
                break;
        }
    }
    
    private void accionRegistrarIncidencia() {
        if (gestorPaquetes.listarPaquetes().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Debe existir al menos un paquete registrado",
                    "Datos incompletos", JOptionPane.WARNING_MESSAGE);
            return;
        }

        DialogRegistrarIncidencia dialog = new DialogRegistrarIncidencia(this, gestorPaquetes, gestorIncidencias);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);

        if (dialog.isAceptado()) {
            try {
                gestorIncidencias.registrarIncidencia(dialog.getResultado());
                JOptionPane.showMessageDialog(this, "Incidencia registrada correctamente",
                        "Registro exitoso", JOptionPane.INFORMATION_MESSAGE);
            } catch (QuickDeliveryException ex) {
                JOptionPane.showMessageDialog(this, ex.getMessage(),
                        "Error al registrar", JOptionPane.ERROR_MESSAGE);
            } catch (Exception ex) {
                manejarErrorInesperado(ex, "el registro de la incidencia");
            } finally {
                mostrarIncidencias();
            }
        }
    }

    private void accionSalir() {
        if (servidorPaquetes != null) {
            servidorPaquetes.detener();
        }
        System.exit(0);
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jFrame1 = new javax.swing.JFrame();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblDatos = new javax.swing.JTable();
        lblTitulo = new javax.swing.JLabel();
        btnCliente = new javax.swing.JButton();
        btnPaquete = new javax.swing.JButton();
        btnVehiculo2 = new javax.swing.JButton();
        btnEditar = new javax.swing.JButton();
        btnEliminar = new javax.swing.JButton();
        btnSalir = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtBitacora = new javax.swing.JTextArea();
        lbDescripcion = new javax.swing.JLabel();
        btnIncidencia = new javax.swing.JButton();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenuItem1 = new javax.swing.JMenuItem();
        jMenu2 = new javax.swing.JMenu();
        mitRegistrarVehiculo = new javax.swing.JMenuItem();
        mitListarVehiculos = new javax.swing.JMenuItem();
        jMenu3 = new javax.swing.JMenu();
        mitRegistrarCliente = new javax.swing.JMenuItem();
        mitListarClientes = new javax.swing.JMenuItem();
        jMenu4 = new javax.swing.JMenu();
        mitRegistrarPaquete = new javax.swing.JMenuItem();
        mitListarPaquetes = new javax.swing.JMenuItem();

        javax.swing.GroupLayout jFrame1Layout = new javax.swing.GroupLayout(jFrame1.getContentPane());
        jFrame1.getContentPane().setLayout(jFrame1Layout);
        jFrame1Layout.setHorizontalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        jFrame1Layout.setVerticalGroup(
            jFrame1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        tblDatos.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Placa", "Tipo", "Modelo", "Capacidad (kg)", "Estado", "Conductor"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Integer.class, java.lang.String.class, java.lang.String.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jScrollPane1.setViewportView(tblDatos);

        lblTitulo.setFont(new java.awt.Font("Segoe UI Historic", 1, 18)); // NOI18N
        lblTitulo.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        lblTitulo.setText("Gestion de Vehiculos");

        btnCliente.setText("Registrar Cliente");
        btnCliente.addActionListener(this::btnClienteActionPerformed);

        btnPaquete.setText("Registrar Paquete");
        btnPaquete.addActionListener(this::btnPaqueteActionPerformed);

        btnVehiculo2.setText("Registrar Vehiculo");
        btnVehiculo2.addActionListener(this::btnVehiculo2ActionPerformed);

        btnEditar.setText("Editar");
        btnEditar.addActionListener(this::btnEditarActionPerformed);

        btnEliminar.setText("Eliminar");
        btnEliminar.addActionListener(this::btnEliminarActionPerformed);

        btnSalir.setText("Salir");
        btnSalir.addActionListener(this::btnSalirActionPerformed);

        txtBitacora.setColumns(20);
        txtBitacora.setRows(5);
        jScrollPane2.setViewportView(txtBitacora);

        lbDescripcion.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lbDescripcion.setText("Bitacora del servidor (conexiones y actualizaciones de los conductores)");

        btnIncidencia.setText("Registrar Incidencia");
        btnIncidencia.addActionListener(this::btnIncidenciaActionPerformed);

        jMenu1.setText("Archivo");

        jMenuItem1.setText("Salir");
        jMenuItem1.addActionListener(this::jMenuItem1ActionPerformed);
        jMenu1.add(jMenuItem1);

        jMenuBar1.add(jMenu1);

        jMenu2.setText("Vehiculos");

        mitRegistrarVehiculo.setText("Registrar");
        mitRegistrarVehiculo.addActionListener(this::mitRegistrarVehiculoActionPerformed);
        jMenu2.add(mitRegistrarVehiculo);

        mitListarVehiculos.setText("Listar");
        mitListarVehiculos.addActionListener(this::mitListarVehiculosActionPerformed);
        jMenu2.add(mitListarVehiculos);

        jMenuBar1.add(jMenu2);

        jMenu3.setText("Clientes");

        mitRegistrarCliente.setText("Registrar");
        mitRegistrarCliente.addActionListener(this::mitRegistrarClienteActionPerformed);
        jMenu3.add(mitRegistrarCliente);

        mitListarClientes.setText("Listar");
        mitListarClientes.addActionListener(this::mitListarClientesActionPerformed);
        jMenu3.add(mitListarClientes);

        jMenuBar1.add(jMenu3);

        jMenu4.setText("Paquetes");

        mitRegistrarPaquete.setText("Registrar");
        mitRegistrarPaquete.addActionListener(this::mitRegistrarPaqueteActionPerformed);
        jMenu4.add(mitRegistrarPaquete);

        mitListarPaquetes.setText("Listar");
        mitListarPaquetes.addActionListener(this::mitListarPaquetesActionPerformed);
        jMenu4.add(mitListarPaquetes);

        jMenuBar1.add(jMenu4);

        setJMenuBar(jMenuBar1);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(lblTitulo, javax.swing.GroupLayout.PREFERRED_SIZE, 361, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(343, 343, 343))
            .addComponent(jScrollPane2)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jScrollPane1)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(lbDescripcion, javax.swing.GroupLayout.PREFERRED_SIZE, 450, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(0, 0, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(btnVehiculo2, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnCliente, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnPaquete, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnIncidencia, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnEditar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnEliminar, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(btnSalir, javax.swing.GroupLayout.PREFERRED_SIZE, 145, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(12, 12, 12)
                .addComponent(lblTitulo)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 254, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCliente)
                    .addComponent(btnPaquete)
                    .addComponent(btnVehiculo2)
                    .addComponent(btnEditar)
                    .addComponent(btnEliminar)
                    .addComponent(btnSalir)
                    .addComponent(btnIncidencia))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 29, Short.MAX_VALUE)
                .addComponent(lbDescripcion)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 118, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnVehiculo2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnVehiculo2ActionPerformed
        accionRegistrarVehiculo();
    }//GEN-LAST:event_btnVehiculo2ActionPerformed

    private void btnClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnClienteActionPerformed
        accionRegistrarCliente();
    }//GEN-LAST:event_btnClienteActionPerformed

    private void btnPaqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnPaqueteActionPerformed
        accionRegistrarPaquete();
    }//GEN-LAST:event_btnPaqueteActionPerformed

    private void btnEditarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEditarActionPerformed
       accionEditarSeleccionado();
    }//GEN-LAST:event_btnEditarActionPerformed

    private void btnEliminarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnEliminarActionPerformed
        accionEliminarSeleccionado();
    }//GEN-LAST:event_btnEliminarActionPerformed

    private void btnSalirActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSalirActionPerformed
        accionSalir();
    }//GEN-LAST:event_btnSalirActionPerformed

    private void jMenuItem1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem1ActionPerformed
        accionSalir();
    }//GEN-LAST:event_jMenuItem1ActionPerformed

    private void mitRegistrarVehiculoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mitRegistrarVehiculoActionPerformed
        accionRegistrarVehiculo();
    }//GEN-LAST:event_mitRegistrarVehiculoActionPerformed

    private void mitListarVehiculosActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mitListarVehiculosActionPerformed
        mostrarVehiculos();
    }//GEN-LAST:event_mitListarVehiculosActionPerformed

    private void mitRegistrarClienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mitRegistrarClienteActionPerformed
        accionRegistrarCliente();
    }//GEN-LAST:event_mitRegistrarClienteActionPerformed

    private void mitListarClientesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mitListarClientesActionPerformed
        mostrarClientes();
    }//GEN-LAST:event_mitListarClientesActionPerformed

    private void mitRegistrarPaqueteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mitRegistrarPaqueteActionPerformed
        accionRegistrarPaquete();
    }//GEN-LAST:event_mitRegistrarPaqueteActionPerformed

    private void mitListarPaquetesActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_mitListarPaquetesActionPerformed
        mostrarPaquetes();
    }//GEN-LAST:event_mitListarPaquetesActionPerformed

    private void btnIncidenciaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnIncidenciaActionPerformed
        accionRegistrarIncidencia();
    }//GEN-LAST:event_btnIncidenciaActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnCliente;
    private javax.swing.JButton btnEditar;
    private javax.swing.JButton btnEliminar;
    private javax.swing.JButton btnIncidencia;
    private javax.swing.JButton btnPaquete;
    private javax.swing.JButton btnSalir;
    private javax.swing.JButton btnVehiculo2;
    private javax.swing.JFrame jFrame1;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenu jMenu3;
    private javax.swing.JMenu jMenu4;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JMenuItem jMenuItem1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lbDescripcion;
    private javax.swing.JLabel lblTitulo;
    private javax.swing.JMenuItem mitListarClientes;
    private javax.swing.JMenuItem mitListarPaquetes;
    private javax.swing.JMenuItem mitListarVehiculos;
    private javax.swing.JMenuItem mitRegistrarCliente;
    private javax.swing.JMenuItem mitRegistrarPaquete;
    private javax.swing.JMenuItem mitRegistrarVehiculo;
    private javax.swing.JTable tblDatos;
    private javax.swing.JTextArea txtBitacora;
    // End of variables declaration//GEN-END:variables
}
