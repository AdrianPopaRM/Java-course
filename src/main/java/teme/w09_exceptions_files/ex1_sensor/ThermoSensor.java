package teme.w09_exceptions_files.ex1_sensor;

//TODO!
class ThermoSensor implements Sensor {
    private boolean isOn = false;

    @Override
    public boolean isOn() {
        return isOn;
    }

    @Override
    public void on() {
        isOn = true;
    }

    @Override
    public void off() {
        isOn = false;
    }

    @Override
    public int measure() throws MeasurementException {
        int randomNumber = (int) (Math.random() * ((30 - (-30)) + 1)) + (-30);
        if (isOn == false) {
            throw new MeasurementException();
        }

        return randomNumber;

    }
}
