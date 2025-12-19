// Al inicio de Ventana.java
package visual;

import decorador.*;
import modelos.*;  // Esta línea es crucial
import javax.swing.table.DefaultTableModel;

public class Ventana extends javax.swing.JFrame {

    private Producto productoActual;
    private DefaultTableModel modeloTabla;
    private double totalFactura = 0.0;
    private int filaTotal = -1; // Para rastrear dónde está la fila del TOTAL

    public Ventana() {
        initComponents();
        initTablaFactura();
    }

    private void initTablaFactura() {
        modeloTabla = (DefaultTableModel) jTable1.getModel();
        modeloTabla.setRowCount(0); // Limpiar tabla
        filaTotal = -1; // Resetear la posición del TOTAL
    }

    private void agregarFilaFactura(String producto, String adicional, double precio, double subtotal) {
        // Si ya existe una fila de TOTAL, la removemos temporalmente
        if (filaTotal != -1) {
            modeloTabla.removeRow(filaTotal);
            filaTotal = -1;
        }
        
        // Agregamos la nueva fila
        modeloTabla.addRow(new Object[]{producto, adicional, precio, subtotal});
        totalFactura += precio;
        
        // Siempre agregamos el TOTAL al final
        filaTotal = modeloTabla.getRowCount();
        modeloTabla.addRow(new Object[]{"TOTAL:", "", "", totalFactura});
    }

    private void actualizarTotal() {
        if (filaTotal != -1) {
            modeloTabla.setValueAt(totalFactura, filaTotal, 3);
        }
    }

    private void mostrarError(String mensaje) {
        javax.swing.JOptionPane.showMessageDialog(this, mensaje, "Error", javax.swing.JOptionPane.ERROR_MESSAGE);
    }

