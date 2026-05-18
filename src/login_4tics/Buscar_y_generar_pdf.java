/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package login_4tics;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Document;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;


import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import javax.swing.JFileChooser;
import javax.swing.JTable;
import javax.swing.filechooser.FileNameExtensionFilter;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
/**
 *
 * @author gnoe2
 */
public class Buscar_y_generar_pdf extends javax.swing.JFrame {

    /**
     * Creates new form Buscar_y_generar_pdf
     */
    public Buscar_y_generar_pdf() {
        initComponents();
        
              DefaultTableModel modelo = new DefaultTableModel();
        modelo.addColumn("ID");
        modelo.addColumn("Matricula");
        modelo.addColumn("Fecha");
        modelo.addColumn("Nombres");

        tablaAlumnos.setModel(modelo);
    }
    
  
        
        
    public void buscarEnTabla() {
    try {
        if (Txtbuscar.getText().isEmpty()) {
            JOptionPane.showMessageDialog(null, "Ingresa un ID");
            return;
        }

        conexion con = new conexion();
        Connection cn = con.conectar();

        PreparedStatement ps = cn.prepareStatement("SELECT * FROM alumnos WHERE id = ?");
        ps.setInt(1, Integer.parseInt(Txtbuscar.getText()));

        ResultSet rs = ps.executeQuery();

        DefaultTableModel modelo = (DefaultTableModel) tablaAlumnos.getModel();
        modelo.setRowCount(0);

        if (!rs.isBeforeFirst()) {
            JOptionPane.showMessageDialog(null, "No existe ese ID");
            return;
        }

        while (rs.next()) {
            Object[] fila = new Object[4];
            fila[0] = rs.getInt("id");
            fila[1] = rs.getString("matricula");
            fila[2] = rs.getString("fecha");
            fila[3] = rs.getString("nombres");

            modelo.addRow(fila);
        }

        rs.close();
        ps.close();
        cn.close();

    } catch (Exception e) {
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
    }
}
    
    public void generarExcel(int id) {

    try {

        // 1. CONEXIÓN
        conexion con = new conexion();
        Connection cn = con.conectar();

        PreparedStatement ps = cn.prepareStatement(
            "SELECT * FROM alumnos WHERE id = ?"
        );

        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (!rs.isBeforeFirst()) {
            JOptionPane.showMessageDialog(null, "No existe ese ID");
            return;
        }

        // 2. RUTA DEL ARCHIVO
        String ruta = "C:\\Users\\gnoe2\\OneDrive\\Documentos\\reportes noe\\reporte_excel.xls";

        // 3. CREAR LIBRO EXCEL
        Workbook libro = new HSSFWorkbook();

        // 4. CREAR HOJA
        Sheet hoja = libro.createSheet("Alumnos");

        // 5. CREAR FILA DE ENCABEZADOS
        Row filaEncabezado = hoja.createRow(0);

        filaEncabezado.createCell(0).setCellValue("ID");
        filaEncabezado.createCell(1).setCellValue("MATRICULA");
        filaEncabezado.createCell(2).setCellValue("FECHA");
        filaEncabezado.createCell(3).setCellValue("NOMBRES");

        // 6. INSERTAR DATOS
        int fila = 1;

        while (rs.next()) {

            Row filasDatos = hoja.createRow(fila);

            filasDatos.createCell(0).setCellValue(rs.getInt("id"));
            filasDatos.createCell(1).setCellValue(rs.getString("matricula"));
            filasDatos.createCell(2).setCellValue(rs.getString("fecha"));
            filasDatos.createCell(3).setCellValue(rs.getString("nombres"));

            fila++;
        }

        // 7. AJUSTAR TAMAÑO COLUMNAS
        hoja.autoSizeColumn(0);
        hoja.autoSizeColumn(1);
        hoja.autoSizeColumn(2);
        hoja.autoSizeColumn(3);

        // 8. GUARDAR ARCHIVO
        FileOutputStream archivo = new FileOutputStream(ruta);

        libro.write(archivo);

        archivo.close();
        libro.close();

        // 9. CERRAR CONEXIONES
        rs.close();
        ps.close();
        cn.close();

        JOptionPane.showMessageDialog(null,
                "Excel generado correctamente");

        // 10. ABRIR EXCEL
        Desktop.getDesktop().open(new File(ruta));

    } catch (Exception e) {

        e.printStackTrace();

        JOptionPane.showMessageDialog(null,
                "Error: " + e.getMessage());
    }
}
    public void generarPDF(int id) {
try {
        // 1 Conexión a la base de datos
        conexion con = new conexion();
        Connection cn = con.conectar();
     
        PreparedStatement ps = cn.prepareStatement("SELECT * FROM alumnos where id = ?");
        int idBuscado = Integer.parseInt(Txtbuscar.getText());
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        
      


        
        if (!rs.isBeforeFirst()) {
    JOptionPane.showMessageDialog(null, "No existe ese ID");
    return;
      }
        

        // 2 Crear archivo PDF
       String ruta = "C:\\Users\\gnoe2\\OneDrive\\Documentos\\reportes noe\\reportes_no.pdf";
        Document document = new Document();
        PdfWriter.getInstance(document, new FileOutputStream(ruta));
        document.open();

        // 3 Encabezado del documento
        /*
        Font fontTitulo → estás declarando una variable llamada fontTitulo de tipo fuente.
        new Font(...) → estás creando una nueva fuente.
        Font.FontFamily.HELVETICA → defines el tipo de letra (Helvetica).
        20 → tamaño de la letra (20 puntos, es grande, tipo título).
        Font.BOLD → estilo de la letra (negrita)
        */
     
        Font fontTitulo = new Font(Font.FontFamily.HELVETICA, 20, Font.BOLD);
        
        Paragraph titulo = new Paragraph("REPORTE DE USUARIOS B", fontTitulo);
        titulo.setAlignment(Paragraph.ALIGN_LEFT);
        fontTitulo.setColor(BaseColor.RED); 
        document.add(titulo);
        document.add(new Paragraph(" ")); // Espacio en blanco
        document.add(new Paragraph(" ")); // Otro espacio

        // 4 Crear tabla para los datos (4 columnas según tu tabla)
        PdfPTable table = new PdfPTable(4);
        table.setWidthPercentage(100); // Que ocupe el 100% del ancho
        
        
        PdfPCell cellId = new PdfPCell(new Paragraph("ID"));
cellId.setBackgroundColor(BaseColor.GRAY);

PdfPCell cellMatricula = new PdfPCell(new Paragraph("Matricula"));
cellMatricula.setBackgroundColor(BaseColor.GRAY);

PdfPCell cellFecha = new PdfPCell(new Paragraph("Fecha"));
cellFecha.setBackgroundColor(BaseColor.GRAY);

PdfPCell cellNombres = new PdfPCell(new Paragraph("Nombres"));
cellNombres.setBackgroundColor(BaseColor.GRAY);
// Agregar a la tabla
table.addCell(cellId);
table.addCell(cellMatricula);
table.addCell(cellFecha);
table.addCell(cellNombres);

        /* Agregar encabezados de columna
        
        table.addCell("ID");
        table.addCell("Matricla");
        table.addCell("Fecha");
        table.addCell("Nombres");
*/
        // 5 Llenar tabla con los datos del ResultSet
        while (rs.next()) {
           table.addCell(new Phrase(String.valueOf(rs.getInt("id"))));
            table.addCell(rs.getString("matricula"));
            table.addCell(rs.getString("fecha")); // 
            table.addCell(rs.getString("nombres"));
        }

        // 6 Agregar tabla al documento
        document.add(table);
        
        Font fontTexto = new Font(Font.FontFamily.HELVETICA, 12, Font.ITALIC, BaseColor.BLACK);
        Paragraph textoFinal = new Paragraph("Reporte generado automáticamente por el sistema"
                +"este otro mensaje"
               +"mensaje final hols mi nombre es noe garcia pedro me gusta la materia de programación"
                , fontTexto);
        textoFinal.setSpacingBefore(10); 

        document.add(textoFinal);
      
  try {
    Image logo = Image.getInstance(
        getClass().getResource("/imagenes/1.png").toString()
    );

    logo.scaleToFit(100, 100);
    logo.setAlignment(Image.ALIGN_CENTER);

    document.add(logo);

} catch (Exception e) {
    e.printStackTrace();
}

        // 7 Cerrar el documento y conexiones
        document.close();
        rs.close();
        ps.close();
        cn.close();
        
        JOptionPane.showMessageDialog(null, "PDF generado correctamente: " + ruta);
        
    } catch (Exception e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error al generar PDF: " + e.getMessage());
    }
}


    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jLabel1 = new javax.swing.JLabel();
        btnGenerar = new javax.swing.JButton();
        Txtbuscar = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        tablaAlumnos = new javax.swing.JTable();
        BtnBuscar = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText("Buscar");

