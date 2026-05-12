package compound.combined.djmvc.main;

import compound.combined.djmvc.controller.BeatController;
import compound.combined.djmvc.controller.ControllerInterface;
import compound.combined.djmvc.model.BeatModel;
import compound.combined.djmvc.model.BeatModelInterface;

public class DJTestDrive {
    public static void main(String[] args) {
        BeatModelInterface model = new BeatModel();
        ControllerInterface controller = new BeatController(model);
    }
}