    private void limpiarSeleccion() {
        productoActual = null;
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        jTable1 = new javax.swing.JTable();
        jLabel7 = new javax.swing.JLabel();
        jButton1 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jButton5 = new javax.swing.JButton();
        jButton6 = new javax.swing.JButton();
        jButton7 = new javax.swing.JButton();
        jButton8 = new javax.swing.JButton();
        jButton9 = new javax.swing.JButton();
        jButton10 = new javax.swing.JButton();
        jButton11 = new javax.swing.JButton();
        jPanel12 = new javax.swing.JPanel();
        jLabel14 = new javax.swing.JLabel();
        base = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTable1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Producto", "Adicionales", "Precio", "Total"
            }
        ));
        jScrollPane1.setViewportView(jTable1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 60, 280, 420));
        getContentPane().add(jLabel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 70, -1, -1));

        jButton1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/icons8-cafe-50.png"))); // NOI18N
        jButton1.setText("CAFE 2.20$");
        jButton1.setBorder(null);
        jButton1.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton1.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 60, 130, 90));

        jButton3.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/icons8-ensalada-50.png"))); // NOI18N
        jButton3.setText("ENSALADA 3.00 $");
        jButton3.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton3.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton3, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 230, 130, 90));

        jButton2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/icons8-pizza-50.png"))); // NOI18N
        jButton2.setText("PIZZA 5.00$");
        jButton2.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton2.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton2, new org.netbeans.lib.awtextra.AbsoluteConstraints(300, 390, 130, 90));

        jButton4.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/sUGARRRR.png"))); // NOI18N
        jButton4.setText("AZUCAR 0.50$");
        jButton4.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton4.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton4, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 60, 110, 90));

        jButton5.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/crema.png"))); // NOI18N
        jButton5.setText("CREMA 1.20$");
        jButton5.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton5.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton5.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton5ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton5, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 60, 130, 90));
        jButton5.getAccessibleContext().setAccessibleName("\nRWERWER");

        jButton6.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/tomate.png"))); // NOI18N
        jButton6.setText("TOMATE 1.10$");
        jButton6.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton6.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton6.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton6ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton6, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 230, 110, 90));

        jButton7.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/vinagre.png"))); // NOI18N
        jButton7.setText("VINAGRETA 0.50$");
        jButton7.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton7.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton7.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton7ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton7, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 230, 130, 90));

        jButton8.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/pollo.png"))); // NOI18N
        jButton8.setText("POLLO 1.50$");
        jButton8.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton8.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton8.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton8ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton8, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 230, 130, 90));

        jButton9.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/queso.png"))); // NOI18N
        jButton9.setText("QUESO 1.00$");
        jButton9.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton9.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton9.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton9ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton9, new org.netbeans.lib.awtextra.AbsoluteConstraints(450, 390, 100, 90));

        jButton10.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/salami.png"))); // NOI18N
        jButton10.setText("SALAMI 3.00$");
        jButton10.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton10.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton10.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton10ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton10, new org.netbeans.lib.awtextra.AbsoluteConstraints(580, 390, 130, 90));

        jButton11.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/peperoni.png"))); // NOI18N
        jButton11.setText("PEPPERONI 1.10$");
        jButton11.setHorizontalTextPosition(javax.swing.SwingConstants.CENTER);
        jButton11.setVerticalTextPosition(javax.swing.SwingConstants.BOTTOM);
        jButton11.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton11ActionPerformed(evt);
            }
        });
        getContentPane().add(jButton11, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 390, 130, 90));

        jLabel14.setText("FACTURA");

        javax.swing.GroupLayout jPanel12Layout = new javax.swing.GroupLayout(jPanel12);
        jPanel12.setLayout(jPanel12Layout);
        jPanel12Layout.setHorizontalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addComponent(jLabel14)
                .addContainerGap(17, Short.MAX_VALUE))
        );
        jPanel12Layout.setVerticalGroup(
            jPanel12Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel12Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addComponent(jLabel14)
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        getContentPane().add(jPanel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 10, -1, 40));

        base.setIcon(new javax.swing.ImageIcon(getClass().getResource("/visual/fondo6.jpg"))); // NOI18N
        base.addAncestorListener(new javax.swing.event.AncestorListener() {
            public void ancestorAdded(javax.swing.event.AncestorEvent evt) {
                baseAncestorAdded(evt);
            }
            public void ancestorMoved(javax.swing.event.AncestorEvent evt) {
            }
            public void ancestorRemoved(javax.swing.event.AncestorEvent evt) {
            }
        });
        getContentPane().add(base, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 910, 500));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void baseAncestorAdded(javax.swing.event.AncestorEvent evt) {//GEN-FIRST:event_baseAncestorAdded

    }//GEN-LAST:event_baseAncestorAdded

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        productoActual = new Pizza();
        agregarFilaFactura(productoActual.getDescripcion(), "", productoActual.getPrecio(), productoActual.getPrecio());
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
        if (productoActual == null || !"CAFE".equals(productoActual.getTipo())) {
            mostrarError("NO puede seleccionar la opción adicional");
            return;
        }
        productoActual = new DecoradorAzucar(productoActual);
        agregarFilaFactura("", "azúcar", 0.50, productoActual.getPrecio());
    }//GEN-LAST:event_jButton4ActionPerformed

    private void jButton6ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton6ActionPerformed
        if (productoActual == null || !"ENSALADA".equals(productoActual.getTipo())) {
            mostrarError("NO puede seleccionar la opción adicional");
            return;
        }
        productoActual = new DecoradorTomate(productoActual);
        agregarFilaFactura("", "tomate", 1.10, productoActual.getPrecio());
    }//GEN-LAST:event_jButton6ActionPerformed

    private void jButton7ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton7ActionPerformed
        if (productoActual == null || !"ENSALADA".equals(productoActual.getTipo())) {
            mostrarError("NO puede seleccionar la opción adicional");
            return;
        }
        productoActual = new DecoradorVinagreta(productoActual);
        agregarFilaFactura("", "vinagreta", 0.50, productoActual.getPrecio());
    }//GEN-LAST:event_jButton7ActionPerformed

    private void jButton5ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton5ActionPerformed
        if (productoActual == null || !"CAFE".equals(productoActual.getTipo())) {
            mostrarError("NO puede seleccionar la opción adicional");
            return;
        }
        productoActual = new DecoradorCrema(productoActual);
        agregarFilaFactura("", "crema", 1.20, productoActual.getPrecio());
    }//GEN-LAST:event_jButton5ActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        productoActual = new Cafe();
        agregarFilaFactura(productoActual.getDescripcion(), "", productoActual.getPrecio(), productoActual.getPrecio());
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        productoActual = new Ensalada();
        agregarFilaFactura(productoActual.getDescripcion(), "", productoActual.getPrecio(), productoActual.getPrecio());
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton11ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton11ActionPerformed
        if (productoActual == null || !"PIZZA".equals(productoActual.getTipo())) {
            mostrarError("NO puede seleccionar la opción adicional");
            return;
        }
        productoActual = new DecoradorPepperoni(productoActual);
        agregarFilaFactura("", "pepperoni", 1.10, productoActual.getPrecio());
    }//GEN-LAST:event_jButton11ActionPerformed

    private void jButton10ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton10ActionPerformed
        if (productoActual == null || !"PIZZA".equals(productoActual.getTipo())) {
            mostrarError("NO puede seleccionar la opción adicional");
            return;
        }
        productoActual = new DecoradorSalami(productoActual);
        agregarFilaFactura("", "salami", 3.00, productoActual.getPrecio());
    }//GEN-LAST:event_jButton10ActionPerformed

    private void jButton9ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton9ActionPerformed
        if (productoActual == null || !"PIZZA".equals(productoActual.getTipo())) {
            mostrarError("NO puede seleccionar la opción adicional");
            return;
        }
        productoActual = new DecoradorQueso(productoActual);
        agregarFilaFactura("", "queso", 1.00, productoActual.getPrecio());
    }//GEN-LAST:event_jButton9ActionPerformed

    private void jButton8ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton8ActionPerformed
        if (productoActual == null || !"ENSALADA".equals(productoActual.getTipo())) {
            mostrarError("NO puede seleccionar la opción adicional");
            return;
        }
        productoActual = new DecoradorPollo(productoActual);
        agregarFilaFactura("", "pollo", 1.50, productoActual.getPrecio());
    }//GEN-LAST:event_jButton8ActionPerformed

    public static void main(String args[]) {

        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Ventana.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Ventana().setVisible(true);
            }
        });

    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel base;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton10;
    private javax.swing.JButton jButton11;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JButton jButton5;
    private javax.swing.JButton jButton6;
    private javax.swing.JButton jButton7;
    private javax.swing.JButton jButton8;
    private javax.swing.JButton jButton9;
    private javax.swing.JLabel jLabel14;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JPanel jPanel12;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable jTable1;
    // End of variables declaration//GEN-END:variables

}
