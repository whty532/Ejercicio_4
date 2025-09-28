
import java.util.*;
import java.util.Scanner;

class Batalla {
    private Jugador jugador;
    private List<Enemigo> enemigos;
    private Queue<String> registro;
    private Scanner sc = new Scanner(System.in);

    public Batalla(Jugador jugador, List<Enemigo> enemigos) {
        this.jugador = jugador;
        this.enemigos = enemigos;
        this.registro = new LinkedList<>();
    }

    public Jugador getJugador() {
        return jugador;
    }

    public void menuJugador(Jugador jugador) {
        System.out.println("\nTurno de " + jugador.getNombre());
        System.out.println("1. Atacar");
        System.out.println("2. Usar objeto");
        System.out.print("3. Pasar turno");

        int opcion = sc.nextInt();
        switch (opcion) {
            case 1: {
                for (int i = 0; i < enemigos.size(); i++) {
                    System.out.println((i+1) + ". " + enemigos.get(i));
                }
                System.out.print("Elige enemigo: ");
                int idx = sc.nextInt() - 1;
                if (idx >= 0 && idx < enemigos.size()) {
                    Enemigo e = enemigos.get(idx);
                    e.recibirDaño(jugador.ataque);
                    registrar(jugador.nombre + " atacó a " + e.nombre);
                    if (!e.estaVivo()) {
                        registrar(e.nombre + " ha muerto.");
                        enemigos.remove(e);
                    }
                }
                break;
            }
            case 2: {
                for (int i = 0; i < jugador.inventario.length; i++) {
                    System.out.println((i+1) + ". " + (jugador.inventario[i] != null ? jugador.inventario[i].nombre : "Vacío"));
                }
                int idx = sc.nextInt() - 1;
                if (idx >= 0 && idx < jugador.inventario.length && jugador.inventario[idx] != null) {
                    jugador.usarItem(idx, jugador);
                }
                break;
            }
            case 3: {
                registrar(jugador.nombre + " pasa el turno.");
                break;
            }
        }
    }

    private void registrar(String accion) {
        if (registro.size() == 5) registro.poll();
        registro.offer(accion);
    }

    public void iniciar() {
        System.out.println("¡La batalla comienza!");
        while (jugador.estaVivo() && !enemigos.isEmpty()) {
            jugador.turno(this);
            for (Enemigo e : new ArrayList<>(enemigos)) {
                if (e.estaVivo()) e.turno(this);
            }
            System.out.println("\n--- Registro de acciones ---");
            for (String accion : registro) {
                System.out.println(accion);
            }
            mostrarEstado();
        }

        if (jugador.estaVivo()) {
            System.out.println("¡Has ganado la batalla!");
        } else {
            System.out.println("Has sido derrotado...");
        }
    }

    private void mostrarEstado() {
        System.out.println("\nEstado actual:");
        System.out.println(jugador);
        for (Enemigo e : enemigos) {
            System.out.println(e);
        }
    }
}
