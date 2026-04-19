package proxy.gumball;

import java.rmi.RemoteException;

public class GumballMonitor {
    private GumballMachineRemote machine;

    public GumballMonitor(GumballMachineRemote machine) {
        this.machine = machine;
    }

    public void report() {
        try {
            System.out.println("ガムボールマシン：" + machine.getLocation());
            System.out.println("現在の在庫：" + machine.getCount() + "個のガムボール");
            System.out.println("現在の状態：" + machine.getState());
        } catch (RemoteException e) {
            e.printStackTrace();
        }
    }
}
