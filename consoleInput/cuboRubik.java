import java.util.Random;

import USERrEQUESTS.Colors;

/**
 * Cubo de Rubik 3x3 en Java SIN arrays ni listas: solo bucles for y condiciones if.
 *
 * El estado del cubo es un StringBuilder de 54 caracteres ('0'..'5' = color).
 * Posición de una pegatina = cara*9 + fila*3 + columna.
 * Caras: 0=U (arriba), 1=L (izq), 2=F (frente), 3=R (der), 4=B (atrás), 5=D (abajo)
 * Desarrollo plano:      U
 *                      L F R B
 *                        D
 */
public class CuboRubik {

    static final String NOMBRES = "ULFRBD";
    static final String COLORES = "BNVRAY"; // Blanco, Naranja, Verde, Rojo, Azul, Amarillo

    StringBuilder cubo = new StringBuilder();

    public CuboRubik() {
        reiniciar();
    }

    static int idx(int cara, int fila, int col) {
        return cara * 9 + fila * 3 + col;
    }

    /** Deja el cubo resuelto: cada cara de un solo color. */
    void reiniciar() {
        cubo.setLength(0);
        for (int c = 0; c < 6; c++) {
            for (int j = 0; j < 9; j++) {
                cubo.append((char) ('0' + c));
            }
        }
    }

    /**
     * Posición (0..53) de la pegatina i (0..2) de la tira t (0..3) que rodea a la cara.
     * Al girar la cara en sentido horario, la tira t pasa a la tira t+1.
     */
    static int pos(int cara, int t, int i) {
        if (cara == 0) { // U
            if (t == 0) return idx(2, 0, i);
            if (t == 1) return idx(1, 0, i);
            if (t == 2) return idx(4, 0, i);
            return idx(3, 0, i);
        }
        if (cara == 1) { // L
            if (t == 0) return idx(2, i, 0);
            if (t == 1) return idx(5, i, 0);
            if (t == 2) return idx(4, 2 - i, 2);
            return idx(0, i, 0);
        }
        if (cara == 2) { // F
            if (t == 0) return idx(0, 2, i);
            if (t == 1) return idx(3, i, 0);
            if (t == 2) return idx(5, 0, 2 - i);
            return idx(1, 2 - i, 2);
        }
        if (cara == 3) { // R
            if (t == 0) return idx(2, i, 2);
            if (t == 1) return idx(0, i, 2);
            if (t == 2) return idx(4, 2 - i, 0);
            return idx(5, i, 2);
        }
        if (cara == 4) { // B
            if (t == 0) return idx(0, 0, i);
            if (t == 1) return idx(1, 2 - i, 0);
            if (t == 2) return idx(5, 2, 2 - i);
            return idx(3, i, 2);
        }
        if (cara == 5) { // D
            if (t == 0) return idx(2, 2, i);
            if (t == 1) return idx(3, 2, i);
            if (t == 2) return idx(4, 2, i);
            return idx(1, 2, i);
        }
        return 0;
    }

    /** Gira una cara 90º en sentido horario, 'veces' veces (1, 2 o 3 = antihorario). */
    void girar(int cara, int veces) {
        for (int v = 0; v < veces; v++) {
            // 1) Rotar los 9 cuadros de la propia cara
            String vieja = cubo.substring(cara * 9, cara * 9 + 9);
            for (int f = 0; f < 3; f++) {
                for (int k = 0; k < 3; k++) {
                    cubo.setCharAt(idx(cara, f, k), vieja.charAt((2 - k) * 3 + f));
                }
            }
            // 2) Mover las 4 tiras de las caras vecinas
            for (int i = 0; i < 3; i++) {
                char guardado = cubo.charAt(pos(cara, 3, i));
                for (int t = 3; t > 0; t--) {
                    cubo.setCharAt(pos(cara, t, i), cubo.charAt(pos(cara, t - 1, i)));
                }
                cubo.setCharAt(pos(cara, 0, i), guardado);
            }
        }
    }

