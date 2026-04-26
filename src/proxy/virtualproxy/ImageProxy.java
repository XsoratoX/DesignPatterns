package proxy.virtualproxy;

import java.awt.Component;
import java.awt.Graphics;
import java.net.URL;

import javax.swing.Icon;
import javax.swing.ImageIcon;

public class ImageProxy implements Icon {
    private volatile ImageIcon imageIcon;
    private final URL imageURL;
    private Thread retrievalThread;
    private boolean retrieving = false;

    public ImageProxy(URL url) {
        this.imageURL = url;
    }

    public int getIconWidth() {
        if (this.imageIcon != null) {
            return this.imageIcon.getIconWidth();
        } else {
            return 800;
        }
    }

    public int getIconHeight() {
        if (this.imageIcon != null) {
            return this.imageIcon.getIconHeight();
        } else {
            return 600;
        }
    }

    public synchronized void setImageIcon(ImageIcon imageIcon) {
        this.imageIcon = imageIcon;
    }

    public void paintIcon(final Component c, Graphics g, int x, int y) {
        if (this.imageIcon != null) {
            // this.imageIcon.paintIcon(c, g, x, y);
            g.drawImage(imageIcon.getImage(), x, y, c);
        } else {
            g.drawString("アルバムジャケットを読み込み中です．お待ちください", x + 300, y + 190);
            if (!this.retrieving) {
                this.retrieving = true;

                this.retrievalThread = new Thread(new Runnable() {
                    public void run() {
                        try {
                            ImageIcon icon = new ImageIcon(imageURL, "画像");
                            setImageIcon(icon);
                            // 幅が -1 の場合は読み込み失敗
                            if (icon.getIconWidth() == -1) {
                                System.err.println("画像の読み込みに失敗しました。URLを確認してください: " + imageURL);
                            } else {
                                System.out.println("読み込み成功! 幅: " + icon.getIconWidth());
                                setImageIcon(icon);
                                c.repaint();
                            }

                            setImageIcon(icon);
                            c.repaint();
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                });
                this.retrievalThread.start();
            }
        }
    }
}
