package postogasolina.enums;

public enum PorteVeiculo
{
    MOTO(0.7),
    HATCH(1.0),
    SEDAN(1.2),
    SUV_PICKUP(1.5);

    private final double multiplicadorTarifa;

    PorteVeiculo(double multiplicadorTarifa)
    {
        this.multiplicadorTarifa = multiplicadorTarifa;
    }

    public double getMultiplicadorTarifa() { return multiplicadorTarifa; }
}
