class Hechicero extends Jugador {
    public Hechicero(String nombre) {
        super(nombre, 70, 30, new Item[]{new ItemAtaque("Vara magica", 10), new ItemCurar("Pocion grande", 40)});
    }

    public void turno(Batalla batalla) {
        batalla.menuJugador(this);
    }
}
