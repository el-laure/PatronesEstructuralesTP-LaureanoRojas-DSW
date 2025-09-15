package Decorator;

public class UltraHD extends PlanDeSuscripcionDecorador{
    public UltraHD(PlanBasico plan){
        super(plan);
    }

    @Override
    public String descripcion(){
        return plan.descripcion() + " + UltraHD ";
    }

    @Override
    public double costo(){
        return plan.costo() + 1000.0;
    }
}
