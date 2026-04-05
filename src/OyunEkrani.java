import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class OyunEkrani extends JFrame {
    private int satir, sutun, toplamMayin;
    private int acilanHucreSayisi = 0;
    private int gecenSure = 0;
    private int dikilenBayrak = 0;

    private Hucre[][] tahta;
    private boolean oyunBitti = false;

    private JLabel zamanEtiketi, bayrakEtiketi;
    private Timer zamanlayici;
    private JPanel oyunPaneli;

    public OyunEkrani(int satir, int sutun, int toplamMayin) {
        this.satir = satir;
        this.sutun = sutun;
        this.toplamMayin = toplamMayin;
        this.tahta = new Hucre[satir][sutun];

        pencereyiHazirla();
        ustPaneliHazirla();
        oyunTahtasiniHazirla();

        mayinlariYerlestir();
        komsuHesapla();
        zamanlayiciyiBaslat();

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void pencereyiHazirla() {
        setTitle("Mayın Tarlası");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(162, 196, 63));
    }

    private void ustPaneliHazirla() {
        JPanel ustPanel = new JPanel(new BorderLayout());
        ustPanel.setBackground(new Color(72, 118, 36));
        ustPanel.setBorder(new EmptyBorder(14, 22, 14, 22));

        // SOL GRUP: Bayrak + Saat
        JPanel solPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 28, 0));
        solPanel.setOpaque(false);

        // BAYRAK
        ImageIcon bayrakIcon = new ImageIcon("Image/Icons/flag.png");
        Image bayrakImg = bayrakIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);

        bayrakEtiketi = new JLabel(String.format("%02d", toplamMayin));
        bayrakEtiketi.setIcon(new ImageIcon(bayrakImg));
        bayrakEtiketi.setForeground(new Color(235, 70, 60));
        bayrakEtiketi.setFont(new Font("Arial", Font.BOLD, 26));
        bayrakEtiketi.setHorizontalTextPosition(SwingConstants.RIGHT);
        bayrakEtiketi.setVerticalTextPosition(SwingConstants.CENTER);
        bayrakEtiketi.setIconTextGap(2); // sayıyı ikona yaklaştırdık

        // SAAT
        ImageIcon saatIcon = new ImageIcon("Image/Icons/clock.png");
        Image saatImg = saatIcon.getImage().getScaledInstance(60, 60, Image.SCALE_SMOOTH);

        zamanEtiketi = new JLabel(String.format("%03d", gecenSure));
        zamanEtiketi.setIcon(new ImageIcon(saatImg));
        zamanEtiketi.setForeground(Color.WHITE);
        zamanEtiketi.setFont(new Font("Arial", Font.BOLD, 26));
        zamanEtiketi.setHorizontalTextPosition(SwingConstants.RIGHT);
        zamanEtiketi.setVerticalTextPosition(SwingConstants.CENTER);
        zamanEtiketi.setIconTextGap(2); // sayıyı ikona yaklaştırdık

        solPanel.add(bayrakEtiketi);
        solPanel.add(zamanEtiketi);

        // SAĞ GRUP: Menu + X
        JPanel sagPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 18, 0));
        sagPanel.setOpaque(false);

        // MENU
        ImageIcon homeIcon = new ImageIcon("Image/Icons/menu.png");
        Image homeImg = homeIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);

        JButton homeBtn = new JButton(new ImageIcon(homeImg));
        ikonButonStili(homeBtn);
        homeBtn.addActionListener(e -> {
            dispose();
            new GirisEkrani().setVisible(true);
        });

        // HOME
        sagPanel.add(homeBtn);

        // X
        ImageIcon closeIcon = new ImageIcon("Image/Icons/out.png");
        Image closeImg = closeIcon.getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH);

        JButton kapatBtn = new JButton(new ImageIcon(closeImg));
        ikonButonStili(kapatBtn);
        kapatBtn.addActionListener(e -> dispose());

        sagPanel.add(kapatBtn);

        ustPanel.add(solPanel, BorderLayout.WEST);
        ustPanel.add(sagPanel, BorderLayout.EAST);

        add(ustPanel, BorderLayout.NORTH);
    }

    private void ikonButonStili(JButton btn) {
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setOpaque(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(50, 50));
    }

    private JButton ustButon(String text) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 18));
        btn.setForeground(Color.WHITE);
        btn.setBackground(new Color(72, 118, 36));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void oyunTahtasiniHazirla() {
        oyunPaneli = new JPanel(new GridLayout(satir, sutun, 0, 0));
        oyunPaneli.setBorder(new EmptyBorder(0, 0, 0, 0));
        oyunPaneli.setBackground(new Color(162, 196, 63));

        for (int i = 0; i < satir; i++) {
            for (int j = 0; j < sutun; j++) {
                tahta[i][j] = new Hucre(i, j);

                tahta[i][j].addMouseListener(new MouseAdapter() {
                    @Override
                    public void mousePressed(MouseEvent e) {
                        if (oyunBitti) return;

                        Hucre h = (Hucre) e.getSource();

                        if (SwingUtilities.isLeftMouseButton(e)) {
                            hucreAc(h.getSatir(), h.getSutun());
                        } else if (SwingUtilities.isRightMouseButton(e)) {
                            bayrakKoy(h);
                        }
                    }
                });

                oyunPaneli.add(tahta[i][j]);
            }
        }

        add(oyunPaneli, BorderLayout.CENTER);
    }

    private void zamanlayiciyiBaslat() {
        zamanlayici = new Timer(1000, e -> {
            gecenSure++;
            zamanEtiketi.setText(String.format("%03d", gecenSure));
        });
        zamanlayici.start();
    }

    private void mayinlariYerlestir() {
        Random random = new Random();
        int yerlestirilen = 0;

        while (yerlestirilen < toplamMayin) {
            int i = random.nextInt(satir);
            int j = random.nextInt(sutun);

            if (!tahta[i][j].isMayinMi()) {
                tahta[i][j].setMayinMi(true);
                yerlestirilen++;
            }
        }
    }

    private void komsuHesapla() {
        for (int i = 0; i < satir; i++) {
            for (int j = 0; j < sutun; j++) {
                if (tahta[i][j].isMayinMi()) continue;

                int sayac = 0;

                for (int x = -1; x <= 1; x++) {
                    for (int y = -1; y <= 1; y++) {
                        int ni = i + x;
                        int nj = j + y;

                        if (ni >= 0 && ni < satir && nj >= 0 && nj < sutun && tahta[ni][nj].isMayinMi()) {
                            sayac++;
                        }
                    }
                }

                tahta[i][j].setKomsuMayinSayisi(sayac);
            }
        }
    }

    private void hucreAc(int r, int c) {
        if (r < 0 || r >= satir || c < 0 || c >= sutun) return;

        Hucre hucre = tahta[r][c];

        if (hucre.isAcildiMi() || hucre.isBayrakliMi()) return;

        hucre.hucreyiAc();
        acilanHucreSayisi++;

        if (hucre.isMayinMi()) {
            oyunuBitir(false, hucre);
            return;
        }

        if (hucre.getKomsuMayinSayisi() == 0) {
            for (int x = -1; x <= 1; x++) {
                for (int y = -1; y <= 1; y++) {
                    if (!(x == 0 && y == 0)) {
                        hucreAc(r + x, c + y);
                    }
                }
            }
        }

        if (acilanHucreSayisi == (satir * sutun) - toplamMayin) {
            oyunuBitir(true, null);
        }
    }

    private void bayrakKoy(Hucre h) {
        if (h.isAcildiMi()) return;
        if (!h.isBayrakliMi() && dikilenBayrak >= toplamMayin) return;

        h.setBayrakliMi(!h.isBayrakliMi());
        h.bayrakGorunumuGuncelle();

        if (h.isBayrakliMi()) {
            dikilenBayrak++;
        } else {
            dikilenBayrak--;
        }

        bayrakEtiketi.setText(String.format("%02d", toplamMayin - dikilenBayrak));
    }

    private void oyunuBitir(boolean kazandi, Hucre patlayanHucre) {
        oyunBitti = true;
        zamanlayici.stop();

        for (Hucre[] satirDizisi : tahta) {
            for (Hucre h : satirDizisi) {
                if (h.isMayinMi()) {
                    h.mayiniGoster();
                }
            }
        }

        if (!kazandi && patlayanHucre != null) {
            patlayanHucre.patlayanMayinGoster();
        }

        new BitisEkrani(this, kazandi, satir, sutun, toplamMayin).setVisible(true);
    }
}