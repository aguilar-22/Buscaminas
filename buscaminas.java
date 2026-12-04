import processing.core.PApplet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/**
 * Muestra un tablero de 35 casillas con Processing.
 * Las casillas cambian de color al pasar el mouse o hacer clic.
 */
public class buscaminas extends PApplet {

    private final int TOTAL_FILAS = 7;
    private final int TOTAL_COLUMNAS = 5;

    // Espacio reservado para el título encima del tablero.
    private final float ESPACIO_TITULO = 70;

    // Guarda las propiedades de todas las casillas.
    private List<HashMap<String, Object>> quadList;

    // Medidas y apariencia de las casillas.
    private float ancho = 75;
    private float alto = 55;
    private float radio = 6;
    private float separacion = 10;

    // Coordenada inicial del tablero.
    private float offsetX;
    private float offsetY;

    /**
     * Define el tamaño de la ventana.
     */
    public void settings() {
        size(600, 600);
    }

    /**
     * Configura el título, centra el tablero y crea las 35 casillas.
     */
    public void setup() {
        surface.setTitle("Buscaminas");

        // Calcula el ancho y alto total que ocupará el tablero.
        float anchoTablero =
            TOTAL_COLUMNAS * ancho + (TOTAL_COLUMNAS - 1) * separacion;

        float altoTablero =
            TOTAL_FILAS * alto + (TOTAL_FILAS - 1) * separacion;

        // Centra el tablero horizontalmente.
        offsetX = (width - anchoTablero) / 2;

        // Centra el tablero debajo del espacio reservado para el título.
        offsetY = ESPACIO_TITULO
            + (height - ESPACIO_TITULO - altoTablero) / 2;

        quadList = new ArrayList<HashMap<String, Object>>();

        int fila = 0;
        int contador = 0;

        // Recorre las filas para crear las casillas.
        while (fila < TOTAL_FILAS) {
            int columna = 0;

            // Recorre las columnas y calcula la posición de cada casilla.
            while (columna < TOTAL_COLUMNAS) {
                float x = offsetX + columna * (ancho + separacion);
                float y = offsetY + fila * (alto + separacion);

                HashMap<String, Object> nuevaCasilla =
                    createQuad(x, y, ancho, alto, radio);

                quadList.add(nuevaCasilla);

                contador++;
                columna++;
            }

            fila++;
        }
    }

    /**
     * Dibuja el fondo, las casillas y el título en cada cuadro de animación.
     */
    @Override
    public void draw() {
        // Fondo azul claro, en lugar del gris.
        background(230, 241, 248);

        int i = 0;

        // Dibuja todas las casillas.
        while (i < quadList.size()) {
            HashMap<String, Object> casilla = quadList.get(i);
            drawQuad(casilla);
            i++;
        }

        // Dibuja el título centrado en la parte superior de la ventana.
        fill(30, 60, 80);
        textAlign(CENTER, CENTER);
        textSize(32);
        text("Buscaminas", width / 2, 35);
    }

    /**
     * Crea una casilla y guarda su posición, tamaño y estado.
     *
     * @param x posición horizontal de la casilla
     * @param y posición vertical de la casilla
     * @param width ancho de la casilla
     * @param height alto de la casilla
     * @param radius curva de las esquinas
     * @return mapa con las propiedades de la casilla
     */
    public HashMap<String, Object> createQuad(
        float x, float y, float width, float height, float radius) {

        HashMap<String, Object> casilla = new HashMap<String, Object>();

        casilla.put("x", x);
        casilla.put("y", y);
        casilla.put("width", width);
        casilla.put("height", height);
        casilla.put("radius", radius);
        casilla.put("selected", false);

        return casilla;
    }

    /**
     * Dibuja una casilla con un color según su estado.
     *
     * @param casilla mapa con las propiedades de la casilla
     */
    public void drawQuad(HashMap<String, Object> casilla) {
        float x = (Float) casilla.get("x");
        float y = (Float) casilla.get("y");
        float anchoCasilla = (Float) casilla.get("width");
        float altoCasilla = (Float) casilla.get("height");
        float curva = (Float) casilla.get("radius");
        boolean seleccionada = (Boolean) casilla.get("selected");

        // El color cambia si está seleccionada o si el mouse está encima.
        if (seleccionada) {
            fill(36, 99, 145);       // Azul para una casilla seleccionada.
        } else if (isMouseOver(casilla)) {
            fill(22, 96, 125);       // Azul oscuro al pasar el mouse.
        } else {
            fill(34, 139, 87);       // Verde para una casilla normal.
        }

        rect(x, y, anchoCasilla, altoCasilla, curva);
    }

    /**
     * Comprueba si el cursor está dentro de una casilla.
     *
     * @param casilla mapa con la posición y el tamaño de la casilla
     * @return true si el mouse está dentro; false si está afuera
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
     * Cambia el estado de la casilla cuando se hace clic izquierdo.
     */
    @Override
    public void mouseClicked() {
        if (mouseButton == LEFT) {
            int i = 0;

            while (i < quadList.size()) {
                HashMap<String, Object> casilla = quadList.get(i);

                if (isMouseOver(casilla)) {
                    boolean estadoActual = (Boolean) casilla.get("selected");
                    casilla.put("selected", !estadoActual);
                }

                i++;
            }
        }
    }

    /**
     * Inicia el programa de Processing.
     *
     * @param args argumentos de inicio
     */
    public static void main(String[] args) {
        PApplet.main(buscaminas.class.getName());
    }
}