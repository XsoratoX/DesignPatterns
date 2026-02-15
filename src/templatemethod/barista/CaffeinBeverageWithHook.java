package templatemethod.barista;

public abstract class CaffeinBeverageWithHook {
    public final void prepareRecipe() {
        boilWater();
        brew();
        pourInCup();
        if (customerWantsCondiments()) {
            addCondiments();
        }
    }

    protected abstract void brew();

    protected abstract void addCondiments();

    protected void boilWater() {
        System.out.println("お湯を沸かす");
    }

    protected void pourInCup() {
        System.out.println("カップに注ぐ");
    }

    // This is a "hook" method.
    protected boolean customerWantsCondiments() {
        return true;
    }
}
