# UniFi Optimizer — Midnight Emerald GUI

A Java Swing desktop interface for the existing UniFi Optimizer simulation.

## What is included

- Dashboard: AP count, registered devices, online APs, overloaded APs and aggregate bandwidth.
- Network Topology: a live node-and-link overview derived from current AP/device assignments.
- Devices: inspect devices and connect, disconnect, transfer or delete them.
- Access Points: inspect AP load/capacity and simulate online/offline status.
- Simulation: generate access points and mobile devices using the existing SimulationManager.
- Activity Log: timestamped outcomes for operations initiated through this GUI.

The interface refreshes every two seconds and immediately after GUI actions. The activity log records actions made through this GUI session; it is not presented as a historical backend audit log.

## Design and structure

- `Theme.java`: centralized Midnight Emerald colours and shared component styling.
- `GuiMain.java`: application bootstrap and dependency wiring.
- `GuiController.java`: the UI-to-backend boundary and operation log.
- `MainFrame.java`: window shell, navigation and screen composition.
- `TopologyPanel.java`: custom-painted live network topology.

The GUI deliberately reuses the existing backend managers and model objects. The current backend sources use Java's unnamed package, so the GUI sources also remain in the unnamed package. This avoids a broad package migration that would break existing class visibility.

## Requirements

- JDK 8 or newer.
- Compile all backend model files and GUI files together.
- No third-party libraries are required.

## Compile and run

Run these commands from the repository root:

```bash
mkdir -p out
javac -d out Backend/Models/*.java Backend/GUI/*.java
java -cp out GuiMain
```

On Windows PowerShell, the same wildcard command works with a JDK-installed `javac`:

```powershell
New-Item -ItemType Directory -Force out
javac -d out Backend/Models/*.java Backend/GUI/*.java
java -cp out GuiMain
```

## Backend integration notes

- AP and device generation follows the current `SimulationManager` behaviour, including its generated IDs and duplicate handling.
- Connection and handover results are taken from `NetworkManager`; the GUI does not report success unless the backend returns success.
- The topology is a visualization of current model relationships, not a live scan of physical UniFi hardware.
- AP/device deletion controls are only shown where the current backend provides a supported operation.
- The GUI currently starts a fresh in-memory simulation when launched; persistence is not implemented by the existing backend.

## Verification status

The GUI sources and backend integration were reviewed against the repository's current default-package classes. A local compiler run could not be completed in the execution environment because GitHub network access was unavailable. Please run the compile command above in the project environment before merging this branch.
