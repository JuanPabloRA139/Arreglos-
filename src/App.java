public class App {

    public static void main(String[] args) throws Exception {
        int[][] numeros = {
            {2, 5, 0, 1},
            {5, 1, 9, 5},
            {9, 5, 2, 8},
            {4, 0, 0, 4},
            {7, 5, 1, 2}};

        int suma = 0;

        for (int[] fila : numeros) {
            for (int num : fila) {
                suma += num;
            }
        } 

        System.out.println("La suma es: "+suma);
        
        
    }

}
