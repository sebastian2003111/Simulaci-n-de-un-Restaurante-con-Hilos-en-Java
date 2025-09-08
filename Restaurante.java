

public class Restaurante {

    // Clase Mesero que hereda de Thread
    static class Mesero extends Thread {
        private String nombre;
        private int mesas;

        public Mesero(String nombre, int mesas) {
            super(nombre); // setName() implícito
            this.nombre = nombre;
            this.mesas = mesas;
        }

        @Override
        public void run() {
            for (int i = 1; i <= mesas; i++) {
                try {
                    System.out.println("[" + getName() + "] está atendiendo la mesa " + i);
                    // Simula el tiempo de atención a cada mesa
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println("[" + getName() + "] fue interrumpido.");
                }
            }
            System.out.println("[" + getName() + "] terminó de atender sus mesas.");
        }
    }

    public static void main(String[] args) {
        // Crear 3 hilos (meseros)
        Mesero mesero1 = new Mesero("Mesero 1", 3);
        Mesero mesero2 = new Mesero("Mesero 2", 4);
        Mesero mesero3 = new Mesero("Mesero 3", 2);

        // Asignar prioridades (ejemplo de setPriority)
        mesero1.setPriority(Thread.MAX_PRIORITY);
        mesero2.setPriority(Thread.NORM_PRIORITY);
        mesero3.setPriority(Thread.MIN_PRIORITY);

        // Iniciar hilos
        mesero1.start();
        mesero2.start();
        mesero3.start();

        try {
            // join() asegura que el main espere a que terminen los hilos
            mesero1.join();
            mesero2.join();
            mesero3.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("El restaurante cerró después de atender todas las mesas.");
    }
}
