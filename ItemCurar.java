class ItemCurar extends Item {
    private int curacion;

    public ItemCurar(String nombre, int curacion) {
        super(nombre);
        this.curacion = curacion;
    }

    public void usar(Jugador jugador, Combatiente objetivo) {
        objetivo.recibirCuracion(curacion);
        System.out.println(jugador.getNombre() + " usa " + nombre + " y recupera " + curacion + " puntos de vida.");
    }   
}
