/**
 * Crea el tablero, coloca minas al azar y permite consultar
 * si una casilla específica tiene una mina.
 */
public class TableroBuscaminas {
    // Matriz que contiene todas las casillas del tablero.
    Casillas[][] casillas;

    // Tamaño del tablero y cantidad de minas.
    int numFilas;
    int numColumnas;
    int numMinas;

    /**
     * Prepara el tablero con el tamaño y la cantidad de minas indicados.
     *
     * @param numFilas número de filas
     * @param numColumnas número de columnas
     * @param numMinas número de minas que se colocarán
     */
    public TableroBuscaminas(int numFilas, int numColumnas, int numMinas) {
        this.numFilas = numFilas;
        this.numColumnas = numColumnas;
        this.numMinas = numMinas;

        iniciarCasillas();
    }

    /**
     * Crea una casilla en cada posición de la matriz
     * y después coloca las minas.
     */
    public void iniciarCasillas() {
        casillas = new Casillas[numFilas][numColumnas];

        // Recorre las filas y columnas para crear cada casilla.
        for (int fila = 0; fila < casillas.length; fila++) {
            for (int columna = 0; columna < casillas[fila].length; columna++) {
                casillas[fila][columna] = new Casillas(fila, columna);
            }
        }

        generarMinas();
    }

    /**
     * Coloca las minas en posiciones aleatorias.
     * Si la posición elegida ya tiene una mina, vuelve a elegir.
     */
    private void generarMinas() {
        int minasGeneradas = 0;

        while (minasGeneradas != numMinas) {
            int fila = (int) (Math.random() * casillas.length);
            int columna = (int) (Math.random() * casillas[0].length);

            // Solo coloca una mina si la casilla todavía está vacía.
            if (!casillas[fila][columna].isMina()) {
                casillas[fila][columna].setMina(true);
                minasGeneradas++;
            }
        }
    }

    /**
     * Comprueba si hay una mina en la posición indicada.
     *
     * @param fila fila que se quiere revisar
     * @param columna columna que se quiere revisar
     * @return true si hay una mina; false si no hay
     */
    public boolean tieneMina(int fila, int columna) {
        return casillas[fila][columna].isMina();
    }

    /**
     * Imprime el tablero en la consola:
     * un asterisco representa una mina y un cero una casilla vacía.
     */
    private void imprimirTablero() {
        for (int fila = 0; fila < casillas.length; fila++) {
            for (int columna = 0; columna < casillas[fila].length; columna++) {
                System.out.print(casillas[fila][columna].isMina() ? "*" : "0");
            }
            System.out.println();
        }
    }

    /**
     * Prueba la creación de un tablero de 7 filas,
     * 5 columnas y 5 minas en la consola.
     *
     * @param args argumentos de inicio
     */
    public static void main(String[] args) {
        TableroBuscaminas tablero = new TableroBuscaminas(7, 5, 5);
        tablero.imprimirTablero();
    }
}