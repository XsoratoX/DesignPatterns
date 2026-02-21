package templatemethod.list;

import java.util.List;

public class MyListTestDrive {
    public static void main(String[] args) {
        String[] ducks = { "マガモ", "アメリカホシハジロ", "ゴムのアヒル", "おとりのカモ" };
        MyStringList ducksList = new MyStringList(ducks);
        for (int i = 0; i < ducksList.size(); i++) {
            System.out.println(ducksList.get(i));
        }

        String oldDuck = ducksList.set(3, "ドナルドダック");
        System.out.println("\n" + oldDuck + "に置き換えます");
        System.out.println("\n新しいリスト:");
        for (int i = 0; i < ducksList.size(); i++) {
            System.out.println(ducksList.get(i));
        }

        // 実際のテスト... subList()
        List ducksSubList = ducksList.subList(2, 3);
        System.out.println("\nサイズ" + ducksSubList.size() + ": のカモのサブリストを作成しました");
        for (int i = 0; i < ducksSubList.size(); i++) {
            System.out.println(ducksSubList.get(i));
        }
    }
}
