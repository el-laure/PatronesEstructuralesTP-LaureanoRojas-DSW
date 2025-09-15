package Bridge;

public class Promocion extends Notificacion{
    public Promocion(EnvioMensaje envio){
        super(envio);
    }

    @Override
    public void notificar(String msg){
        System.out.println("-PROMOCIÓN-");
        System.out.println(msg);
        System.out.println(medioEnvio.enviar());
        System.out.println("");
    }
}
