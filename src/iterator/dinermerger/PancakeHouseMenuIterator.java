package iterator.dinermerger;

import java.util.List;

public class PancakeHouseMenuIterator implements Iterator {
    private List<MenuItem> items;
    private int position = 0;

    public PancakeHouseMenuIterator(List<MenuItem> items) {
        this.items = items;
    }

    public MenuItem next() {
        MenuItem menuItem = this.items.get(this.position);
        this.position++;
        return menuItem;
    }

    public boolean hasNext() {
        if (this.position >= this.items.size() || this.items.get(this.position) == null) {
            return false;
        } else {
            return true;
        }
    }
}
