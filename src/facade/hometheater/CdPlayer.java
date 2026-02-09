package facade.hometheater;

public class CdPlayer {
    private String description;
    private int currentTrack;
    private Amplifier amplifier;
    private String title;

    public CdPlayer(String description, Amplifier amplifier) {
        this.description = description;
        this.amplifier = amplifier;
    }

    public void on() {
        System.out.println(this.description + "をスイッチオン");
    }

    public void off() {
        System.out.println(this.description + "をスイッチオフ");
    }

    public void eject() {
        title = null;
        System.out.println(this.description + "のCDを取り出します");
    }

    public void play(String title) {
        this.title = title;
        currentTrack = 0;
        System.out.println(this.description + "は" + title + "を流します");
    }

    public void play(int track) {
        if (title == null) {
            System.out.println(this.description + "は" + currentTrack +
                    "を流せません, CDが入っていません");
        } else {
            currentTrack = track;
            System.out.println(this.description + "は" + currentTrack + "のトラックを流しています");
        }
    }

    public void stop() {
        currentTrack = 0;
        System.out.println(this.description + "を停止します");
    }

    public void pause() {
        System.out.println(this.description + "は" + title + "を一時停止します");
    }

    public String toString() {
        return this.description;
    }
}
