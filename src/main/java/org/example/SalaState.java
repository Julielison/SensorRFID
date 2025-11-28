package org.example;

public abstract class SalaState {
    SensorPublisherContext sensorPublisherContext;

    public void setSensorPublisherContext(SensorPublisherContext sensorPublisherContext) {
        this.sensorPublisherContext = sensorPublisherContext;
    }

    abstract void alternarEstadoSala();
}
