/**
 * Representa una casilla del tablero de Buscaminas.
 * Guarda su posición y si contiene una mina.
 */
public class Casillas {
    // Posición de esta casilla dentro del tablero.
    private int posFila;
    private int posColumna;
    /**
    * Guarda la cantidad de minas que hay alrededor de esta casilla.
    * Este valor se utiliza como pista numérica cuando se revela la casilla.
    */
     private int minasAlrededor;

    // Es true si la casilla tiene una mina.
    private boolean mina;

    /**
     * Crea una casilla en la fila y columna indicadas.
     *
     * @param posFila fila de la casilla
     * @param posColumna columna de la casilla
     */
    public Casillas(int posFila, int posColumna) {
        this.posFila = posFila;
        this.posColumna = posColumna;
    }

    /**
     * Devuelve la fila donde está la casilla.
     *
     * @return número de fila
     */
    public int getPosFila() {
        return posFila;
    }

    /**
     * Cambia la fila de la casilla.
     *
     * @param posFila nueva fila
     */
    public void setPosFila(int posFila) {
        this.posFila = posFila;
    }

    /**
     * Devuelve la columna donde está la casilla.
     *
     * @return número de columna
     */
    public int getPosColumna() {
        return posColumna;
    }

    /**
     * Cambia la columna de la casilla.
     *
     * @param posColumna nueva columna
     */
    public void setPosColumna(int posColumna) {
        this.posColumna = posColumna;
    }

    /**
     * Indica si esta casilla contiene una mina.
     *
     * @return true si tiene una mina; false si no tiene
     */
    public boolean isMina() {
        return mina;
    }

    /**
     * Cambia el estado de la mina en esta casilla.
     *
     * @param mina true para colocar una mina; false para quitarla
     */
    public void setMina(boolean mina) {
        this.mina = mina;
    }


    /**
    * Guarda la cantidad de minas que hay alrededor de la casilla.
   */
    public void setMinasAlrededor(int minasAlrededor) {
    this.minasAlrededor = minasAlrededor;
     }
 
     /**
     * Obtiene la cantidad de minas que hay alrededor de la casilla.
     */
    public int getMinasAlrededor() {
    return minasAlrededor;
    }


}