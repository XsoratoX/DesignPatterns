package facade.hometheater;

public class Amplifier {
    private String description;
    private Tuner tuner;
    private StreamingPlayer player;

    public Amplifier(String description) {
        this.description = description;
    }

    public Amplifier(String description, Tuner tuner, StreamingPlayer player) {
        this.description = description;
        this.tuner = tuner;
        this.player = player;
    }

    public void on() {
        System.out.println(this.description + "をスイッチオン");
    }

    public void off() {
        System.out.println(this.description + "をスイッチオフ");
    }

    public void setStereoSound() {
        System.out.println(this.description + "はステレオモード");
    }

    public void setSurroundSound() {
        System.out.println(this.description + "のサラウンドサウンドをスイッチオン（5スピーカー，1サブウーファ）");
    }

    public void setVolume(int level) {
        System.out.println(this.description + "の音量を" + level + "に設定");
    }

    public void setTuner(Tuner tuner) {
        System.out.println(this.description + "のチューナ設定を" + tuner + "にします");
        this.tuner = tuner;
    }

    public void setStreamingPlayer(StreamingPlayer player) {
        System.out.println(this.description + "のストリーミングプレイヤー設定を" + player + "にします");
        this.player = player;
    }

    public String toString() {
        return this.description;
    }
}
