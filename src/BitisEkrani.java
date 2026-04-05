import javax.swing.*;
import java.awt.*;

public class BitisEkrani extends JDialog {

    public BitisEkrani(JFrame ebeveyn, boolean kazandi, int satir, int sutun, int mayinSayisi) {
        // JDialog kullanarak bu pencere kapanmadan arkaya tıklanmasını engelliyoruz (Modal)
        super(ebeveyn, "Oyun Sonucu", true);

        setSize(300, 200);
        setLayout(new BorderLayout(10, 10));
        setLocationRelativeTo(ebeveyn);

        // --- Mesaj Paneli ---
        JPanel mesajPanel = new JPanel(new GridLayout(2, 1));
        String durumMesaji = kazandi ? "TEBRİKLER!" : "MAYINA BASTIN!";
        JLabel anaEtiket = new JLabel(durumMesaji, SwingConstants.CENTER);
        anaEtiket.setFont(new Font("Arial", Font.BOLD, 18));
        if(!kazandi) anaEtiket.setForeground(Color.RED);
        else anaEtiket.setForeground(new Color(46, 204, 113));

        JLabel altEtiket = new JLabel(kazandi ? "Tüm alanlar temizlendi." : "Oyun bitti.", SwingConstants.CENTER);

        mesajPanel.add(anaEtiket);
        mesajPanel.add(altEtiket);
        add(mesajPanel, BorderLayout.CENTER);

        // --- Buton Paneli ---
        JPanel butonPanel = new JPanel(new FlowLayout());
        JButton tekrarBtn = new JButton("Tekrar Dene");
        JButton menuBtn = new JButton("Ana Menü");

        // Tekrar Dene: Mevcut oyun ekranını kapatıp aynı ayarlarla yenisini açar
        tekrarBtn.addActionListener(e -> {
            dispose();
            ebeveyn.dispose();
            new OyunEkrani(satir, sutun, mayinSayisi);
        });

        // Ana Menü: Her şeyi kapatıp giriş ekranına döner
        menuBtn.addActionListener(e -> {
            dispose();
            ebeveyn.dispose();
            new GirisEkrani().setVisible(true);
        });

        butonPanel.add(tekrarBtn);
        butonPanel.add(menuBtn);
        add(butonPanel, BorderLayout.SOUTH);
    }
}