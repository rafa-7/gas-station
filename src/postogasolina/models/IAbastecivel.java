package postogasolina.models;

public interface IAbastecivel
{
    public double abastecer(double litros);
    public double verificarVolume();
    public TipoCombustivel getTipoCombustivel();
}
