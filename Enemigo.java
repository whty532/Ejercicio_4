abstract class Enemigo extends Combatiente {
    public Enemigo(String nombre, int vida, int ataque, Item[] inventario) {
        super(nombre, vida, ataque, inventario);
    }

    public void atacar(Combatiente objetivo) {
        objetivo.recibirDaño(ataque);
        System.out.println(nombre + " ataca a " + objetivo.nombre + " por " + ataque + " puntos de daño.");
    }
}
