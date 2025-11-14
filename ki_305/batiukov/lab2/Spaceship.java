package ki_305.batiukov.lab2;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

/**
 * Клас, що представляє двигун космічного корабля.
 */
class Engine {
    private String type;
    private int power;
    private boolean isRunning;

    /**
     * Конструктор двигуна.
     * @param type тип двигуна
     * @param power потужність двигуна
     */
    public Engine(String type, int power) {
        this.type = type;
        this.power = power;
        this.isRunning = false;
    }

    /**
     * Запуск двигуна.
     */
    public void start() {
        if (!isRunning) isRunning = true;
    }

    /**
     * Зупинка двигуна.
     */
    public void stop() {
        if (isRunning) isRunning = false;
    }

    /**
     * Перевірка, чи запущений двигун.
     * @return true, якщо двигун працює
     */
    public boolean isRunning() {
        return isRunning;
    }

    public int getPower() {
        return power;
    }

    public String getType() {
        return type;
    }

    @Override
    public String toString() {
        return "Engine{" +
                "type='" + type + '\'' +
                ", power=" + power +
                ", isRunning=" + isRunning +
                '}';
    }
}

/**
 * Клас, що представляє екіпаж космічного корабля.
 */
class Crew {
    private String captain;
    private int members;

    /**
     * Конструктор екіпажу.
     * @param captain ім'я капітана
     * @param members кількість членів екіпажу
     */
    public Crew(String captain, int members) {
        this.captain = captain;
        this.members = members;
    }

    /**
     * Додавання одного члена екіпажу.
     */
    public void addMember() {
        members++;
    }

    /**
     * Видалення одного члена екіпажу, якщо їх більше нуля.
     */
    public void removeMember() {
        if (members > 0) members--;
    }

    public String getCaptain() {
        return captain;
    }

    public int getMembers() {
        return members;
    }

    @Override
    public String toString() {
        return "Crew{" +
                "captain='" + captain + '\'' +
                ", members=" + members +
                '}';
    }
}

/**
 * Клас навігаційної системи космічного корабля.
 */
class NavigationSystem {
    private String destination;
    private boolean autopilotEnabled;

    /**
     * Конструктор навігаційної системи.
     * @param destination пункт призначення
     */
    public NavigationSystem(String destination) {
        this.destination = destination;
        this.autopilotEnabled = false;
    }

    /**
     * Увімкнення автопілота.
     */
    public void enableAutopilot() {
        autopilotEnabled = true;
    }

    /**
     * Вимкнення автопілота.
     */
    public void disableAutopilot() {
        autopilotEnabled = false;
    }

    public String getDestination() {
        return destination;
    }

    public boolean isAutopilotEnabled() {
        return autopilotEnabled;
    }

    @Override
    public String toString() {
        return "NavigationSystem{" +
                "destination='" + destination + '\'' +
                ", autopilotEnabled=" + autopilotEnabled +
                '}';
    }
}

/**
 * Основний клас космічного корабля.
 */
class Spaceship {
    private String name;
    private Engine engine;
    private Crew crew;
    private NavigationSystem navigation;

    /**
     * Логування дій корабля у файл.
     * @param message повідомлення для запису
     */
    private void log(String message) {
        try (FileWriter writer = new FileWriter("spaceship_log.txt", true)) {
            writer.write(LocalDateTime.now() + " - " + message + "\n");
        } catch (IOException e) {
            System.out.println("Помилка запису у файл: " + e.getMessage());
        }
    }

    /**
     * Конструктор корабля з усіма параметрами.
     * @param name назва корабля
     * @param engine двигун
     * @param crew екіпаж
     * @param navigation навігаційна система
     */
    public Spaceship(String name, Engine engine, Crew crew, NavigationSystem navigation) {
        this.name = name;
        this.engine = engine;
        this.crew = crew;
        this.navigation = navigation;
        log("Створено корабель: " + name);
    }

    /**
     * Конструктор корабля з назвою, інші поля за замовчуванням.
     * @param name назва корабля
     */
    public Spaceship(String name) {
        this(name, new Engine("Ion Drive", 1500), new Crew("Captain Batiukov", 5), new NavigationSystem("Earth Orbit"));
    }

    /**
     * Початок місії.
     */
    public void startMission() {
        engine.start();
        log("Місія розпочата.");
    }

    /**
     * Завершення місії.
     */
    public void stopMission() {
        engine.stop();
        log("Місія завершена.");
    }

    /**
     * Зміна пункту призначення.
     * @param newDest новий пункт призначення
     */
    public void changeDestination(String newDest) {
        navigation = new NavigationSystem(newDest);
        log("Змінено пункт призначення: " + newDest);
    }

    /**
     * Увімкнення автопілота.
     */
    public void enableAutopilot() {
        navigation.enableAutopilot();
        log("Автопілот увімкнено.");
    }

    /**
     * Вимкнення автопілота.
     */
    public void disableAutopilot() {
        navigation.disableAutopilot();
        log("Автопілот вимкнено.");
    }

    /**
     * Додавання члена екіпажу.
     */
    public void addCrewMember() {
        crew.addMember();
        log("Додано члена екіпажу.");
    }

    /**
     * Видалення члена екіпажу.
     */
    public void removeCrewMember() {
        crew.removeMember();
        log("Видалено члена екіпажу.");
    }

    /**
     * Вивід поточного стану корабля.
     */
    public void showStatus() {
        String status = toString();
        System.out.println(status);
        log("Поточний стан: " + status);
    }

    /**
     * Перевірка готовності корабля.
     * @return true, якщо всі компоненти присутні
     */
    public boolean isReady() {
        boolean ready = engine != null && crew != null && navigation != null;
        log("Перевірка готовності: " + ready);
        return ready;
    }

    /**
     * Виконання аварійної зупинки.
     */
    public void emergencyStop() {
        engine.stop();
        disableAutopilot();
        log("Аварійна зупинка виконана!");
    }

    @Override
    public String toString() {
        return "Spaceship{" +
                "name='" + name + '\'' +
                ", engine=" + engine +
                ", crew=" + crew +
                ", navigation=" + navigation +
                '}';
    }
}
