import processing.core.PApplet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Dibuja el tablero de Buscaminas con Processing
 * y consulta TableroBuscaminas para mostrar las minas.
 */
public class buscaminas extends PApplet {

    // El tablero visual tendrá 7 filas y 5 columnas.
    private final int TOTAL_FILAS = 7;
    private final int TOTAL_COLUMNAS = 5;

    // Objeto encargado de generar las pistas numéricas.
   GeneradorPistas generadorPistas;


    


    // Espacio libre entre el título y el tablero.
    private final float ESPACIO_TITULO = 70;

    // Lista con los datos visuales de cada casilla.
    private List<HashMap<String, Object>> quadList;

    // Tablero que guarda cuáles casillas tienen minas.
    private TableroBuscaminas tableroMina;

    

    // Medidas y apariencia de las casillas.
    private float ancho = 75;
    private float alto = 55;
    private float radio = 6;
    private float separacion = 10;

    // Punto desde donde empieza a dibujarse el tablero.
    private float offsetX;
    private float offsetY;

    /**
     * Define el tamaño de la ventana de Processing.
     */
    public void settings() {
        size(600, 600);
    }

    /**
     * Prepara la ventana, crea el tablero con minas
     * y guarda la posición de cada casilla visual.
     */
    public void setup() {
        surface.setTitle("Buscaminas");

        // Crea un tablero de 7 filas, 5 columnas y 5 minas.
        tableroMina = new TableroBuscaminas(
            TOTAL_FILAS,
            TOTAL_COLUMNAS,
            5
        );

        // Crea el objeto encargado de generar las pistas numéricas.
        generadorPistas = new GeneradorPistas();

        // Calcula y guarda las pistas numéricas de todas las casillas.
        generadorPistas.generarPistas(tableroMina);

        // Calcula el espacio total que ocuparán las casillas.
        float anchoTablero =
            TOTAL_COLUMNAS * ancho + (TOTAL_COLUMNAS - 1) * separacion;

        float altoTablero =
            TOTAL_FILAS * alto + (TOTAL_FILAS - 1) * separacion;

        // Centra el tablero dentro de la ventana.
        offsetX = (width - anchoTablero) / 2;

        offsetY = ESPACIO_TITULO
            + (height - ESPACIO_TITULO - altoTablero) / 2;

        quadList = new ArrayList<HashMap<String, Object>>();

        // Recorre las posiciones y crea las casillas visuales.
        int fila = 0;

        while (fila < TOTAL_FILAS) {
            int columna = 0;

            while (columna < TOTAL_COLUMNAS) {
                float x = offsetX + columna * (ancho + separacion);
                float y = offsetY + fila * (alto + separacion);

                HashMap<String, Object> nuevaCasilla =
                    createQuad(x, y, ancho, alto, radio, fila, columna);

                quadList.add(nuevaCasilla);
                columna++;
            }

            fila++;
        }
    }

    /**
     * Dibuja el fondo, todas las casillas y el título.
     */
    @Override
    public void draw() {
        background(230, 241, 248);

        // Dibuja cada casilla guardada en la lista.
        int i = 0;

        while (i < quadList.size()) {
            HashMap<String, Object> casilla = quadList.get(i);
            drawQuad(casilla);
            i++;
        }

        // Dibuja el título en la parte superior.
        fill(30, 60, 80);
        textAlign(CENTER, CENTER);
        textSize(32);
        text("Buscaminas", width / 2, 35);
    }

    /**
     * Crea los datos de una casilla visual y guarda
     * también su fila y columna para consultar las minas.
     *
     * @param x posición horizontal
     * @param y posición vertical
     * @param width ancho de la casilla
     * @param height alto de la casilla
     * @param radius curva de las esquinas
     * @param fila fila de la casilla en el tablero
     * @param columna columna de la casilla en el tablero
     * @return mapa con las propiedades de la casilla
     */
    public HashMap<String, Object> createQuad(
        float x,
        float y,
        float width,
        float height,
        float radius,
        int fila,
        int columna
    ) {
        HashMap<String, Object> casilla = new HashMap<String, Object>();

        casilla.put("x", x);
        casilla.put("y", y);
        casilla.put("width", width);
        casilla.put("height", height);
        casilla.put("radius", radius);
        casilla.put("selected", false);
        casilla.put("fila", fila);
        casilla.put("columna", columna);

        return casilla;
    }

