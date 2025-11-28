package org.example;

public abstract class DeviceListener {
    boolean ligado;

    abstract void udpate(SalaState salaState);
}
