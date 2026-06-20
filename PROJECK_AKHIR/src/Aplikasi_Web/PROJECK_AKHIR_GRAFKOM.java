package Aplikasi_Web;

import javax.swing.*;
import java.awt.*;

public class PROJECK_AKHIR_GRAFKOM extends JFrame {

    private JTextField txtX1, txtY1, txtX2, txtY2;
    private JTextField txtXC, txtYC, txtRadius;
    private JTextField txtTx, txtTy;

    private JTextArea hasilArea;
    private DrawingPanel drawingPanel;

    public PROJECK_AKHIR_GRAFKOM() {

        setTitle("Projek Akhir Grafika Komputer");
        setSize(1200, 750);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        Color bgColor = new Color(245, 247, 250);
        getContentPane().setBackground(bgColor);

        // ==========================
        // HEADER
        // ==========================
        JLabel title = new JLabel("PROJEK AKHIR GRAFIKA KOMPUTER", SwingConstants.CENTER);
        title.setFont(new Font("Segoe UI", Font.BOLD, 26));
        title.setForeground(new Color(44, 62, 80));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 15, 10));
        add(title, BorderLayout.NORTH);

        // ==========================
        // INPUT PANEL
        // ==========================
        JPanel inputPanel = new JPanel(new GridBagLayout());
        inputPanel.setBackground(Color.WHITE);
        inputPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)), 
                "INPUT DATA", 
                javax.swing.border.TitledBorder.LEFT, 
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                new Color(44, 62, 80)
        ));

        // Setup input fields dengan font yang lebih besar
        txtX1 = new JTextField();
        txtY1 = new JTextField();
        txtX2 = new JTextField();
        txtY2 = new JTextField();
        txtXC = new JTextField();
        txtYC = new JTextField();
        txtRadius = new JTextField();
        txtTx = new JTextField();
        txtTy = new JTextField();
        
        JTextField[] fields = {txtX1, txtY1, txtX2, txtY2, txtXC, txtYC, txtRadius, txtTx, txtTy};
        for (JTextField field : fields) {
            field.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            field.setMargin(new Insets(4, 8, 4, 8));
            field.setPreferredSize(new Dimension(150, 32));
        }

        // Setup labels
        JLabel[] labels = new JLabel[9];
        String[] labelTexts = {"X1:", "Y1:", "X2:", "Y2:", "XC:", "YC:", "Radius:", "Tx:", "Ty:"};
        for (int i = 0; i < labelTexts.length; i++) {
            labels[i] = new JLabel(labelTexts[i]);
            labels[i].setFont(new Font("Segoe UI", Font.BOLD, 12));
            labels[i].setForeground(new Color(44, 62, 80));
        }

        GridBagConstraints inputGbc = new GridBagConstraints();
        inputGbc.insets = new Insets(5, 10, 5, 10);
        inputGbc.gridy = 0;
        inputGbc.anchor = GridBagConstraints.WEST;

        for (int i = 0; i < labels.length; i++) {
            inputGbc.gridx = 0;
            inputGbc.weightx = 0.0;
            inputGbc.fill = GridBagConstraints.NONE;
            inputPanel.add(labels[i], inputGbc);

            inputGbc.gridx = 1;
            inputGbc.weightx = 1.0;
            inputGbc.fill = GridBagConstraints.HORIZONTAL;
            inputPanel.add(fields[i], inputGbc);

            inputGbc.gridy++;
        }

        // ==========================
        // BUTTON PANEL (Tombol Besar, Kokoh, dan Mudah Diklik)
        // ==========================
        JButton btnProses = new JButton("PROSES");
        btnProses.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnProses.setBackground(new Color(52, 152, 219));
        btnProses.setForeground(Color.WHITE);
        btnProses.setFocusPainted(false);
        btnProses.setBorder(BorderFactory.createRaisedBevelBorder());
        btnProses.setMargin(new Insets(16, 18, 16, 18));
        btnProses.setPreferredSize(new Dimension(145, 62));
        btnProses.setMinimumSize(new Dimension(145, 62));

        JButton btnReset = new JButton("RESET");
        btnReset.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnReset.setBackground(new Color(231, 76, 60));
        btnReset.setForeground(Color.WHITE);
        btnReset.setFocusPainted(false);
        btnReset.setBorder(BorderFactory.createRaisedBevelBorder());
        btnReset.setMargin(new Insets(16, 18, 16, 18));
        btnReset.setPreferredSize(new Dimension(145, 62));
        btnReset.setMinimumSize(new Dimension(145, 62));

        JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 14, 0));
        buttonPanel.setOpaque(false);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));
        buttonPanel.add(btnProses);
        buttonPanel.add(btnReset);

        // ==========================
        // HASIL AREA (JScrollPane)
        // ==========================
        hasilArea = new JTextArea();
        hasilArea.setEditable(false);
        hasilArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        hasilArea.setLineWrap(true);
        hasilArea.setWrapStyleWord(true);
        hasilArea.setMargin(new Insets(8, 8, 8, 8));

        JScrollPane scroll = new JScrollPane(hasilArea);
        scroll.setMinimumSize(new Dimension(320, 180));
        scroll.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)), 
                "HASIL PERHITUNGAN", 
                javax.swing.border.TitledBorder.LEFT, 
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                new Color(44, 62, 80)
        ));
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);

        // ==========================
        // PANEL KIRI (GridBagLayout untuk Distribusi Ruang Vertikal)
        // ==========================
        JPanel kiri = new JPanel(new GridBagLayout());
        kiri.setPreferredSize(new Dimension(350, 700));
        kiri.setBackground(bgColor);
        kiri.setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.weightx = 1.0;
        gbc.gridx = 0;
        gbc.insets = new Insets(0, 0, 12, 0);

        // 1. Input data tetap di atas dengan tinggi natural.
        gbc.gridy = 0;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        kiri.add(inputPanel, gbc);

        // 2. Tombol tepat di bawah input data.
        gbc.gridy = 1;
        gbc.weighty = 0.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        kiri.add(buttonPanel, gbc);

        // 3. Hasil perhitungan menghabiskan sisa ruang vertikal.
        gbc.gridy = 2;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(0, 0, 0, 0);
        kiri.add(scroll, gbc);

        add(kiri, BorderLayout.WEST);

        // ==========================
        // DRAW PANEL
        // ==========================
        drawingPanel = new DrawingPanel();
        drawingPanel.setBackground(Color.WHITE);
        drawingPanel.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(200, 200, 200)), 
                "AREA GAMBAR", 
                javax.swing.border.TitledBorder.LEFT, 
                javax.swing.border.TitledBorder.TOP,
                new Font("Segoe UI", Font.BOLD, 12),
                new Color(44, 62, 80)
        ));
        add(drawingPanel, BorderLayout.CENTER);

        // ==========================
        // ACTION BUTTON
        // ==========================
        btnProses.addActionListener(e -> prosesData());
        btnReset.addActionListener(e -> resetData());
    }

    private void resetData() {
        txtX1.setText(""); txtY1.setText("");
        txtX2.setText(""); txtY2.setText("");
        txtXC.setText(""); txtYC.setText("");
        txtRadius.setText("");
        txtTx.setText(""); txtTy.setText("");
        hasilArea.setText("");
        drawingPanel.clear();
    }

    private void prosesData() {
        try {
            int x1 = Integer.parseInt(txtX1.getText());
            int y1 = Integer.parseInt(txtY1.getText());
            int x2 = Integer.parseInt(txtX2.getText());
            int y2 = Integer.parseInt(txtY2.getText());
            int xc = Integer.parseInt(txtXC.getText());
            int yc = Integer.parseInt(txtYC.getText());
            int radius = Integer.parseInt(txtRadius.getText());
            int tx = Integer.parseInt(txtTx.getText());
            int ty = Integer.parseInt(txtTy.getText());

            int dx = x2 - x1;
            int dy = y2 - y1;
            int steps = Math.max(Math.abs(dx), Math.abs(dy));

            hasilArea.setText("");
            hasilArea.append("===== DDA =====\n");
            hasilArea.append("dx = " + dx + "\n");
            hasilArea.append("dy = " + dy + "\n");
            hasilArea.append("steps = " + steps + "\n\n");

            hasilArea.append("===== BRESENHAM CIRCLE =====\n");
            hasilArea.append("Radius = " + radius + "\n");
            hasilArea.append("Decision Awal = " + (3 - 2 * radius) + "\n\n");

            hasilArea.append("===== TRANSFORMASI =====\n");
            hasilArea.append("Tx = " + tx + "\n");
            hasilArea.append("Ty = " + ty + "\n");

            drawingPanel.setData(x1, y1, x2, y2, xc, yc, radius, tx, ty);

        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this,
                    "Semua input harus berupa angka!",
                    "Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // ====================================================
    // DRAWING PANEL
    // ====================================================
    class DrawingPanel extends JPanel {
        int x1, y1, x2, y2;
        int xc, yc, r;
        int tx, ty;
        boolean ready = false;

        public void clear() {
            ready = false;
            repaint();
        }

        public void setData(int x1, int y1, int x2, int y2, int xc, int yc, int r, int tx, int ty) {
            this.x1 = x1; this.y1 = y1; this.x2 = x2; this.y2 = y2;
            this.xc = xc; this.yc = yc; this.r = r;
            this.tx = tx; this.ty = ty;
            ready = true;
            repaint();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (!ready) return;

            Graphics2D g2 = (Graphics2D) g;
            g2.setFont(new Font("Segoe UI", Font.BOLD, 13));

            // DDA Awal
            g2.setColor(Color.BLUE);
            drawDDA(g2, x1, y1, x2, y2);

            // Lingkaran Awal
            g2.setColor(Color.RED);
            drawCircle(g2, xc, yc, r);

            // Setelah Translasi
            g2.setColor(Color.GREEN);
            drawDDA(g2, x1 + tx, y1 + ty, x2 + tx, y2 + ty);

            g2.setColor(new Color(255, 140, 0));
            drawCircle(g2, xc + tx, yc + ty, r);

            // Legenda
            g2.setColor(Color.BLACK);
            g2.drawString("Biru = DDA Awal", 20, 20);
            g2.drawString("Merah = Lingkaran Awal", 20, 40);
            g2.drawString("Hijau = DDA Setelah Translasi", 20, 60);
            g2.drawString("Oranye = Lingkaran Setelah Translasi", 20, 80);
        }

        private void drawDDA(Graphics g, int x1, int y1, int x2, int y2) {
            int dx = x2 - x1;
            int dy = y2 - y1;
            int steps = Math.max(Math.abs(dx), Math.abs(dy));

            float xInc = (float) dx / steps;
            float yInc = (float) dy / steps;
            float x = x1;
            float y = y1;

            for (int i = 0; i <= steps; i++) {
                g.fillRect(Math.round(x), Math.round(y), 3, 3);
                x += xInc;
                y += yInc;
            }
        }

        private void drawCircle(Graphics g, int xc, int yc, int r) {
            int x = 0;
            int y = r;
            int d = 3 - 2 * r;

            while (x <= y) {
                plot(g, xc, yc, x, y);
                if (d < 0) {
                    d += 4 * x + 6;
                } else {
                    d += 4 * (x - y) + 10;
                    y--;
                }
                x++;
            }
        }

        private void plot(Graphics g, int xc, int yc, int x, int y) {
            g.fillRect(xc + x, yc + y, 3, 3);
            g.fillRect(xc - x, yc + y, 3, 3);
            g.fillRect(xc + x, yc - y, 3, 3);
            g.fillRect(xc - x, yc - y, 3, 3);
            g.fillRect(xc + y, yc + x, 3, 3);
            g.fillRect(xc - y, yc + x, 3, 3);
            g.fillRect(xc + y, yc - x, 3, 3);
            g.fillRect(xc - y, yc - x, 3, 3);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() ->
                new PROJECK_AKHIR_GRAFKOM().setVisible(true));
    }
}
