abstract class Combatiente {
    protected String nombre;
    protected int vida;
    protected int ataque;
    protected Item[] inventario;

    public Combatiente(String nombre, int vida, int ataque, Item[] inventario) {
        this.nombre = nombre;
        this.vida = vida;
        this.ataque = ataque;
        this.inventario = inventario;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public boolean estaVivo() {
        return vida > 0;
    }

    public void recibirDaño(int daño) {
        vida -= daño;
        if (vida < 0) {
            vida = 0;
        }
    }

    public void recibirCuracion(int curacion) {
        vida += curacion;
    }

    public abstract void turno(Batalla batalla);

    public String toString() {
        return nombre + " (Vida: " + vida + ", Ataque: " + ataque + ")";
    }
}
