/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package vista;

import java.awt.event.ActionListener;

public class GUI_Lectura2 extends javax.swing.JFrame {

    public GUI_Lectura2() {

        initComponents();

        setResizable(false);

        // Configuración de la lectura
        jScrollPane1.setBorder(null);
        jScrollPane1.setOpaque(false);
        jScrollPane1.getViewport().setOpaque(false);

        jTextArea1.setEditable(false);
        jTextArea1.setLineWrap(true);
        jTextArea1.setWrapStyleWord(true);
        jTextArea1.setOpaque(false);

        jTextArea1.setForeground(java.awt.Color.WHITE);
        jTextArea1.setFont(new java.awt.Font("Arial", 0, 18));

        // Configuración de las preguntas
        jPanelPreguntas.setOpaque(false);
        jPanelPreguntas.setVisible(false);

        jScrollPanePregunta.setBorder(null);
        jScrollPanePregunta.setOpaque(false);
        jScrollPanePregunta.getViewport().setOpaque(false);

        jTextAreaPregunta.setEditable(false);
        jTextAreaPregunta.setLineWrap(true);
        jTextAreaPregunta.setWrapStyleWord(true);
        jTextAreaPregunta.setOpaque(false);

        jTextAreaPregunta.setForeground(java.awt.Color.WHITE);
        jTextAreaPregunta.setFont(new java.awt.Font("Arial", 1, 18));

        jScrollPanePregunta.setHorizontalScrollBarPolicy(
                javax.swing.JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        jScrollPanePregunta.setVerticalScrollBarPolicy(
                javax.swing.JScrollPane.VERTICAL_SCROLLBAR_NEVER);

        lbl_Retroalimentacion.setFont(
                new java.awt.Font("Arial", 1, 14));

        lbl_Retroalimentacion.setHorizontalAlignment(
                javax.swing.SwingConstants.CENTER);

        lbl_Retroalimentacion.setForeground(
                java.awt.Color.WHITE);

        lbl_Retroalimentacion.setVisible(false);

        // Título
        jLabel1.setText("Alertas y evacuación");

        jLabel1.setHorizontalAlignment(
                javax.swing.SwingConstants.CENTER);

    }

// CONECTAR BOTONES
    public void addButtonListener(ActionListener listener) {

        btnSiguiente.setActionCommand("SIGUIENTE");
        btnAnterior.setActionCommand("ANTERIOR");

        btn_Verdadero.setActionCommand("VERDADERO");
        btn_Falso.setActionCommand("FALSO");
        btnMenuLectura2.setActionCommand("MENU");
        
        btnMenuLectura2.addActionListener(listener);
        btnSiguiente.addActionListener(listener);
        btnAnterior.addActionListener(listener);

        btn_Verdadero.addActionListener(listener);
        btn_Falso.addActionListener(listener);

    }

// MOSTRAR LECTURA
    public void mostrarPagina(String contenido) {

        lbl_Pagina2.setText("Página 2");

        jTextArea1.setText(contenido);
        jTextArea1.setCaretPosition(0);

        jScrollPane1.setVisible(true);
        jPanelPreguntas.setVisible(false);

        lbl_Retroalimentacion.setVisible(false);

        btnAnterior.setEnabled(false);
        btnSiguiente.setEnabled(true);

        btnSiguiente.setText("Preguntas");

        revalidate();
        repaint();

    }

// MOSTRAR PREGUNTA
    public void mostrarPregunta(int numero, String enunciado,
            String opcion1, String opcion2) {

        lbl_Pagina2.setText("Pregunta " + numero);

        jScrollPane1.setVisible(false);
        jPanelPreguntas.setVisible(true);

        jTextAreaPregunta.setText(enunciado);
        jTextAreaPregunta.setCaretPosition(0);

        btn_Verdadero.setText(opcion1);
        btn_Falso.setText(opcion2);

        btn_Verdadero.setEnabled(true);
        btn_Falso.setEnabled(true);

        marcarRespuesta(0);

        lbl_Retroalimentacion.setVisible(false);

        btnAnterior.setEnabled(true);
        btnSiguiente.setEnabled(true);

        btnSiguiente.setText("Siguiente");

        revalidate();
        repaint();

    }

// MARCAR RESPUESTA
    public void marcarRespuesta(int opcion) {

        btn_Verdadero.setBorder(
                javax.swing.BorderFactory.createLineBorder(
                        new java.awt.Color(15, 40, 75), 4));

        btn_Falso.setBorder(
                javax.swing.BorderFactory.createLineBorder(
                        new java.awt.Color(15, 40, 75), 4));

        btn_Verdadero.setBorderPainted(true);
        btn_Falso.setBorderPainted(true);

        if (opcion == 1) {

            btn_Verdadero.setBorder(
                    javax.swing.BorderFactory.createLineBorder(
                            java.awt.Color.YELLOW, 4));

        }

        if (opcion == 2) {

            btn_Falso.setBorder(
                    javax.swing.BorderFactory.createLineBorder(
                            java.awt.Color.YELLOW, 4));

        }

        lbl_Retroalimentacion.setVisible(false);

    }

// MOSTRAR RETROALIMENTACIÓN
    public void mostrarRetroalimentacion(boolean correcta, String mensaje) {

        if (correcta) {

            lbl_Retroalimentacion.setForeground(
                    java.awt.Color.GREEN);

            lbl_Retroalimentacion.setText(
                    "¡Correcto! " + mensaje);

        } else {

            lbl_Retroalimentacion.setForeground(
                    java.awt.Color.RED);

            lbl_Retroalimentacion.setText(
                    "¡Incorrecto! " + mensaje);

        }

        lbl_Retroalimentacion.setVisible(true);

        btn_Verdadero.setEnabled(false);
        btn_Falso.setEnabled(false);

    }

// MOSTRAR AVISO
    public void mostrarAviso(String mensaje) {

        lbl_Retroalimentacion.setForeground(
                java.awt.Color.YELLOW);

        lbl_Retroalimentacion.setText(mensaje);

        lbl_Retroalimentacion.setVisible(true);

    }

// HABILITAR BOTONES
    public void habilitarBotones(boolean anterior, boolean siguiente) {

        btnAnterior.setEnabled(anterior);
        btnSiguiente.setEnabled(siguiente);

    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelPreguntas = new javax.swing.JPanel();
        jScrollPanePregunta = new javax.swing.JScrollPane();
        jTextAreaPregunta = new javax.swing.JTextArea();
        btn_Verdadero = new javax.swing.JButton();
        btn_Falso = new javax.swing.JButton();
        lbl_Retroalimentacion = new javax.swing.JLabel();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTextArea1 = new javax.swing.JTextArea();
        lbl_LogoPagina2 = new javax.swing.JLabel();
        lbl_Pagina2 = new javax.swing.JLabel();
        btnSiguiente = new javax.swing.JButton();
        btnAnterior = new javax.swing.JButton();
        btnMenuLectura2 = new javax.swing.JButton();
        lbl_FondoPagina2 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        getContentPane().setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanelPreguntas.setOpaque(false);
        jPanelPreguntas.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jTextAreaPregunta.setColumns(20);
        jTextAreaPregunta.setRows(5);
        jScrollPanePregunta.setViewportView(jTextAreaPregunta);

        jPanelPreguntas.add(jScrollPanePregunta, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 10, 830, 70));

        btn_Verdadero.setBackground(new java.awt.Color(0, 255, 0));
        btn_Verdadero.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btn_Verdadero.setText("VERDADERO");
        btn_Verdadero.setPreferredSize(new java.awt.Dimension(250, 250));
        btn_Verdadero.addActionListener(this::btn_VerdaderoActionPerformed);
        jPanelPreguntas.add(btn_Verdadero, new org.netbeans.lib.awtextra.AbsoluteConstraints(240, 90, 180, 160));

        btn_Falso.setBackground(new java.awt.Color(255, 0, 0));
        btn_Falso.setFont(new java.awt.Font("Segoe UI", 1, 24)); // NOI18N
        btn_Falso.setText("FALSO");
        jPanelPreguntas.add(btn_Falso, new org.netbeans.lib.awtextra.AbsoluteConstraints(430, 90, 180, 160));

        lbl_Retroalimentacion.setBackground(new java.awt.Color(40, 40, 40));
        jPanelPreguntas.add(lbl_Retroalimentacion, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 260, 830, 40));