        btnGenerar.setText("Generar");
        btnGenerar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnGenerarActionPerformed(evt);
            }
        });

        tablaAlumnos.setModel(new javax.swing.table.DefaultTableModel(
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
        jScrollPane1.setViewportView(tablaAlumnos);

        BtnBuscar.setText("Buscar");
        BtnBuscar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                BtnBuscarActionPerformed(evt);
            }
        });

        jButton1.setText("generar excel");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setText("Imprimir");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(49, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(14, 14, 14)
                        .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 83, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(28, 28, 28)
                        .addComponent(Txtbuscar, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(BtnBuscar))
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 375, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(41, 41, 41))
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addGap(31, 31, 31)
                .addComponent(jButton1)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton2)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnGenerar)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1)
                    .addComponent(Txtbuscar, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(BtnBuscar))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 275, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnGenerar)
                    .addComponent(jButton1)
                    .addComponent(jButton2))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btnGenerarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnGenerarActionPerformed
        // TODO add your handling code here:
        if (Txtbuscar.getText().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Ingresa un ID");
        return;
    }

    int id = Integer.parseInt(Txtbuscar.getText());
    generarPDF(id);
    }//GEN-LAST:event_btnGenerarActionPerformed

    private void BtnBuscarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_BtnBuscarActionPerformed
        // TODO add your handling code here:
        buscarEnTabla();
    }//GEN-LAST:event_BtnBuscarActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
                   if (Txtbuscar.getText().isEmpty()) {
        JOptionPane.showMessageDialog(null, "Ingresa un ID");
        return;
    }

    int id = Integer.parseInt(Txtbuscar.getText());
    generarExcel(id);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton2ActionPerformed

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
            java.util.logging.Logger.getLogger(Buscar_y_generar_pdf.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Buscar_y_generar_pdf.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Buscar_y_generar_pdf.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Buscar_y_generar_pdf.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Buscar_y_generar_pdf().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton BtnBuscar;
    private javax.swing.JTextField Txtbuscar;
    private javax.swing.JButton btnGenerar;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable tablaAlumnos;
    // End of variables declaration//GEN-END:variables
}
