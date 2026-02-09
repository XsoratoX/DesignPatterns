package facade.hometheater;

public class Projector {
    private String description;
    private StreamingPlayer player;

    public Projector(String description, StreamingPlayer player) {
        this.description = description;
        this.player = player;
    }

    public void on() {
        System.out.println(this.description + "をスイッチオン");
    }

    public void off() {
        System.out.println(this.description + "をスイッチオフ");
    }

    public void wideScreenMode() {
        System.out.println(this.description + "はワイドスクリーンモード（縦横比16x9）");
    }

    public void tvMode() {
        System.out.println(this.description + "はテレビモード（縦横比4x3）");
    }

    public String toString() {
        return this.description;
    }
}
