public class Museo {
    private static ObraArte[] obras = new ObraArte[100];
    private static int contador = 0;

    public static void agregarObra(ObraArte obra) {
        if (contador < obras.length) {
            obras[contador++] = obra;
        }
    }

    public static void listarObras() {
        for (int i = 0; i < contador; i++) {
            System.out.println(obras[i]);
        }
    }

    public static ObraArte buscarPorCodigo(int codigo) {
        for (int i = 0; i < contador; i++) {
            if (obras[i].getCodigo() == codigo) {
                return obras[i];
            }
        }
        return null;
    }

    public static void eliminarPorCodigo(int codigo) {
        for (int i = 0; i < contador; i++) {
            if (obras[i].getCodigo() == codigo) {
                obras[i] = obras[--contador];
                obras[contador] = null;
                break;
            }
        }
    }

    public static ObraArte[] getObras() {
        return obras;
    }

    public static int getContador() {
        return contador;
    }
}
