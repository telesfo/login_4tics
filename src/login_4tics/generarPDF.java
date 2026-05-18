/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */


package login_4tics;

/**
 *
 * @author gnoe2
 */
//import conexion.conexion;

import com.itextpdf.text.BaseColor;
import java.sql.*;
import java.sql.ResultSet;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Font;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;

import java.io.FileOutputStream;
import com.itextpdf.text.Image;
import java.io.IOException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import javax.swing.JOptionPane;

public class generarPDF extends javax.swing.JFrame {

    /**
     * Creates new form generarPDF
     */
    public generarPDF() {
        initComponents();
    }
    public void generarPDF() {
try {
        // 1 Conexión a la base de datos
        conexion con = new conexion();
        Connection cn = con.conectar();
     
        PreparedStatement ps = cn.prepareStatement("SELECT * FROM alumnos");
        ResultSet rs = ps.executeQuery();

        // 2 Crear archivo PDF
       String ruta = "C:\\Users\\gnoe2\\OneDrive\\Documentos\\reportes noe\\reportesb.pdf";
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
        
        Paragraph titulo = new Paragraph("REPORTE DE USUARIOS act", fontTitulo);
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

        GENERAR = new javax.swing.JButton();
        jButton1 = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        GENERAR.setText("GENERAR PDF");
        GENERAR.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                GENERARActionPerformed(evt);
            }
        });

        jButton1.setText("Genera Excel");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(105, 105, 105)
                        .addComponent(GENERAR))
                    .addGroup(layout.createSequentialGroup()
                        .addGap(117, 117, 117)
                        .addComponent(jButton1)))
                .addContainerGap(185, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                .addContainerGap(108, Short.MAX_VALUE)
                .addComponent(jButton1)
                .addGap(65, 65, 65)
                .addComponent(GENERAR)
                .addGap(81, 81, 81))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void GENERARActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_GENERARActionPerformed
        // TODO add your handling code here:
                generarPDF();
    }//GEN-LAST:event_GENERARActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
  
    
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
            java.util.logging.Logger.getLogger(generarPDF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(generarPDF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(generarPDF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(generarPDF.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new generarPDF().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton GENERAR;
    private javax.swing.JButton jButton1;
    // End of variables declaration//GEN-END:variables
}
