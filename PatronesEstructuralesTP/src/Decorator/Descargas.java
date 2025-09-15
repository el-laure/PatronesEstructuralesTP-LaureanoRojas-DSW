package Decorator;

public class Descargas extends PlanDeSuscripcionDecorador{
    public Descargas(PlanBasico plan){
        super(plan);
    }

    @Override
    public String descripcion(){
        return plan.descripcion() + " + Descargas Offline ";
    }

    @Override
    public double costo(){
        return plan.costo() + 700.0;
    }
}
