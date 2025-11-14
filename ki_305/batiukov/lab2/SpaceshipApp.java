package ki_305.batiukov.lab2;

public class SpaceshipApp {
    /**
     * 
     * @param args Вхідні аргументи
     */
    public static void main(String args[]) {
        Spaceship ship = new Spaceship("Orion");

        ship.showStatus();
        ship.startMission();
        ship.enableAutopilot();
        ship.addCrewMember();
        ship.changeDestination("Mars");
        ship.showStatus();
        ship.emergencyStop();
        ship.stopMission();
    } 
}
