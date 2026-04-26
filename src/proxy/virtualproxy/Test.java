package proxy.virtualproxy;

import java.io.InputStream;
import java.net.URL;

public class Test {
    public static void main(String[] args) throws Exception {
        URL url = new URL("http://dummyimage.com/300x300/000/fff");
        InputStream in = url.openStream();
        System.out.println("取得成功");
    }
}
