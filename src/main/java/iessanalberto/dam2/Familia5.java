package iessanalberto.dam2;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.*;

import static java.lang.IO.println;

/**********************************************************************************************************************************************
 *   APLICACIÓN: "Familia5"                                                                                                                   *
 **********************************************************************************************************************************************
 *   PROGRAMACIÓN DE SERVICIOS Y PROCESOS 2DAM  -  Eclipse IDE for Java Developers v2021-09 (4.21.0)                                          *
 **********************************************************************************************************************************************
 *   @author  S.García                                                                                                                        *
 *   @version 1.1 - Impresión hora inicial y final para comparar tiempo ejecución en función de candidatos e hilos                            *
 *            1.0 - Versión inicial del algoritmo.                                                                                            *
 *   @since 14OCT2025                                                                                                                       *
 *            16OCT2023                                                                                                                       *
 **********************************************************************************************************************************************
 *   COMENTARIOS:                                                                                                                             *
 *        - Muestra por pantalla aquellos números tal que son divisibles por 5 y cuya suma de dígitos sea también divisible por 5.            *
 *        - Ejemplo básico de ThreadPoolExecutor, Executors y Callable().                                                                     *
 *        - Usa una clase anidada (nexted class) para facilitar la modificación que se hará en la siguiente versión.                          *
 **********************************************************************************************************************************************/
public class Familia5 {
    public static final String TEXTO_A_CONTAR = "En un lugar de la Mancha, de cuyo nombre no quiero acordarme, no ha mucho tiempo que vivía un hidalgo de los de lanza en astillero, adarga antigua, rocín flaco y galgo corredor. Una olla de algo más vaca que carnero, salpicón las más noches, duelos y quebrantos los sábados, lentejas los viernes, algún palomino de añadidura los domingos, consumían las tres partes de su hacienda. El resto della concluían sayo de velarte, calzas de velludo para las fiestas con sus pantuflos de lo mismo, los días de entre semana se honraba con su vellori de lo más fino. Tenía en su casa una ama que pasaba de los cuarenta, y una sobrina que no llegaba a los veinte, y un mozo de campo y plaza, que así ensillaba el rocín como tomaba la podadera. Frisaba la edad de nuestro hidalgo con los cincuenta años, era de complexión recia, seco de carnes, enjuto de rostro; gran madrugador y amigo de la caza. Quieren decir que tenía el sobrenombre de Quijada o Quesada (que en esto hay alguna diferencia en los autores que deste caso escriben), aunque por conjeturas verosímiles se deja entender que se llama Quijana; pero esto importa poco a nuestro cuento; basta que en la narración dél no se salga un punto de la verdad. Es, pues, de saber, que este sobredicho hidalgo, los ratos que estaba ocioso (que eran los más del año) se daba a leer libros de caballerías con tanta afición y gusto, que olvidó casi de todo punto el ejercicio de la caza, y aun la administración de su hacienda; y llegó a tanto su curiosidad y desatino en esto, que vendió muchas hanegas de tierra de sembradura, para comprar libros de caballerías en que leer; y así llevó a su casa todos cuantos pudo haber dellos; y de todos ningunos le parecían tan bien como los que compuso el famoso Feliciano de Silva: porque la claridad de su prosa, y aquellas intrincadas razones suyas, le parecían de perlas; y más cuando llegaba a leer aquellos requiebros y cartas de desafío, donde en muchas partes hallaba escrito: la razón de la sinrazón que a mi razón se hace, de tal manera mi razón enflaquece, que con razón me quejo de la vuestra fermosura, y también cuando leía: los altos cielos que de vuestra divinidad divinamente con las estrellas se fortifican, y os hacen merecedora del merecimiento que merece la vuestra grandeza";
    public static final int NUMERO_HILOS = 3;   // Probar con 300 hilos...
    public static final String[] TEXTO_POR_PALABRAS = TEXTO_A_CONTAR.split(" ");         // ...y 999_999 candidatos para ver los diferentes tiempos de ejecución.



