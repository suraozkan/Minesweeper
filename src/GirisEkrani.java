import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class GirisEkrani extends JFrame {
    private JButton kolayBtn, ortaBtn, zorBtn;

    public GirisEkrani() {
        arayuzuHazirla();
    }

    private void arayuzuHazirla() {
        setTitle("Mayın Tarlası - Giriş");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 700);
        setLocationRelativeTo(null);
        setResizable(false);

        ArkaPlanPanel anaPanel = new ArkaPlanPanel("Image/Background/giris.png");
        anaPanel.setLayout(new GridBagLayout());
        setContentPane(anaPanel);

        YuvarlakPanel ortaKutucuk = new YuvarlakPanel(30);
        ortaKutucuk.setLayout(new GridBagLayout());
        ortaKutucuk.setOpaque(false);
        ortaKutucuk.setPreferredSize(new Dimension(460, 300));
        ortaKutucuk.setBorder(BorderFactory.createEmptyBorder(22, 30, 22, 30));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(10, 10, 10, 10);

        JLabel secimEtiketi = new JLabel("Zorluk Seviyesi", SwingConstants.CENTER);
        secimEtiketi.setFont(new Font("Segoe UI", Font.BOLD, 30));
        secimEtiketi.setForeground(new Color(23, 49, 34));

        gbc.gridy = 0;
        ortaKutucuk.add(secimEtiketi, gbc);

        kolayBtn = zorlukButonuOlustur("Kolay", 9, 9, 10);
        ortaBtn = zorlukButonuOlustur("Orta", 16, 16, 40);
        zorBtn = zorlukButonuOlustur("Zor", 16, 30, 99);

        gbc.gridy = 1;
        gbc.insets = new Insets(18, 40, 8, 40);
        ortaKutucuk.add(kolayBtn, gbc);

        gbc.gridy = 2;
        gbc.insets = new Insets(8, 40, 8, 40);
        ortaKutucuk.add(ortaBtn, gbc);

        gbc.gridy = 3;
        gbc.insets = new Insets(8, 40, 18, 40);
        ortaKutucuk.add(zorBtn, gbc);

        anaPanel.add(ortaKutucuk);
    }

    private JButton zorlukButonuOlustur(String yazi, int satir, int sutun, int mayin) {
        JButton btn = new YuvarlakButon(yazi, 22);

        btn.addActionListener(e -> {
            dispose();
            new OyunEkrani(satir, sutun, mayin);
        });

        return btn;
    }

    class ArkaPlanPanel extends JPanel {
        private final Image arkaPlan;

        public ArkaPlanPanel(String resimYolu) {
            arkaPlan = new ImageIcon(resimYolu).getImage();
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.drawImage(arkaPlan, 0, 0, getWidth(), getHeight(), this);
        }
    }

    class YuvarlakPanel extends JPanel {
        private final int radius;

        public YuvarlakPanel(int radius) {
            this.radius = radius;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(new Color(0, 0, 0, 35));
            g2.fillRoundRect(6, 6, getWidth() - 6, getHeight() - 6, radius, radius);

            g2.setColor(new Color(255, 255, 255, 145));
            g2.fillRoundRect(0, 0, getWidth() - 8, getHeight() - 8, radius, radius);

            g2.setColor(new Color(255, 255, 255, 170));
            g2.setStroke(new BasicStroke(2f));
            g2.draw(new RoundRectangle2D.Double(1, 1, getWidth() - 10, getHeight() - 10, radius, radius));

            g2.dispose();
            super.paintComponent(g);
        }
    }

    class YuvarlakButon extends JButton {
        private final int radius;
        private boolean hover = false;

        public YuvarlakButon(String text, int radius) {
            this.radius = radius;

            setText(text);
            setFont(new Font("Segoe UI", Font.BOLD, 24));
            setForeground(new Color(24, 48, 34));
            setCursor(new Cursor(Cursor.HAND_CURSOR));
            setFocusPainted(false);
            setBorderPainted(false);
            setContentAreaFilled(false);
            setOpaque(false);
            setPreferredSize(new Dimension(260, 56));

            addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseEntered(java.awt.event.MouseEvent e) {
                    hover = true;
                    setForeground(Color.WHITE);
                    repaint();
                }

                @Override
                public void mouseExited(java.awt.event.MouseEvent e) {
                    hover = false;
                    setForeground(new Color(24, 48, 34));
                    repaint();
                }
            });
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            if (hover) {
                g2.setColor(new Color(44, 156, 255, 220));
            } else {
                g2.setColor(new Color(255, 255, 255, 185));
            }

            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);

            g2.setColor(new Color(255, 255, 255, 180));
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(1, 1, getWidth() - 2, getHeight() - 2, radius, radius);

            g2.dispose();
            super.paintComponent(g);
        }
    }
}