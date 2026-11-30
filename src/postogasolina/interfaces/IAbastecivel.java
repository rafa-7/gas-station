package postogasolina.interfaces;
import postogasolina.enums.TipoCombustivel;

public interface IAbastecivel
{
    public double abastecer(double litros);
    public double verificarVolume();
    public TipoCombustivel getTipoCombustivel();
}
