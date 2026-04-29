package compound.combining.composite;

import java.util.ArrayList;
import java.util.Iterator;

public class Flock implements Quackable {
    private ArrayList<Quackable> quackers = new ArrayList<Quackable>();

    public void add(Quackable quacker) {
        quackers.add(quacker);
    }

    public void quack() {
        Iterator<Quackable> iterator = quackers.iterator(); // iteratorパターン
        while (iterator.hasNext()) { // iteratorパターン
            Quackable quacker = iterator.next();
            quacker.quack();
        }
    }
}
