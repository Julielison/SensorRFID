package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        SensorPublisherContext salaPublisher = new SensorPublisherContext(new SalaFechada());
        salaPublisher.subscribe(new LampadaListener());
        salaPublisher.subscribe(new ArCondicionadoListener());

        salaPublisher.autenticar();
        salaPublisher.autenticar();
    }
}