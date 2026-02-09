package facade.hometheater;

public class PopcornPopper {
    private String description;

    public PopcornPopper(String description) {
        this.description = description;
    }

    public void on() {
        System.out.println(this.description + "をスイッチオン");
    }

    public void off() {
        System.out.println(this.description + "をスイッチオフ");
    }

    public void pop() {
        System.out.println(this.description + "がポップコーンを作っています！");
    }

    public String toString() {
        return this.description;
    }
}
