package org.example;

public class SalaAberta extends SalaState {

    @Override
    void alternarEstadoSala() {
        this.sensorPublisherContext.changeState(new SalaFechada());
    }
}
