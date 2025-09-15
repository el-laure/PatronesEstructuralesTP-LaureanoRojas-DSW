package Bridge;

public class Email implements EnvioMensaje{
    @Override
    public String enviar(){
        return "-Notificación enviada por email-";
    }
}
