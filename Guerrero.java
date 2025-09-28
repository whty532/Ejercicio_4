class Guerrero extends Jugador {
    public Guerrero(String nombre) {
        super(nombre, 120, 40, new Item[]{new ItemAtaque("Katana", 17), new ItemCurar("Pocion pequeña", 20)});
    }


    public void turno(Batalla batalla) {
        batalla.menuJugador(this);
    }
}
