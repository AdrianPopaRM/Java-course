package teme.w09_exceptions_files.ex1_sensor;

//TODO!
class ConstantSensor implements Sensor {
    private int value;

    ConstantSensor(int value) {
        this.value = value;
    }

    @Override
    public boolean isOn() {
        return true;
    }

    @Override
    public void on() {

    }

    @Override
    public void off() {

    }

    @Override
    public int measure() throws MeasurementException {
        return value;
    }
}
