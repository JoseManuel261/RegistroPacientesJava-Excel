/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com.proyectofinal;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;



public class RegistroPacientes extends javax.swing.JFrame {
//Introduce en las columnas cada dato llenado en los labels
    
    DefaultTableModel modelo=new DefaultTableModel();
    ArrayList<Pacientes> listaPacientes=new ArrayList<Pacientes>();
    public RegistroPacientes() {
        initComponents();
        this.setTitle("REGISTRO DE PACIENTES");
        this.setSize(800, 500);
        this.setLocationRelativeTo(null);
        modelo.addColumn("NOMBRE");
        modelo.addColumn("PROCEDIMIENTO");
        modelo.addColumn("DIA");
        modelo.addColumn("MES");
        modelo.addColumn("AÑO");
        refrescarTabla();
    }


 
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        procedimientotxt = new javax.swing.JLabel();
        cbodia = new javax.swing.JComboBox<>();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        cbomes = new javax.swing.JComboBox<>();
        txtNombrePaciente = new javax.swing.JTextField();
        nombretxt = new javax.swing.JLabel();
        diatxt = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblregistro = new javax.swing.JTable();
        añotxt = new javax.swing.JLabel();
        txtprocedimiento = new javax.swing.JTextField();
        cboano = new javax.swing.JTextField();
        mestxt = new javax.swing.JLabel();
        btnagregar = new javax.swing.JButton();
        btnclean = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setMinimumSize(new java.awt.Dimension(800, 500));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        procedimientotxt.setBackground(new java.awt.Color(208, 101, 204));
        procedimientotxt.setFont(new java.awt.Font("Roboto", 1, 13)); // NOI18N
        procedimientotxt.setText("Procedimiento:");
        jPanel2.add(procedimientotxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 50, 90, 30));

        cbodia.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        cbodia.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "01", "02", "03", "04", "05", "06", "07", "08", "09", "10", "11", "12", "13", "14", "15", "16", "17", "18", "19", "20", "21", "22", "23", "24", "25", "26", "27", "28", "29", "30", "31" }));
        cbodia.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cbodiaActionPerformed(evt);
            }
        });
        jPanel2.add(cbodia, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 90, 100, 30));

        jPanel1.setBackground(new java.awt.Color(208, 101, 204));

        jLabel1.setIcon(new javax.swing.ImageIcon(getClass().getResource("/com/imgs/logo_resized_310x270.png"))); // NOI18N
        jLabel1.setText("jLabel1");

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jLabel1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        jPanel2.add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 0, 310, 270));

        cbomes.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        cbomes.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Enero", "Febrero", "Marzo", "Abril", "Mayo", "Junio", "Julio", "Agosto", "Septiembre", "Octubre", "Noviembre", "Diciembre" }));
        jPanel2.add(cbomes, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 130, 100, 30));

        txtNombrePaciente.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        txtNombrePaciente.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtNombrePacienteActionPerformed(evt);
            }
        });
        jPanel2.add(txtNombrePaciente, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 10, 370, 30));

        nombretxt.setBackground(new java.awt.Color(208, 101, 204));
        nombretxt.setFont(new java.awt.Font("Roboto", 1, 13)); // NOI18N
        nombretxt.setText("Nombre:");
        jPanel2.add(nombretxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 70, 40));

        diatxt.setBackground(new java.awt.Color(208, 101, 204));
        diatxt.setFont(new java.awt.Font("Roboto", 1, 13)); // NOI18N
        diatxt.setText("Dia:");
        jPanel2.add(diatxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 90, 80, 30));

        tblregistro.setBackground(new java.awt.Color(208, 101, 204));
        tblregistro.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        tblregistro.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane1.setViewportView(tblregistro);

        jPanel2.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 270, 800, 230));

        añotxt.setBackground(new java.awt.Color(208, 101, 204));
        añotxt.setFont(new java.awt.Font("Roboto", 1, 13)); // NOI18N
        añotxt.setText("Año:");
        jPanel2.add(añotxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 170, 80, 30));

        txtprocedimiento.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        txtprocedimiento.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtprocedimientoActionPerformed(evt);
            }
        });
        jPanel2.add(txtprocedimiento, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 50, 370, 30));

        cboano.setFont(new java.awt.Font("Roboto", 0, 12)); // NOI18N
        cboano.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                cboanoActionPerformed(evt);
            }
        });
        jPanel2.add(cboano, new org.netbeans.lib.awtextra.AbsoluteConstraints(100, 170, 100, 30));

        mestxt.setBackground(new java.awt.Color(208, 101, 204));
        mestxt.setFont(new java.awt.Font("Roboto", 1, 13)); // NOI18N
        mestxt.setText("Mes:");
        jPanel2.add(mestxt, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 130, 80, 30));

        btnagregar.setBackground(new java.awt.Color(208, 101, 204));
        btnagregar.setFont(new java.awt.Font("Roboto Black", 0, 12)); // NOI18N
        btnagregar.setForeground(new java.awt.Color(255, 255, 255));
        btnagregar.setText("AGREGAR");
        btnagregar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnagregarActionPerformed(evt);
            }
        });
        jPanel2.add(btnagregar, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 130, 140, 30));

        btnclean.setBackground(new java.awt.Color(208, 101, 204));
        btnclean.setFont(new java.awt.Font("Roboto Black", 0, 12)); // NOI18N
        btnclean.setForeground(new java.awt.Color(255, 255, 255));
        btnclean.setText("ELIMINAR FILA");
        btnclean.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btncleanActionPerformed(evt);
            }
        });
        jPanel2.add(btnclean, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 170, 140, 30));

        jButton1.setBackground(new java.awt.Color(208, 101, 204));
        jButton1.setFont(new java.awt.Font("Roboto Black", 0, 12)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("EXCEL");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });
        jPanel2.add(jButton1, new org.netbeans.lib.awtextra.AbsoluteConstraints(310, 210, 140, 30));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    public void refrescarTabla(){
        
        //Borra todos los elementos del modelo
        
        while(modelo.getRowCount()>0){
        modelo.removeRow(0);
        } 
        //Guarda cualquier tipo de dato 
        for (Pacientes Pacientes : listaPacientes) {
        Object p[]=new Object[5];
        p[0]=Pacientes.getNombre();
        p[1]=Pacientes.getProcedimiento();
        p[2]=Pacientes.getDia();
        p[3]=Pacientes.getMes();
        p[4]=Pacientes.getAño();
        modelo.addRow(p);
        } 
        tblregistro.setModel(modelo);
    }
    
    private void btnagregarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnagregarActionPerformed
        try {
            
       //Hace funcional el botón de "Agregar" 
       Pacientes paciente=new Pacientes();
       paciente.setNombre(txtNombrePaciente.getText());
       paciente.setProcedimiento(txtprocedimiento.getText());
       paciente.setDia(Integer.parseInt(cbodia.getSelectedItem().toString()));
       paciente.setMes((cbomes.getSelectedItem().toString()));
       paciente.setAño(Integer.parseInt(cboano.getText()));
       listaPacientes.add(paciente);
       txtNombrePaciente.setText("");
       txtprocedimiento.setText("");
       cboano.setText("");
       refrescarTabla();
      } catch (Exception e) {
          JOptionPane.showMessageDialog(this,"ERROR AL AGREGAR PACIENTE");
        }  
    }//GEN-LAST:event_btnagregarActionPerformed

    private void cboanoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cboanoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cboanoActionPerformed

    private void txtNombrePacienteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtNombrePacienteActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtNombrePacienteActionPerformed

    private void txtprocedimientoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtprocedimientoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtprocedimientoActionPerformed

    private void cbodiaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_cbodiaActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_cbodiaActionPerformed

    private void btncleanActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btncleanActionPerformed
        modelo.removeRow(tblregistro.getSelectedRow());
    }//GEN-LAST:event_btncleanActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        try{
            Workbook wb = new XSSFWorkbook();
            Sheet sheet = wb.createSheet("Pacientes");
            Row rowCol = sheet.createRow(0);
            for(int i=0;i<tblregistro.getColumnCount();i++){
                Cell cell = rowCol.createCell(i);
                cell.setCellValue(tblregistro.getColumnName(i));
            }
            for(int j=0;j<tblregistro.getRowCount();j++) {
                Row row = sheet.createRow(j+1);
                for(int k=0;k<tblregistro.getColumnCount();k++){
                    Cell cell = row.createCell(k);
                    if(tblregistro.getValueAt(j, k) != null){
                       cell.setCellValue(tblregistro.getValueAt(j, k).toString());
                    }
                }
            }
            FileOutputStream out = new  FileOutputStream(new File("ejemplo.xlsx"));
            wb.write(out);
            wb.close();
            out.close();
            System.out.println("Archivo Creado");
        }catch(FileNotFoundException e){
            System.out.println(e);
        }catch(IOException io){
            System.out.println(io);
        }
        
       
    }//GEN-LAST:event_jButton1ActionPerformed
    
    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(RegistroPacientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(RegistroPacientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(RegistroPacientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(RegistroPacientes.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new RegistroPacientes().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JLabel añotxt;
    private javax.swing.JButton btnagregar;
    private javax.swing.JButton btnclean;
    private javax.swing.JTextField cboano;
    private javax.swing.JComboBox<String> cbodia;
    private javax.swing.JComboBox<String> cbomes;
    private javax.swing.JLabel diatxt;
    private javax.swing.JButton jButton1;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JLabel mestxt;
    private javax.swing.JLabel nombretxt;
    private javax.swing.JLabel procedimientotxt;
    private javax.swing.JTable tblregistro;
    private javax.swing.JTextField txtNombrePaciente;
    private javax.swing.JTextField txtprocedimiento;
    // End of variables declaration//GEN-END:variables
}
