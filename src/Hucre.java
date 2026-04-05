import javax.swing.*;
import javax.swing.border.LineBorder;
import java.awt.*;

public class Hucre extends JButton {
    private int satir, sutun;
    private boolean mayinMi = false;
    private boolean acildiMi = false;
    private boolean bayrakliMi = false;
    private int komsuMayinSayisi = 0;

    private static final Color KAPALI_RENK_1 = new Color(167, 201, 72);
    private static final Color KAPALI_RENK_2 = new Color(160, 194, 67);
    private static final Color ACIK_RENK = new Color(220, 197, 170);
    private static final Color ACIK_CERCEVE = new Color(198, 178, 153);
    private static final Color KAPALI_CERCEVE = new Color(150, 180, 70);

    public Hucre(int satir, int sutun) {
        this.satir = satir;
        this.sutun = sutun;

        setPreferredSize(new Dimension(37, 37));
        setMargin(new Insets(0, 0, 0, 0));
        setFocusPainted(false);
        setFocusable(false);
        setFont(new Font("Arial", Font.BOLD, 22));
        setBorder(new LineBorder(KAPALI_CERCEVE, 1));
        setContentAreaFilled(true);
        setOpaque(true);

        kapaliGorunumuAyarla();
    }

    private void kapaliGorunumuAyarla() {
        if ((satir + sutun) % 2 == 0) {
            setBackground(KAPALI_RENK_1);
        } else {
            setBackground(KAPALI_RENK_2);
        }
        setForeground(Color.BLACK);
        setText("");
    }

    public void hucreyiAc() {
        if (acildiMi) return;

        acildiMi = true;
        setBorder(new LineBorder(ACIK_CERCEVE, 1));
        setBackground(ACIK_RENK);

        if (mayinMi) {
            ImageIcon icon = new ImageIcon("Image/Icons/bomb.png");

            int size = this.getWidth() - 6;
            Image img = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);

            setIcon(new ImageIcon(img));
            setText("");
            setBackground(new Color(220, 70, 70));
        }

        if (komsuMayinSayisi > 0) {
            setText(String.valueOf(komsuMayinSayisi));
            setSayiRengi(komsuMayinSayisi);
        } else {
            setText("");
        }
    }

    public void bayrakGorunumuGuncelle() {
        if (acildiMi) return;

        if (bayrakliMi) {
            ImageIcon icon = new ImageIcon("Image/Icons/flag.png");

            // hücre boyutuna göre ölçekle
            int size = this.getWidth() - 6; // padding bırak
            Image img = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);

            setIcon(new ImageIcon(img));
            setText("");
        } else {
            setIcon(null);
            setText("");
        }
    }

    private void setSayiRengi(int sayi) {
        switch (sayi) {
            case 1 -> setForeground(new Color(37, 99, 235));   // mavi
            case 2 -> setForeground(new Color(34, 139, 34));   // yeşil
            case 3 -> setForeground(new Color(220, 38, 38));   // kırmızı
            case 4 -> setForeground(new Color(88, 28, 135));   // mor
            case 5 -> setForeground(new Color(180, 83, 9));    // kahverengi/turuncu
            case 6 -> setForeground(new Color(8, 145, 178));   // turkuaz
            case 7 -> setForeground(new Color(55, 65, 81));    // koyu gri
            case 8 -> setForeground(new Color(17, 24, 39));    // siyaha yakın
            default -> setForeground(Color.BLACK);
        }
    }

    public void mayiniGoster() {
        if (mayinMi) {
            ImageIcon icon = new ImageIcon("Image/Icons/bomb.png");

            int size = this.getWidth() - 6;
            Image img = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);

            setIcon(new ImageIcon(img));
            setText("");
            setBackground(new Color(220, 70, 70));
        }
    }

    public void patlayanMayinGoster() {
        ImageIcon icon = new ImageIcon("Image/Icons/bomb.png");

        int size = this.getWidth() - 6;
        Image img = icon.getImage().getScaledInstance(size, size, Image.SCALE_SMOOTH);

        setIcon(new ImageIcon(img));
        setText("");
        setBackground(new Color(255, 50, 50)); // daha parlak kırmızı
    }

    public boolean isMayinMi() { return mayinMi; }
    public void setMayinMi(boolean mayinMi) { this.mayinMi = mayinMi; }

    public boolean isAcildiMi() { return acildiMi; }

    public boolean isBayrakliMi() { return bayrakliMi; }
    public void setBayrakliMi(boolean bayrakliMi) { this.bayrakliMi = bayrakliMi; }

    public int getKomsuMayinSayisi() { return komsuMayinSayisi; }
    public void setKomsuMayinSayisi(int komsuMayinSayisi) { this.komsuMayinSayisi = komsuMayinSayisi; }

    public int getSatir() { return satir; }
    public int getSutun() { return sutun; }
}