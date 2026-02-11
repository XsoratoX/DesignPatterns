package templatemethod.barista;

public class Coffee {
    public void prepareRecipe() {
        boilWater();
        brewCoffeeGrinds();
        pourInCup();
        addSugarAndMilk();
    }

    private void boilWater() {
        System.out.println("お湯を沸かす");
    }

    private void brewCoffeeGrinds() {
        System.out.println("フィルタでコーヒーをドリップする");
    }

    private void pourInCup() {
        System.out.println("カップに注ぐ");
    }

    private void addSugarAndMilk() {
        System.out.println("砂糖とミルクを追加する");
    }
}