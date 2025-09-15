package Bridge;

public abstract class Notificacion {
    protected EnvioMensaje medioEnvio;

    public Notificacion(EnvioMensaje medioEnvio){
        this.medioEnvio=medioEnvio;
    }

    public abstract void notificar(String msg);
}
