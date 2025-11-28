package org.example;

public class LampadaListener extends DeviceListener {

    @Override
    void udpate(SalaState salaState) {
        String estado = (salaState instanceof SalaAberta)? "Ligado" : "Desligado";
        System.out.println("Alternando estado da lampada para " + estado);
        this.ligado = salaState instanceof SalaAberta;
    }
}
