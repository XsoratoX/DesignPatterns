package iterator.dinermerger;

import java.util.List;

public class Waitress {
    private PancakeHouseMenu pancakeHouseMenu;
    private DinerMenu dinerMenu;
    private List<MenuItem> breakfastItems;
    private MenuItem[] lunchItems;

    public Waitress(PancakeHouseMenu pancakeHouseMenu, DinerMenu dinerMenu) {
        this.pancakeHouseMenu = pancakeHouseMenu;
        this.dinerMenu = dinerMenu;

        /*
         * this.breakfastItems = pancakeHouseMenu.getMenuItems();
         * this.lunchItems = dinerMenu.getMenuItems();
         */
    }

    public void printMenu() {
        /*
         * printBreakfastMenu();
         * printLunchMenu();
         */
        Iterator pancakeIterator = pancakeHouseMenu.createIterator();
        Iterator dinerIterator = dinerMenu.createIterator();

        System.out.println("メニュー\n---\n朝食");
        printMenu(pancakeIterator);
        System.out.println("メニュー\n---\n昼食");
        printMenu(dinerIterator);
    }

    public void printMenu(Iterator iterator) {
        while (iterator.hasNext()) {
            MenuItem menuItem = iterator.next();
            System.out.print(menuItem.getName() + "，");
            System.out.print(menuItem.getPrice() + " -- ");
            System.out.println(menuItem.getDescription());
        }
    }

    public void printBreakfastMenu() {
        System.out.println("メニュー\n---\n朝食");
        for (MenuItem breakfastItem : breakfastItems) {
            System.out.print(breakfastItem.getName() + " ");
            System.out.println(breakfastItem.getPrice() + " ");
            System.out.println(breakfastItem.getDescription());
        }
    }

    public void printLunchMenu() {
        System.out.println("メニュー\n---\n昼食");
        for (MenuItem lunchItem : lunchItems) {
            System.out.print(lunchItem.getName() + " ");
            System.out.println(lunchItem.getPrice());
            System.out.println(lunchItem.getDescription());
        }
    }

    public void printVegetarianMenu() {
        System.out.println("メニュー\n---\nベジタリアン");
        for (MenuItem breakfastItem : breakfastItems) {
            if (breakfastItem.isVegetarian()) {
                System.out.print(breakfastItem.getName() + " ");
                System.out.println(breakfastItem.getPrice() + " ");
                System.out.println(breakfastItem.getDescription());
            }
        }

        for (MenuItem lunchItem : lunchItems) {
            if (lunchItem.isVegetarian()) {
                System.out.print(lunchItem.getName() + " ");
                System.out.println(lunchItem.getPrice());
                System.out.println(lunchItem.getDescription());
            }
        }
    }

    public boolean isItemVegetarian(String name) {
        MenuItem item = null;
        for (MenuItem breakfastItem : breakfastItems) {
            if (breakfastItem.getName().equals(name)) {
                item = breakfastItem;
            }
        }
        for (MenuItem lunchItem : lunchItems) {
            if (lunchItem.getName().equals(name)) {
                item = lunchItem;
            }
        }
        if (item == null) {
            return false;
        } else {
            return item.isVegetarian();
        }
    }
}