    /**
     * Mezcla con n movimientos aleatorios. Devuelve el historial en un String:
     * cada movimiento ocupa 2 caracteres: la letra de la cara y '1' (horario),
     * '2' (doble) o '3' (antihorario).
     */
    String mezclar(int n, Random rnd) {
        String historial = "";
        int ultima = -1;
        for (int i = 0; i < n; i++) {
            int cara = rnd.nextInt(6);
            if (cara == ultima) {                       // no repetir la misma cara seguida
                cara = (cara + 1 + rnd.nextInt(5)) % 6;
            }
            ultima = cara;
            int tipo = 1 + rnd.nextInt(3);
            girar(cara, tipo);
            historial = historial + NOMBRES.charAt(cara) + tipo;
        }
        return historial;
    }

    /** Escribe el historial en notación normal: R, R', R2... */
    static void imprimirHistorial(String historial) {
        for (int i = 0; i < historial.length(); i += 2) {
            char tipo = historial.charAt(i + 1);
            System.out.print(historial.charAt(i));
            if (tipo == '2') {
                System.out.print("2");
            }
            if (tipo == '3') {
                System.out.print("'");
            }
            System.out.print(" ");
        }
        System.out.println();
    }

    /** Deshace el historial: de atrás hacia delante, con el giro inverso (4 - tipo). */
    void deshacer(String historial) {
        for (int i = historial.length() / 2 - 1; i >= 0; i--) {
            int cara = NOMBRES.indexOf(historial.charAt(2 * i));
            int tipo = historial.charAt(2 * i + 1) - '0';
            girar(cara, 4 - tipo);
        }
    }

    boolean resuelto() {
        for (int c = 0; c < 6; c++) {
            for (int j = 0; j < 9; j++) {
                if (cubo.charAt(c * 9 + j) != cubo.charAt(c * 9 + 4)) {
                    return false;
                }
            }
        }
        return true;
    }

    // ---------- Dibujo en consola ----------

    /** Color de fondo de cada pegatina, tomado de la clase Colors. */
    static String fondo(int col) {
        if (col == 0) return Colors.WHITE_BACKGROUND;
        if (col == 1) return Colors.ORANGE_BACKGROUND;
        if (col == 2) return Colors.GREEN_BACKGROUND;
        if (col == 3) return Colors.RED_BACKGROUND;
        if (col == 4) return Colors.BLUE_BACKGROUND;
        return Colors.YELLOW_BACKGROUND;
    }

    String cuadro(int cara, int f, int k) {
        int col = cubo.charAt(idx(cara, f, k)) - '0';
        return fondo(col) + " " + COLORES.charAt(col) + " " + Colors.RESET;
    }

    void imprimir() {
        for (int f = 0; f < 3; f++) {                    // cara U
            System.out.print("         ");
            for (int k = 0; k < 3; k++) {
                System.out.print(cuadro(0, f, k));
            }
            System.out.println();
        }
        for (int f = 0; f < 3; f++) {                    // L F R B
            for (int c = 1; c <= 4; c++) {
                for (int k = 0; k < 3; k++) {
                    System.out.print(cuadro(c, f, k));
                }
                System.out.print(" ");
            }
            System.out.println();
        }
        for (int f = 0; f < 3; f++) {                    // cara D
            System.out.print("         ");
            for (int k = 0; k < 3; k++) {
                System.out.print(cuadro(5, f, k));
            }
            System.out.println();
        }
        System.out.println();
    }

    // ---------- Programa principal ----------

    public static void main(String[] args) {
        Random rnd = new Random();
        CuboRubik cubo = new CuboRubik();

        System.out.println("Cubo resuelto:");
        cubo.imprimir();

        int n = 20;
        String mezcla = cubo.mezclar(n, rnd);
        System.out.println("Mezcla aleatoria (" + n + " movimientos):");
        imprimirHistorial(mezcla);
        System.out.println();
        cubo.imprimir();
        System.out.println("¿Resuelto? " + cubo.resuelto() + "\n");

        System.out.println("Deshaciendo la mezcla...");
        cubo.deshacer(mezcla);
        cubo.imprimir();
        System.out.println("¿Resuelto? " + cubo.resuelto());
    }
}