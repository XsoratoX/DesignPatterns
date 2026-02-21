package templatemethod.list;

import java.util.AbstractList;

public class MyStringList extends AbstractList<String> {
    private String[] myList;

    public MyStringList(String[] strings) {
        this.myList = strings;
    }

    public String get(int index) {
        return this.myList[index];
    }

    public int size() {
        return myList.length;
    }

    public String set(int index, String item) {
        String oldString = this.myList[index];
        this.myList[index] = item;
        return oldString;
    }
}
