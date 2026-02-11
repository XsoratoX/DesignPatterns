package templatemethod.barista;

public class Tea {
    public void prepareRecipe() {
        boilWater();
        steepTeaBag();
        pourInCup();
        addLemon();
    }

    private void boilWater() {
        System.out.println("お湯を沸かす");
    }

    private void steepTeaBag() {
        System.out.println("紅茶を浸す");
    }

    private void pourInCup() {
        System.out.println("カップに注ぐ");
    }

    private void addLemon() {
        System.out.println("レモンを追加する");
    }
}
