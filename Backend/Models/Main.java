package Frontend;
import Backend.Models.*;
import javax.swing.SwingUtilities;
public final class Main {
    private Main() { }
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
