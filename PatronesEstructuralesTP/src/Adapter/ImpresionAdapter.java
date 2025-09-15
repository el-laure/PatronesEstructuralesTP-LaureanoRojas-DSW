package Adapter;

public class ImpresionAdapter implements Impresion{
    private ImpresoraTexto impresoraTexto;

    public ImpresionAdapter(){
        impresoraTexto = new ImpresoraTexto();
    }

    @Override
    public void imprimir(String tipoArchivo, String nombreArchivo){
        String formato = tipoArchivo.toLowerCase();
        if (formato.equals("txt")){
            impresoraTexto.imprimirTexto(nombreArchivo);
        } else {
            throw new FormatoNoSoportadoExcepcion("El formato ingresado no es soportado");
        }
    }
}
