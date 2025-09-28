class BossCaballero extends Enemigo {
    public BossCaballero() {
        super("The Lost Knight", 240, 60, new Item[]{new ItemAtaque("Mandoble maldito", 20)});
    }

    public void turno(Batalla batalla) {
        System.out.println(nombre + " usa ataque devastador oscuro!");
        batalla.getJugador().recibirDaño(20);
        batalla.getJugador().recibirDaño(20);
        batalla.getJugador().recibirDaño(20);
    }
    
}
