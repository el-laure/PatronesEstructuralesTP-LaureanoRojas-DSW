package Decorator;

public class PlanBasico implements Suscripcion{
    @Override
    public String descripcion(){
        return "Plan básico del servicio de Streaming";
    }

    @Override
    public double costo(){
        return 1000.0;
    }
}
