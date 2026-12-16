import javax.swing.SwingUtilities;

/** Application entry point for the UniFi Optimizer desktop interface. */
public final class GuiMain {
    private GuiMain() { }

    public static void main(String[] args) {
        Theme.install();
        SwingUtilities.invokeLater(new Runnable() {
            @Override public void run() {
                AccessPointManager apManager = new AccessPointManager(64);
                DeviceManager deviceManager = new DeviceManager(512);
                NetworkManager networkManager = new NetworkManager(apManager, deviceManager);
                SimulationManager simulationManager =
                    new SimulationManager(apManager, deviceManager, networkManager);

                GuiController controller = new GuiController(
                    apManager, deviceManager, networkManager, simulationManager);
                MainFrame frame = new MainFrame(controller);
                controller.attach(frame);
                frame.setVisible(true);
            }
        });
    }
}