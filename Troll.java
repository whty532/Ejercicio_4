class Troll extends Enemigo {
    public Troll(String nombre) {
        super(nombre, 80, 20, new Item[]{new ItemAtaque("Garrote", 5)});
    }

    public void turno(Batalla batalla) {
        atacar(batalla.getJugador());
    }
}
