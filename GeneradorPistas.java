public class GeneradorPistas {

//metodo que contara las minas
//Recibirá una casilla y calculará cuántas minas tiene alrededor.

public int contarMinasVecinas(TableroBuscaminas tablero, int fila, int columna) {
    // contador de minas
int total = 0;

/*
 * df revisa las filas vecinas:
 * arriba, misma fila y abajo.
 *
 * dc revisa las columnas vecinas:
 * izquierda, misma columna y derecha.
 *
 * Ambos ciclos permiten revisar las 8 casillas
 * que rodean a la casilla seleccionada.
 */
  for (int df = -1; df <= 1; df++) {
     for (int dc = -1; dc <= 1; dc++) {

        // Evita contar la casilla actual, ya que solo queremos revisar las 8 casillas vecinas.
       if (df == 0 && dc == 0) {
       continue;
       }

        int fVecina = fila + df;
        int cVecina = columna + dc;


        if (
           fVecina >= 0 &&
           fVecina < tablero.numFilas &&
           cVecina >= 0 &&
           cVecina < tablero.numColumnas
        ) {

        //comprobar si la casilla vecina tiene mina    
       if (tablero.tieneMina(fVecina, cVecina)) {
         total++;

         
       }




}

     }
   } 
return total;
}

//sirve para calcular y guardar las pistas 
// numéricas de todo el tablero
public void generarPistas(TableroBuscaminas tablero) {

    //ciclos para recorrer todo el tablero
   for (int fila = 0; fila < tablero.numFilas; fila++) {
       for (int columna = 0; columna < tablero.numColumnas; columna++) {
          int minas = contarMinasVecinas(tablero, fila, columna);
          /*
          * Guarda en la casilla actual la cantidad de minas
          * que se encontraron alrededor.
          * Utiliza setMinasAlrededor() para almacenar la pista numérica.
         */
        tablero.casillas[fila][columna].setMinasAlrededor(minas);
       
        }
    }
}
}