package Decorator;

public abstract class PlanDeSuscripcionDecorador implements Suscripcion{
    protected PlanBasico plan;

    public PlanDeSuscripcionDecorador(PlanBasico plan){
        this.plan=plan;
    }

    @Override
    public String descripcion(){
        return plan.descripcion();
    }

    @Override
    public double costo(){
        return plan.costo();
    }
}
