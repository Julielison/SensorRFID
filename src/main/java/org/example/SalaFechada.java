package org.example;

public class SalaFechada extends SalaState {

    @Override
    void alternarEstadoSala() {
        this.sensorPublisherContext.changeState(new SalaAberta());
    }
}
