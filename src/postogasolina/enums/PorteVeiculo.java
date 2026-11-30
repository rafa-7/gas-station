package postogasolina.enums;

public enum PorteVeiculo 
{
    MOTO,
    HATCH,
    SEDAN,
    SUV_PICKUP;

    private double multiplicadorTarifa;
    public double getMultiplicadorTarifa() { return multiplicadorTarifa; }
}