class Caballero extends Enemigo {
    public Caballero(String nombre) {
        super(nombre, 100, 46, new Item[]{new ItemAtaque("Espada larga", 12)});
    }

    @Override
    public void turno(Batalla batalla) {
        System.out.println(nombre + " usa ataque fuerte!");
        batalla.getJugador().recibirDaño(12);
    }
}
