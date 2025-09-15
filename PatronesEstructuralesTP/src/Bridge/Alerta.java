package Bridge;

public class Alerta extends Notificacion{
    public Alerta(EnvioMensaje envio){
        super(envio);
    }

    @Override
    public void notificar(String msg){
        System.out.println("-ALERTA-");
        System.out.println(msg);
        System.out.println(medioEnvio.enviar());
        System.out.println("");
    }
}
