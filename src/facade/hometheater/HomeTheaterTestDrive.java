package facade.hometheater;

public class HomeTheaterTestDrive {
    public static void main(String[] args) {
        Amplifier amp = new Amplifier("アンプ");
        Tuner tuner = new Tuner("AM/FMチューナ", amp);
        StreamingPlayer player = new StreamingPlayer("ストリーミングプレーヤー", amp);
        CdPlayer cd = new CdPlayer("CDプレーヤー", amp);
        Projector projector = new Projector("プロジェクター", player);
        TheaterLights lights = new TheaterLights("シアターの天井照明");
        Screen screen = new Screen("シアタースクリーン");
        PopcornPopper popper = new PopcornPopper("ポップコーンメーカー");

        HomeTheaterFacade homeTheater = new HomeTheaterFacade(amp, tuner, player,
                projector, lights, screen, popper);

        homeTheater.watchMovie("レイダース・失われたアーク≪聖櫃≫");
        homeTheater.endMovie();
    }
}
