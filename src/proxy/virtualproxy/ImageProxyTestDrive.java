package proxy.virtualproxy;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Enumeration;
import java.util.Hashtable;

import javax.swing.Icon;
import javax.swing.JFrame;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;

public class ImageProxyTestDrive {
    ImageComponent imageComponent;
    JFrame frame = new JFrame("Album Cover Viewer");
    JMenuBar menuBar;
    JMenu menu;
    Hashtable<String, String> albums = new Hashtable<String, String>();

    public static void main(String[] args) throws Exception {
        ImageProxyTestDrive testDrive = new ImageProxyTestDrive();
    }

    public ImageProxyTestDrive() throws Exception {
        // テスト用の有効なURL（一例：GitHubのロゴなど）
        // 確実に画像が存在し、ImageIconで読み込めるURL
        albums.put("Sample", "https://httpbin.org/image/png");
        albums.put("GitHub", "https://github.githubassets.com/images/modules/logos_page/GitHub-Mark.png");

        // 初期表示用のURLを取得（登録した名前と完全に一致させる）
        String initialAlbumName = "Sample";
        String urlString = albums.get(initialAlbumName);

        if (urlString == null) {
            throw new RuntimeException("エラー：初期画像名が見つかりません。名前を確認してください。");
        }

        URL initialURL = new URL(urlString);
        menuBar = new JMenuBar();
        menu = new JMenu("お気に入りの画像");
        menuBar.add(menu);
        frame.setJMenuBar(menuBar);

        for (Enumeration<String> e = albums.keys(); e.hasMoreElements();) {
            String name = (String) e.nextElement();
            JMenuItem menuItem = new JMenuItem(name);
            menu.add(menuItem);
            menuItem.addActionListener(event -> {
                imageComponent.setIcon(new ImageProxy(getAlbumUrl(event.getActionCommand())));
                frame.repaint();
            });
        }

        // set up frame and menus

        Icon icon = new ImageProxy(initialURL);
        imageComponent = new ImageComponent(icon);
        frame.getContentPane().add(imageComponent);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setVisible(true);

    }

    URL getAlbumUrl(String name) {
        try {
            return new URL((String) albums.get(name));
        } catch (MalformedURLException e) {
            e.printStackTrace();
            return null;
        }
    }
}
