import java.util.List;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Jugador jugador = new Guerrero("Kozume");
        List<Enemigo> enemigos = new ArrayList<>();
        enemigos.add(new Troll("Grog"));
        enemigos.add(new Caballero("Escanor"));

        Batalla batalla = new Batalla(jugador, enemigos);
        batalla.iniciar();
    }
}
