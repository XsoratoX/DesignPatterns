package facade.hometheater;

public class TheaterLights {
    private String description;

    public TheaterLights(String description) {
        this.description = description;
    }

    public void on() {
        System.out.println(this.description + "をスイッチオン");
    }

    public void off() {
        System.out.println(this.description + "をスイッチオフ");
    }

    public void dim(int level) {
        System.out.println(this.description + "を" + level + "％まで暗くします");
    }

    public String toString() {
        return this.description;
    }
}
