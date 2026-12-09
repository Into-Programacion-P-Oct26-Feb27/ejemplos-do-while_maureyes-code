/*
Que se genere una solución que permita presenta lo siguiente, con una sola cadena
acumuladora

1
2
3
4
5
6
7
8
9
10

Y presente la suma
 */
package ejemplos02;

/**
 *
 * @author reroes
 */
public class Ejemplo01 {

    public static void main(String[] args) {
        int contador = 1;
        int suma = 0;
        String informe= "";
        do {
           //informe=String.format("%s%d\n", informe,contador );
           //informe=String.format("%d\n",contador);
           suma= suma+contador;
            contador = contador + 1;
        } while (contador <= 10); 
        informe=String.format("%sLa suma es: %d\n",informe ,suma);
        System.out.printf("%s\n", informe);
    }

}
/*
1)En la linea 31, se guarda los datos, por la variable informe que almacena, por eso
en la salida sale la cadena de los valores q fue tomando el contador.
2)En la linea 32, se va sobre escribiendo, en la salida sale 10 porque solo se 
remplazo el numero del contador y no se guardo.
*/