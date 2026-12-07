
import processing.core.PApplet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class buscaminas extends PApplet {

    // Cantidad de filas y columnas.
    private final int TOTAL_FILAS = 7;
    private final int TOTAL_COLUMNAS = 5;

    // Espacio del título.
    private final float ESPACIO_TITULO = 70;

    // Lista que guarda las casillas.
    private List<HashMap<String, Object>> quadList;

    // Tablero que guarda las minas.
    private boolean[][] tableroMina;

    // Indica si el jugador perdió.
    private boolean perdiste = false;

    // Medidas de las casillas.
    private float ancho = 75;
    private float alto = 55;
    private float radio = 6;
    private float separacion = 10;

    // Posición del tablero.
    private float offsetX;
    private float offsetY;

    // Configuración de la ventana.
    public void settings() {
        size(600, 600);
    }

    // Preparar el juego.
    public void setup() {

        surface.setTitle("Buscaminas");

        // Crear tablero y colocar 5 minas.
        tableroMina = new boolean[TOTAL_FILAS][TOTAL_COLUMNAS];

        int minasColocadas = 0;

        while (minasColocadas < 5) {

            int filaMina = (int) random(TOTAL_FILAS);
            int columnaMina = (int) random(TOTAL_COLUMNAS);

            if (!tableroMina[filaMina][columnaMina]) {

                tableroMina[filaMina][columnaMina] = true;
                minasColocadas++;
            }
        }

        // Calcular tamaño del tablero.
        float anchoTablero =
            TOTAL_COLUMNAS * ancho + (TOTAL_COLUMNAS - 1) * separacion;

        float altoTablero =
            TOTAL_FILAS * alto + (TOTAL_FILAS - 1) * separacion;

        // Centrar tablero.
        offsetX = (width - anchoTablero) / 2;

        offsetY = ESPACIO_TITULO
            + (height - ESPACIO_TITULO - altoTablero) / 2;

        quadList = new ArrayList<HashMap<String, Object>>();

        // Crear todas las casillas.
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

    // Dibujar el juego.
    @Override
    public void draw() {

        background(230, 241, 248);

        // Dibujar las casillas.
        int i = 0;

        while (i < quadList.size()) {

            HashMap<String, Object> casilla = quadList.get(i);

            drawQuad(casilla);

            i++;
        }

        // Dibujar título.
        fill(30, 60, 80);
        textAlign(CENTER, CENTER);
        textSize(32);
        text("Buscaminas", width / 2, 35);

        // MOSTRAR MENSAJE CUANDO EL JUGADOR PIERDE.
        if (perdiste) {

            fill(200, 40, 40);
            textAlign(CENTER, CENTER);
            textSize(24);

            text("PERDISTE :(", width / 2, 65);
        }
    }

    // Crear una casilla.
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

    // Dibujar una casilla.
    public void drawQuad(HashMap<String, Object> casilla) {

        float x = (Float) casilla.get("x");
        float y = (Float) casilla.get("y");

        float anchoCasilla = (Float) casilla.get("width");
        float altoCasilla = (Float) casilla.get("height");

        float curva = (Float) casilla.get("radius");

        boolean seleccionada = (Boolean) casilla.get("selected");

        int fila = (Integer) casilla.get("fila");
        int columna = (Integer) casilla.get("columna");

        // Comprobar si tiene una mina.
        boolean hayMina = tableroMina[fila][columna];

        // Elegir color.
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

        // Mostrar asterisco si contiene una mina.
        if (seleccionada && hayMina) {

            fill(255);
            textAlign(CENTER, CENTER);
            textSize(24);

            text("*",
                x + anchoCasilla / 2,
                y + altoCasilla / 2
            );
        }

        // MOSTRAR CANTIDAD DE MINAS ALREDEDOR.
        else if (seleccionada) {

            int minasCerca = contarMinasVecinas(fila, columna);

            fill(255);
            textAlign(CENTER, CENTER);
            textSize(24);

            text(minasCerca,
                x + anchoCasilla / 2,
                y + altoCasilla / 2
            );
        }
    }

    // Comprobar si el mouse está encima de una casilla.
    public boolean isMouseOver(HashMap<String, Object> casilla) {

        float x = (Float) casilla.get("x");
        float y = (Float) casilla.get("y");

        float anchoCasilla = (Float) casilla.get("width");
        float altoCasilla = (Float) casilla.get("height");

        boolean dentroX = mouseX >= x && mouseX <= x + anchoCasilla;
        boolean dentroY = mouseY >= y && mouseY <= y + altoCasilla;

        return dentroX && dentroY;
    }

    // Buscar una casilla por fila y columna.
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

    // CONTAR MINAS EN LAS 8 CASILLAS VECINAS.
    public int contarMinasVecinas(int fila, int columna) {

        int total = 0;

        for (int df = -1; df <= 1; df++) {

            for (int dc = -1; dc <= 1; dc++) {

                // No contar la casilla seleccionada.
                if (df == 0 && dc == 0) {
                    continue;
                }

                int fVecina = fila + df;
                int cVecina = columna + dc;

                // Comprobar que esté dentro del tablero.
                if (
                    fVecina >= 0 &&
                    fVecina < TOTAL_FILAS &&
                    cVecina >= 0 &&
                    cVecina < TOTAL_COLUMNAS
                ) {

                    if (tableroMina[fVecina][cVecina]) {

                        total++;
                    }
                }
            }
        }

        return total;
    }

    // Detectar cuando se selecciona una casilla.
    @Override
    public void mouseClicked() {

        // No permitir seguir jugando después de perder.
        if (perdiste) {
            return;
        }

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

    // Revelar casilla y expandir si no tiene minas.
    public void revelarCasilla(int fila, int columna) {

        // Comprobar límites del tablero.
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

        // Comprobar si ya fue revelada.
        boolean yaRevelada = (Boolean) casilla.get("selected");

        if (yaRevelada) {
            return;
        }

        casilla.put("selected", true);

        // DETECTAR SI EL JUGADOR SELECCIONÓ UNA MINA.
        if (tableroMina[fila][columna]) {

            perdiste = true;

            return;
        }

        // Contar minas alrededor.
        int minasCerca = contarMinasVecinas(fila, columna);

        // Expandir si no hay minas alrededor.
        if (minasCerca == 0) {

            for (int df = -1; df <= 1; df++) {

                for (int dc = -1; dc <= 1; dc++) {

                    if (df != 0 || dc != 0) {

                        revelarCasilla(
                            fila + df,
                            columna + dc
                        );
                    }
                }
            }
        }
    }

    // Iniciar programa.
    public static void main(String[] args) {

        PApplet.main(buscaminas.class.getName());
    }
}
