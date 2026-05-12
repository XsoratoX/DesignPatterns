package compound.combined.djmvc.main;

import compound.combined.djmvc.controller.ControllerInterface;
import compound.combined.djmvc.controller.HeartController;
import compound.combined.djmvc.model.HeartModel;

public class HeartTestDrive {
    public static void main(String[] args) {
        HeartModel heartModel = new HeartModel();
        ControllerInterface controller = new HeartController(heartModel);
    }
}
