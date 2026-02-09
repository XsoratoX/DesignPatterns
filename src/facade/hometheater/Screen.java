package facade.hometheater;

public class Screen {
    private String description;

    public Screen(String description) {
        this.description = description;
    }

    public void up() {
        System.out.println(this.description + "のスクリーンを上げます");
    }

    public void down() {
        System.out.println(this.description + "のスクリーンを下ろします");
    }

    public String toString() {
        return this.description;
    }
}
