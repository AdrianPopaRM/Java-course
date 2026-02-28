package teme.w09_exceptions_files.ex1_sensor;

import java.util.ArrayList;
import java.util.List;

//TODO!
class AverageSensor implements Sensor {

    private List<Sensor> listOfSensors = new ArrayList<>();

    void addSensor(Sensor s) {
        listOfSensors.add(s);
    }

    @Override
    public boolean isOn() {
        int numberOfOnSensors = 0;
        for (int i = 0; i < listOfSensors.size(); i++) {
            if (listOfSensors.get(i).isOn()) {
                numberOfOnSensors++;
            }
        }
        return numberOfOnSensors - listOfSensors.size() == 0;
    }


    @Override
    public void on() {
        for (int i = 0; i < listOfSensors.size(); i++) {
            listOfSensors.get(i).on();
        }
    }

    @Override
    public void off() {
        for (int i = 0; i < listOfSensors.size(); i++) {
            listOfSensors.get(i).off();
        }
    }

    @Override
    public int measure() throws MeasurementException {
        int measurementForAllSensors = 0;
        if (listOfSensors.size() != 0 && isOn()) {
            for (int i = 0; i < listOfSensors.size(); i++) {
                measurementForAllSensors += listOfSensors.get(i).measure();
            }
        } else throw new MeasurementException();

        return measurementForAllSensors / listOfSensors.size();
    }
}
