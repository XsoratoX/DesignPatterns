package templatemethod.barista;

public class BeverageTestDrive {
    public static void main(String[] args) {

        Tea tea = new Tea();
        Coffee coffee = new Coffee();

        System.out.println("\n紅茶を作成しています...");
        tea.prepareRecipe();

        System.out.println("\nコーヒーを作成しています...");
        coffee.prepareRecipe();

        TeaWithHook teaHook = new TeaWithHook();
        CoffeeWithHook coffeeHook = new CoffeeWithHook();

        System.out.println("\n紅茶を作成しています...");
        teaHook.prepareRecipe();

        System.out.println("\nコーヒーを作成しています...");
        coffeeHook.prepareRecipe();
    }
}