    public static void main(String[] args) {

        ThreadPoolExecutor l_Executor = (ThreadPoolExecutor) Executors.newFixedThreadPool(NUMERO_HILOS);
        CuentaVocal l_TareaA = null;
        CuentaVocal l_TareaE = null;
        CuentaVocal l_TareaI = null;
        CuentaVocal l_TareaO = null;
        CuentaVocal l_TareaU = null;
        List<CuentaVocal> l_ListaTareasA = new ArrayList<CuentaVocal>();
        List<CuentaVocal> l_ListaTareasE = new ArrayList<CuentaVocal>();
        List<CuentaVocal> l_ListaTareasI = new ArrayList<CuentaVocal>();
        List<CuentaVocal> l_ListaTareasO = new ArrayList<CuentaVocal>();
        List<CuentaVocal> l_ListaTareasU = new ArrayList<CuentaVocal>();
        List<Future<Integer>> l_ListaResultadosA = null;
        List<Future<Integer>> l_ListaResultadosE = null;
        List<Future<Integer>> l_ListaResultadosI = null;
        List<Future<Integer>> l_ListaResultadosO = null;
        List<Future<Integer>> l_ListaResultadosU = null;
        Future<Integer> l_ResultadoA = null;
        Future<Integer> l_ResultadoE = null;
        Future<Integer> l_ResultadoI = null;
        Future<Integer> l_ResultadoO = null;
        Future<Integer> l_ResultadoU = null;
        int l_Contador = 0;
        int l_VocalesMaximas = 0;
        int l_PalabraConMasVocales = 0;
        long l_TiempoInicial = System.currentTimeMillis();
        int l_VocalesTotales = 0;


            for (l_Contador = 0; l_Contador < TEXTO_POR_PALABRAS.length; l_Contador++) {
                l_TareaA = new CuentaVocal(TEXTO_POR_PALABRAS[l_Contador], 'A');
                l_ListaTareasA.add(l_TareaA);
                l_TareaE = new CuentaVocal(TEXTO_POR_PALABRAS[l_Contador], 'E');
                l_ListaTareasE.add(l_TareaE);
                l_TareaI = new CuentaVocal(TEXTO_POR_PALABRAS[l_Contador], 'I');
                l_ListaTareasI.add(l_TareaI);
                l_TareaO = new CuentaVocal(TEXTO_POR_PALABRAS[l_Contador], 'O');
                l_ListaTareasO.add(l_TareaO);
                l_TareaU = new CuentaVocal(TEXTO_POR_PALABRAS[l_Contador], 'U');
                l_ListaTareasU.add(l_TareaU);
            }


        // Creamos las tareas (objetos de ambas clases instrumentales) y las añadimos a las listas de tareas respectivas.


        try {
            // Le decimos al gestor de tareas que las tareas de las colecciones ya son elegibles, recogemos los resultados en sendas colecciones, y apagamos el ejecutor.
            l_ListaResultadosA = l_Executor.invokeAll(l_ListaTareasA);
            l_ListaResultadosE = l_Executor.invokeAll(l_ListaTareasE);
            l_ListaResultadosI = l_Executor.invokeAll(l_ListaTareasI);
            l_ListaResultadosO = l_Executor.invokeAll(l_ListaTareasO);
            l_ListaResultadosU = l_Executor.invokeAll(l_ListaTareasU);
            l_Executor.shutdown();
println(l_ListaResultadosA.size());
            // Recuperamos uno a uno los resultados de cada tarea acabada correctamente y los mostramos.
            for (l_Contador = 0; l_Contador < l_ListaResultadosA.size(); l_Contador++) {
                l_ResultadoA = l_ListaResultadosA.get(l_Contador);
                l_ResultadoE = l_ListaResultadosE.get(l_Contador);
                l_ResultadoI = l_ListaResultadosI.get(l_Contador);
                l_ResultadoO = l_ListaResultadosO.get(l_Contador);
                l_ResultadoU = l_ListaResultadosU.get(l_Contador);
                try {
                    // Debido a que los resultados son Future, recuperamos su valor con get() para asegurarnos de que éstos ya existen.
                    // Si el número tiene un true en ambas listas, es un Familia5 y lo imprimimos.
                    int l_SumaVocales = l_ResultadoA.get() + l_ResultadoE.get() + l_ResultadoI.get() + l_ResultadoO.get() + l_ResultadoU.get();
                    if (l_SumaVocales > l_VocalesMaximas) {
                        l_VocalesMaximas = l_SumaVocales;
                        l_PalabraConMasVocales = l_Contador;
                    }
                } catch (InterruptedException | ExecutionException p_Excepcion) {
                    System.out.println("ERROR: Ha fallado un get() con error: " + p_Excepcion);
                }
            }
        } catch (InterruptedException p_Excepcion) {
            System.out.println("ERROR: Ha fallado el invoke() con error: " + p_Excepcion);
        }
        println("La palabra con más vocales tiene " +l_VocalesMaximas+ " vocales y es la palabra " + TEXTO_POR_PALABRAS[l_PalabraConMasVocales]);

        // Imprimir el tiempo de ejecución para comprobar rendimiento en función del número de candidatos y de hilos.
        System.out.println("Tiempo de ejecución: " + (System.currentTimeMillis() - l_TiempoInicial) + "ms\r");

    }   // main()


}   // Familia5.


class CuentaVocal implements Callable<Integer> {
    private String a_Palabra;
    private char a_Vocal;
    public CuentaVocal(String p_Palabra, char p_Vocal) {
        a_Palabra = p_Palabra;
        a_Vocal = p_Vocal;
    }
    @Override
    public Integer call() throws Exception {
        int l_NumeroVocales = 0;
        for (int l_Contador = 0; l_Contador< a_Palabra.length(); l_Contador++){
        if (a_Palabra.charAt(l_Contador) == a_Vocal || a_Palabra.charAt(l_Contador) == a_Vocal+32) {
            l_NumeroVocales++;
        }
        }
        return l_NumeroVocales;
    }
}
