package iterator.dinermergercafe;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

public class CafeMenu implements Menu {
    Map<String, MenuItem> menuItems = new HashMap<String, MenuItem>();

    public CafeMenu() {
        addItem("野菜バーガーとフライドポテト", "全粒小麦パンにレタスとトマトをはさんだ野菜バーガーとフライドポテト", true, 3.99);
        addItem("本日のスープ", "サラダが付いた本日のスープ", false, 3.69);
        addItem("ブリトー", "インゲン豆，グアカモーレ入りの大きなブリトー", true, 4.29);
    }

    public void addItem(String name, String description, boolean vegetarian, double price) {
        MenuItem menuItem = new MenuItem(name, description, vegetarian, price);
        this.menuItems.put(name, menuItem);
    }

    public Map<String, MenuItem> getItems() {
        return this.menuItems;
    }

    public Iterator<MenuItem> createIterator() {
        return this.menuItems.values().iterator();
    }
}
