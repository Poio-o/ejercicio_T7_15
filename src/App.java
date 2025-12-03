public class App {
    public static void main(String[] args) throws Exception {
        int[] mesas = Arrays.creaArrayAleatorio(10, 4, 0);
        int grupo = 0;
        while (grupo != -1) {
            boolean colocado = false;
            System.out.println(Arrays.leerArray(mesas));
            System.out.println();
            grupo = Integer.parseInt(System.console().readLine("Cuanta gente es: "));
            for (int i = 0; i < mesas.length; i++) {
                if (Arrays.hayNumero(mesas, 0)) {
                    mesas[Arrays.primeraPosNumero(mesas, 0)] = grupo;
                    colocado = true;
                    break;
                } else if (grupo + mesas[i] <= 4) {
                    mesas[i] += grupo;
                    colocado = true;
                    break;
                }
            }
            if (!colocado) {
                System.out.println("No caben :c");
                System.out.println();
            }
        }
    }
}
