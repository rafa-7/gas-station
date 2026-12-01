package postogasolina.models;

import postogasolina.enums.PorteVeiculo;

public class Veiculo
{
    private final String placa;
    private final String modelo;
    private final PorteVeiculo porte;

    public Veiculo(String placa, String modelo, PorteVeiculo porte)
    {
        this.placa = placa;
        this.modelo = modelo;
        this.porte = porte;
    }

    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public PorteVeiculo getPorte() { return porte; }

    @Override
    public String toString()
    {
        return modelo + " (" + placa + ", porte " + porte + ")";
    }
}
