package templatemethod.sort;

public class Duck implements Comparable<Duck> {
    private String name;
    private int weight;

    public Duck(String name, int weight) {
        this.name = name;
        this.weight = weight;
    }

    public String toString() {
        return name + "の重さは" + weight;
    }

    public int getWeight() {
        return this.weight;
    }

    public int compareTo(Duck otherDuck) {
        if (this.weight < otherDuck.getWeight()) {
            return -1;
        } else if (this.weight == otherDuck.getWeight()) {
            return 0;
        } else {
            return 1;
        }
    }
}
