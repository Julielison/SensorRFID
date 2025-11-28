package org.example;

import java.util.ArrayList;
import java.util.List;

public class SensorPublisherContext {
    List<DeviceListener> deviceListenerList;
    SalaState salaState;

    public SensorPublisherContext(SalaState salaState) {
        this.deviceListenerList = new ArrayList<>();
        this.salaState = salaState;
        this.salaState.setSensorPublisherContext(this);
    }

    void changeState(SalaState salaState){
        this.salaState = salaState;
        this.salaState.setSensorPublisherContext(this);
    }

    void autenticar(){
        System.out.println("Autenticado");
        this.salaState.alternarEstadoSala();
        System.out.println("Estado da sala alterado para " + salaState.getClass().getSimpleName());
        deviceListenerList.forEach(deviceListener ->
                deviceListener.udpate(salaState)
        );
    }

    void subscribe(DeviceListener deviceListener){
        deviceListenerList.add(deviceListener);
    }

    void unsubscribe(DeviceListener deviceListener){
        deviceListenerList.remove(deviceListener);
    }


}
