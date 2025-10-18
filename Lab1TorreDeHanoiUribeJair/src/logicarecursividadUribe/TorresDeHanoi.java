package logicarecursividadUribe;

import interfazUribe.TorresDeHanoiPanel;

public class TorresDeHanoi {
    private final TorresDeHanoiPanel panel;

    public TorresDeHanoi(TorresDeHanoiPanel panel) {
        this.panel = panel;
    }

    public void resolver(int numDiscos, int origen, int auxiliar, int destino, int delay) {
        if (numDiscos > 0) {
            // PASO 1: Mover N-1 discos de Origen a Auxiliar, usando Destino como temporal
            resolver(numDiscos - 1, origen, destino, auxiliar, delay);

            // PASO 2: Mover el disco mas grande de Origen a Destino
            panel.moverDisco(origen, destino);
            try {
                Thread.sleep(delay);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }

            // PASO 3: Mover N-1 discos de Auxiliar a Destino, usando Origen como temporal
            resolver(numDiscos - 1, auxiliar, origen, destino, delay);
        }
    }
}

