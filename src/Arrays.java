public interface Arrays {
    public static int[] creaArray(int longitud) {
        int[] array = new int[longitud];
        return array;
    }

    public static int[] creaArrayAleatorio(int longitud, int max, int min) {
        int[] array = creaArray(longitud);
        for (int i = 0; i < longitud; i++) {
            array[i] = (int) (Math.random() * (max - min + 1)) + min;
        }
        return array;
    }

    @SuppressWarnings("ManualArrayToCollectionCopy")
    public static int[] copiarArray(int[] array) {
        int[] copia = creaArray(array.length);
        for (int i = 0; i < copia.length; i++) {
            copia[i] = array[i];
        }
        return copia;
    }

    public static int[] potenciaArray(int[] array, int potencia) {
        int[] copia = copiarArray(array);
        for (int i = 0; i < copia.length; i++) {
            copia[i] = Math.powExact(copia[i], potencia);
        }
        return copia;
    }

    public static String leerArray(int[] array) {
        String texto = "";
        for (int i = 0; i < array.length; i++) {
            texto += array[i] + " ";
        }
        return texto;
    }

    public static boolean hayNumero(int[] array, int num) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == num) {
                return true;
            }
        }
        return false;
    }

    public static int primeraPosNumero(int[] array, int num) {
        for (int i = 0; i < array.length; i++) {
            if (array[i] == num) {
                return i;
            }
        }
        return -1;
    }

}
