interface Engine {
    void increase();
    void decrease();
    void setSpeed(int speed);
    int getSpeed();
    String getName();
}

class GasolineEngine implements Engine {
    private int speed;

    public void increase() {
        speed++;
    }

    public void decrease() {
        if (speed > 0) {
            speed--;
        }
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }

    public String getName() {
        return "GasolineEngine";
    }
}

class ElectronicEngine implements Engine {
    private int speed;

    public void increase() {
        speed++;
    }

    public void decrease() {
        if (speed > 0) {
            speed--;
        }
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }

    public int getSpeed() {
        return speed;
    }

    public String getName() {
        return "ElectronicEngine";
    }
}

class MixedHybridEngine implements Engine {
    private GasolineEngine gasEngine = new GasolineEngine();
    private ElectronicEngine electricEngine = new ElectronicEngine();
    private int speed;

    public void increase() {
        if (speed < 50) {
            electricEngine.increase();
        } else {
            gasEngine.increase();
        }
    }

    public void decrease() {
        if (speed < 50) {
            electricEngine.decrease();
        } else {
            gasEngine.decrease();
        }
    }

    public void setSpeed(int speed) {
        this.speed = speed;

        if (speed < 50) {
            electricEngine.setSpeed(speed);
            gasEngine.setSpeed(0);
        } else {
            gasEngine.setSpeed(speed);
            electricEngine.setSpeed(0);
        }
    }

    public int getSpeed() {
        return speed;
    }

    public String getName() {
        return "MixedHybridEngine";
    }
}

class Car {
    private Engine engine;
    private int speed;
    private boolean running;

    public Car(Engine engine) {
        this.engine = engine;
        this.speed = 0;
        this.running = false;
    }

    public void start() {
        speed = 0;
        running = true;
        engine.setSpeed(speed);
        System.out.println("Car started with " + engine.getName());
    }

    public void stop() {
        while (speed > 0) {
            brake();
        }

        running = false;
        engine.setSpeed(0);
        System.out.println("Car stopped");
    }

    public void accelerate() {
        if (!running) {
            System.out.println("Start the car first");
            return;
        }

        if (speed < 200) {
            speed += 20;
            engine.setSpeed(speed);
            engine.increase();
        }

        System.out.println("Speed: " + speed + " km/h");
    }

    public void brake() {
        if (speed > 0) {
            speed -= 20;
            engine.setSpeed(speed);
            engine.decrease();
        }

        System.out.println("Speed: " + speed + " km/h");
    }

    public void replaceEngine(Engine engine) {
        this.engine = engine;
        this.engine.setSpeed(speed);
        System.out.println("Engine replaced with " + engine.getName());
    }
}

class CarFactory {
    public static Car createCar(String engineType) {
        return new Car(createEngine(engineType));
    }

    public static void replaceEngine(Car car, String engineType) {
        car.replaceEngine(createEngine(engineType));
    }

    private static Engine createEngine(String engineType) {
        if (engineType.equalsIgnoreCase("gas")) {
            return new GasolineEngine();
        } else if (engineType.equalsIgnoreCase("electric")) {
            return new ElectronicEngine();
        } else if (engineType.equalsIgnoreCase("hybrid")) {
            return new MixedHybridEngine();
        }

        throw new IllegalArgumentException("Unknown engine type: " + engineType);
    }
}

public class Main {
    public static void main(String[] args) {
        Car gasCar = CarFactory.createCar("gas");
        gasCar.start();
        gasCar.accelerate();
        gasCar.accelerate();
        gasCar.brake();
        gasCar.stop();

        System.out.println();

        Car electricCar = CarFactory.createCar("electric");
        electricCar.start();
        electricCar.accelerate();
        electricCar.accelerate();
        electricCar.accelerate();
        electricCar.stop();

        System.out.println();

        Car hybridCar = CarFactory.createCar("hybrid");
        hybridCar.start();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.accelerate();
        hybridCar.accelerate();

        CarFactory.replaceEngine(hybridCar, "gas");

        hybridCar.accelerate();
        hybridCar.stop();
    }
}