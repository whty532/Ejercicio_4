abstract class Jugador extends Combatiente {
    public Jugador(String nombre, int vida, int ataque, Item[] inventario) {
        super(nombre, vida, ataque, inventario);
    }

    public void usarItem(int indice, Combatiente objetivo) {
        if (indice >= 0 && indice < inventario.length && inventario[indice] != null) {
            inventario[indice].usar (this, objetivo);
            inventario[indice] = null; // El item se consume al usarlo
        }
        else {
            System.out.println("El item que intentas usar no existe.");
        }
    }
}
