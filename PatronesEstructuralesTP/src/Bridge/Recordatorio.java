package Bridge;

public class Recordatorio extends Notificacion{
    public Recordatorio(EnvioMensaje envio){
        super(envio);
    }

    @Override
    public void notificar(String msg){
        System.out.println("-RECORDATORIO-");
        System.out.println(msg);
        System.out.println(medioEnvio.enviar());
        System.out.println("");
    }
}
