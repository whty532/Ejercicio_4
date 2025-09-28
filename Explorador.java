class Explorador extends Jugador {
    public Explorador (String nombre) {
        super(nombre, 90, 18, new Item[]{new ItemAtaque("Latigo", 8), new ItemCurar("Pocion mediana", 25)});
    }

    public void turno(Batalla batalla) {
        batalla.menuJugador(this);
    }
}
