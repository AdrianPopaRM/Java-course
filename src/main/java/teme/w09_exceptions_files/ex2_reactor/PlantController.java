package teme.w09_exceptions_files.ex2_reactor;

class PlantController {
    private PowerPlant plant;
    private Reactor reactor;

    PlantController(PowerPlant plant, Reactor reactor) {
        this.plant = plant;
        this.reactor = reactor;
    }

    void run() {

        try {
            while (needAdjustment()) {
                adjust();
            }
        } catch (ReactorCriticalException e) {
            System.out.println(e);
            plant.soundAlarm();
            shutdown();
        }

    }

    boolean needAdjustment() {
        int checkLevelDiff = plant.getTargetPower() - reactor.getPower();
        if (checkLevelDiff > 10) {
            return true;
        }
        return false;
    }

    void adjust() throws ReactorCriticalException {
        while (needAdjustment()) {
            reactor.increase();
        }
    }

    void shutdown() {
        while (reactor.getPower() != 0) {
            reactor.decrease();
        }
    }
}
