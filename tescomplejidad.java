public class TestComplejidad {
    public static void main(String[] args) {
        int[] array = {5, 2, 8, 1, 9, 3};
        int objetivo = 8;

        System.out.println("=== COMPLEJIDAD TEMPORAL ===");
        int resultadoLineal = ComplejidadTemporal.sumaLineal(array);
        System.out.println("Suma lineal O(n): " + resultadoLineal);

        int resultadoBinario = ComplejidadTemporal.busquedaBinaria(array, objetivo);
        System.out.println("Búsqueda binaria O(log n): " + resultadoBinario);

        System.out.println("\n=== EFICIENCIA FIBONACCI ===");
        int n = 10;
        System.out.println("Fibonacci iterativo O(n): " + EficienciaAlgoritmos.Fibonacci.fibIterativo(n));
        System.out.println("Fibonacci memoization O(n): " + EficienciaAlgoritmos.Fibonacci.fibMemoization(n));
        System.out.println("Fibonacci exponencial O(2ⁿ): " + EficienciaAlgoritmos.Fibonacci.fibExponencial(n));

        System.out.println("\n=== ANÁLISIS DE CASOS ===");
        EficienciaAlgoritmos.AnalisisCasos.algoritmoAdaptativo(array);
    }
}