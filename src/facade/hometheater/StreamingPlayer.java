package facade.hometheater;

public class StreamingPlayer {
    private String description;
    private int currentChapter;
    private Amplifier amplifier;
    private String movie;

    public StreamingPlayer(String description, Amplifier amplifier) {
        this.description = description;
        this.amplifier = amplifier;
    }

    public void on() {
        System.out.println(this.description + "をスイッチオン");
    }

    public void off() {
        System.out.println(this.description + "をスイッチオフ");
    }

    public void play(String movie) {
        this.movie = movie;
        currentChapter = 0;
        System.out.println(this.description + "は「" + movie + "」を再生");
    }

    public void play(int chapter) {
        if (movie == null) {
            System.out.println(this.description + "はチャプター" + chapter + "を再生できません，映画が選択されていません");
        } else {
            currentChapter = chapter;
            System.out.println(this.description + "は「" + movie + "」の" + currentChapter + "を再生しています");
        }
    }

    public void stop() {
        currentChapter = 0;
        System.out.println(this.description + "は「" + movie + "」を停止");
    }

    public void pause() {
        System.out.println(this.description + "は「" + movie + "」を一時停止");
    }

    public void setTwoChannelAudio() {
        System.out.println(this.description + "は2つのチャネルのオーディオを設定");
    }

    public void setSurroundAudio() {
        System.out.println(this.description + "はサラウンドオーディオを設定");
    }

    public String toString() {
        return this.description;
    }
}
