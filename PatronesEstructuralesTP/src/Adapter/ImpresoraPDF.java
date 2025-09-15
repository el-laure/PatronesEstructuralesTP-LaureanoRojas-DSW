package Adapter;

public class ImpresoraPDF implements Impresion{
    private ImpresionAdapter adaptador;

    @Override
    public void imprimir(String tipoArchivo, String nombreArchivo){
        String formato = tipoArchivo.toLowerCase();
        if (formato.equals("pdf")) {
            System.out.println("Imprimendo el archivo " + nombreArchivo + " en formato PDF");
        } else {
            adaptador = new ImpresionAdapter();
            adaptador.imprimir(tipoArchivo, nombreArchivo);
        }
    }
}
