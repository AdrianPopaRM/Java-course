package teme.w09_exceptions_files.ex2_reactor;

class Reactor {
    private int criticalPower;
    private int powerOutput = 0;

    Reactor(int criticalPower) {
        this.criticalPower = criticalPower;
    }

    int getPower() {
        return powerOutput;
    }

    void increase() throws ReactorCriticalException {
        powerOutput += (int) (Math.random() * ((100 - 1) + 1) + 1);
        if (powerOutput >= criticalPower) {
            throw new ReactorCriticalException();
        }
    }

    void decrease() {
        powerOutput -= (int) (Math.random() * ((100 - 1) + 1) + 1);
        if (powerOutput < 0) {
            powerOutput = 0;
        }
    }
}