    /**
     * Dibuja una casilla. Si fue seleccionada y tiene mina,
     * la pinta de rojo y muestra un asterisco.
     *
     * @param casilla datos visuales de la casilla
     */
    public void drawQuad(HashMap<String, Object> casilla) {
        float x = (Float) casilla.get("x");
        float y = (Float) casilla.get("y");
        float anchoCasilla = (Float) casilla.get("width");
        float altoCasilla = (Float) casilla.get("height");
        float curva = (Float) casilla.get("radius");

        boolean seleccionada = (Boolean) casilla.get("selected");
        int fila = (Integer) casilla.get("fila");
        int columna = (Integer) casilla.get("columna");

        // Consulta al tablero si esta posición tiene una mina.
        boolean hayMina = tableroMina.tieneMina(fila, columna);

        // El color depende de si está seleccionada,
        // si contiene una mina o si el cursor está encima.
        if (seleccionada && hayMina) {
            fill(200, 40, 40);
        } else if (seleccionada) {
            fill(36, 99, 145);
        } else if (isMouseOver(casilla)) {
            fill(22, 96, 125);
        } else {
            fill(34, 139, 87);
        }

        rect(x, y, anchoCasilla, altoCasilla, curva);

        // Muestra el asterisco si se seleccionó una casilla con mina.
        if (seleccionada && hayMina) {
            fill(255);
            textAlign(CENTER, CENTER);
            textSize(24);
            text("*", x + anchoCasilla / 2, y + altoCasilla / 2);
        }
    
       // Muestra el número de minas alrededor si la casilla no tiene mina.
       if (seleccionada && !hayMina) {
       int numero = tableroMina.casillas[fila][columna].getMinasAlrededor();

        if (numero > 0) {
        fill(255);
        textAlign(CENTER, CENTER);
        textSize(24);
        text(numero, x + anchoCasilla / 2, y + altoCasilla / 2);
    }
}
    
    }

    /**
     * Comprueba si el cursor está dentro de una casilla.
     *
     * @param casilla datos visuales de la casilla
     * @return true si el cursor está dentro; false si está fuera
     */
    public boolean isMouseOver(HashMap<String, Object> casilla) {
        float x = (Float) casilla.get("x");
        float y = (Float) casilla.get("y");
        float anchoCasilla = (Float) casilla.get("width");
        float altoCasilla = (Float) casilla.get("height");

        boolean dentroX = mouseX >= x && mouseX <= x + anchoCasilla;
        boolean dentroY = mouseY >= y && mouseY <= y + altoCasilla;

        return dentroX && dentroY;
    }



/**
 * Busca en la lista visual la casilla que corresponde a una fila y columna.
 *
 * @param fila fila buscada
 * @param columna columna buscada
 * @return el HashMap de esa casilla o null si no existe
 */
public HashMap<String, Object> buscarCasilla(int fila, int columna) {
    int i = 0;

    while (i < quadList.size()) {
        HashMap<String, Object> casilla = quadList.get(i);
        int fCasilla = (Integer) casilla.get("fila");
        int cCasilla = (Integer) casilla.get("columna");

        if (fCasilla == fila && cCasilla == columna) {
            return casilla;
        }

        i++;
    }

    return null;
}

/**
 * Cuenta cuantas minas hay en las 8 casillas vecinas.
 *
 * @param fila fila de la casilla actual
 * @param columna columna de la casilla actual
 * @return cantidad de minas alrededor
 */
public int contarMinasVecinas(int fila, int columna) {
    int total = 0;

    for (int df = -1; df <= 1; df++) {
        for (int dc = -1; dc <= 1; dc++) {
            if (df == 0 && dc == 0) {
                continue;
            }

            int fVecina = fila + df;
            int cVecina = columna + dc;

            if (
                fVecina >= 0 &&
                fVecina < TOTAL_FILAS &&
                cVecina >= 0 &&
                cVecina < TOTAL_COLUMNAS
            ) {
                if (tableroMina.tieneMina(fVecina, cVecina)) {
                    total++;
                }
            }
        }
    }

    return total;
}

/**
     * Revela la casilla sobre la que se hace clic izquierdo
     * y expande si no tiene minas vecinas.
     */
    @Override
    public void mouseClicked() {
        if (mouseButton == LEFT) {
            int i = 0;

            while (i < quadList.size()) {
                HashMap<String, Object> casilla = quadList.get(i);

                if (isMouseOver(casilla)) {
                    int fila = (Integer) casilla.get("fila");
                    int columna = (Integer) casilla.get("columna");
                    revelarCasilla(fila, columna);
                    break;
                }

                i++;
            }
        }
    }

    /**
     * Revela una casilla y, si no tiene minas alrededor,
     * abre de forma recursiva las casillas vecinas.
     *
     * @param fila fila de la casilla en el tablero
     * @param columna columna de la casilla en el tablero
     */
    public void revelarCasilla(int fila, int columna) {
        if (
            fila < 0 ||
            fila >= TOTAL_FILAS ||
            columna < 0 ||
            columna >= TOTAL_COLUMNAS
        ) {
            return;
        }

        HashMap<String, Object> casilla = buscarCasilla(fila, columna);
        if (casilla == null) {
            return;
        }

        boolean yaRevelada = (Boolean) casilla.get("selected");
        if (yaRevelada) {
            return;
        }

        casilla.put("selected", true);

        if (tableroMina.tieneMina(fila, columna)) {
            return;
        }

        int minasCerca = contarMinasVecinas(fila, columna);

        if (minasCerca == 0) {
            for (int df = -1; df <= 1; df++) {
                for (int dc = -1; dc <= 1; dc++) {
                    if (df != 0 || dc != 0) {
                        revelarCasilla(fila + df, columna + dc);
                    }
                }
            }
        }
    }

    /**
     * Inicia el programa visual de Processing.
     *
     * @param args argumentos de inicio
     */
    public static void main(String[] args) {
        PApplet.main(buscaminas.class.getName());
    }
}