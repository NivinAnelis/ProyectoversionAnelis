import java.util.Random;

public class CPU extends Jugador {
    private static final String[] OPCIONES = {"p", "a", "t"};
    private final Random random;

    public CPU(String nombre, int vidas) {
        super(nombre, vidas);
        this.random = new Random();
    }

    public void seleccionarMovimiento() {
        String movimiento = OPCIONES[random.nextInt(OPCIONES.length)];
    setEleccionActual(movimiento);
    }
}