        getContentPane().add(jPanelPreguntas, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, 850, 310));

        jPanel1.setBackground(new java.awt.Color(102, 0, 0));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel1.setFont(new java.awt.Font("Arial", 1, 18)); // NOI18N
        jLabel1.setForeground(new java.awt.Color(255, 255, 255));
        jPanel1.add(jLabel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(150, 0, 528, 30));

        getContentPane().add(jPanel1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 100, 850, 30));

        jTextArea1.setColumns(20);
        jTextArea1.setRows(5);
        jScrollPane1.setViewportView(jTextArea1);

        getContentPane().add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(60, 150, 850, 310));

        lbl_LogoPagina2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/LogoLectura.png"))); // NOI18N
        getContentPane().add(lbl_LogoPagina2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 20, 230, 70));

        lbl_Pagina2.setFont(new java.awt.Font("Anton", 1, 18)); // NOI18N
        lbl_Pagina2.setForeground(new java.awt.Color(255, 255, 255));
        lbl_Pagina2.setHorizontalAlignment(javax.swing.SwingConstants.RIGHT);
        lbl_Pagina2.setText("Pagina 2");
        getContentPane().add(lbl_Pagina2, new org.netbeans.lib.awtextra.AbsoluteConstraints(730, 40, 180, 40));

        btnSiguiente.setBackground(new java.awt.Color(102, 0, 0));
        btnSiguiente.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        btnSiguiente.setForeground(new java.awt.Color(255, 255, 255));
        btnSiguiente.setText("Siguiente");
        getContentPane().add(btnSiguiente, new org.netbeans.lib.awtextra.AbsoluteConstraints(790, 470, 120, 40));

        btnAnterior.setBackground(new java.awt.Color(0, 0, 153));
        btnAnterior.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        btnAnterior.setForeground(new java.awt.Color(255, 255, 255));
        btnAnterior.setText("Anterior");
        getContentPane().add(btnAnterior, new org.netbeans.lib.awtextra.AbsoluteConstraints(40, 470, 120, 40));

        btnMenuLectura2.setBackground(new java.awt.Color(102, 0, 0));
        btnMenuLectura2.setFont(new java.awt.Font("Segoe UI Black", 1, 12)); // NOI18N
        btnMenuLectura2.setForeground(new java.awt.Color(255, 255, 255));
        btnMenuLectura2.setText("Menu");
        btnMenuLectura2.addActionListener(this::btnMenuLectura2ActionPerformed);
        getContentPane().add(btnMenuLectura2, new org.netbeans.lib.awtextra.AbsoluteConstraints(410, 20, 120, 40));

        lbl_FondoPagina2.setIcon(new javax.swing.ImageIcon(getClass().getResource("/imagenes/FondoLectura.png"))); // NOI18N
        getContentPane().add(lbl_FondoPagina2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 0, 960, 540));

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void btn_VerdaderoActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btn_VerdaderoActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btn_VerdaderoActionPerformed

    private void btnMenuLectura2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnMenuLectura2ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_btnMenuLectura2ActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {

        java.awt.EventQueue.invokeLater(() -> {

            new GUI_Lectura2().setVisible(true);

        });

    }
    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAnterior;
    private javax.swing.JButton btnMenuLectura2;
    private javax.swing.JButton btnSiguiente;
    private javax.swing.JButton btn_Falso;
    private javax.swing.JButton btn_Verdadero;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanelPreguntas;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPanePregunta;
    private javax.swing.JTextArea jTextArea1;
    private javax.swing.JTextArea jTextAreaPregunta;
    private javax.swing.JLabel lbl_FondoPagina2;
    private javax.swing.JLabel lbl_LogoPagina2;
    private javax.swing.JLabel lbl_Pagina2;
    private javax.swing.JLabel lbl_Retroalimentacion;
    // End of variables declaration//GEN-END:variables
}
