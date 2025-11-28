package org.example;

public class ArCondicionadoListener extends DeviceListener{

    @Override
    void udpate(SalaState salaState) {
        String estado = (salaState instanceof SalaAberta)? "Ligado" : "Desligado";
        System.out.println("Alternando estado do arcondicionado para " + estado);
        this.ligado = salaState instanceof SalaAberta;
    }
}
