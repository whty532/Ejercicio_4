class ItemAtaque extends Item {
    private int daño;

    public ItemAtaque(String nombre, int daño) {
        super(nombre);
        this.daño = daño;
    }

    public void usar(Jugador jugador, Combatiente objetivo) {
        objetivo.recibirDaño(daño);
        System.out.println(jugador.getNombre() + " usa " + nombre + " y causa " + daño + " puntos de daño a " + objetivo.nombre + ".");
    }
}
