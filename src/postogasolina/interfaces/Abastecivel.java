package postogasolina.interfaces;
import postogasolina.enums.TipoCombustivel;

public interface Abastecivel
{
    public double abastecer(double litros);
    public double verificarVolume();
    public TipoCombustivel getTipoCombustivel();
}
