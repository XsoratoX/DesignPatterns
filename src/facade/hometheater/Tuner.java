package facade.hometheater;

public class Tuner {
    private String description;
    private Amplifier amplifier;
    private double frequency;

    public Tuner(String description, Amplifier amplifier) {
        this.description = description;
    }

    public void on() {
        System.out.println(this.description + "をスイッチオン");
    }

    public void off() {
        System.out.println(this.description + "をスイッチオフ");
    }

    public void setFrequency(double frequency) {
        System.out.println(this.description + "は周波数を" + frequency + "に設定");
        this.frequency = frequency;
    }

    public void setAm() {
        System.out.println(this.description + "はAMモードに設定");
    }

    public void setFm() {
        System.out.println(this.description + "はFMモードに設定");
    }

    public String toString() {
        return this.description;
    }
}