package Decorator;

public class HD extends PlanDeSuscripcionDecorador{
    public HD(PlanBasico plan){
        super(plan);
    }

    @Override
    public String descripcion(){
        return plan.descripcion() + " + HD ";
    }

    @Override
    public double costo(){
        return plan.costo() + 500.0;
    }
}
