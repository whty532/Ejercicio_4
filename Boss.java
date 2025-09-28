class Boss extends Enemigo{
    public Boss() {
        super("Knight Devourer", 150, 30, new Item[]{new ItemAtaque("Espada del Caos", 20)});
    }

    public void turno(Batalla batalla) {
        System.out.println(nombre + " usa ataque doble!");
        atacar(batalla.getJugador());
        atacar(batalla.getJugador());
    }
    
}
