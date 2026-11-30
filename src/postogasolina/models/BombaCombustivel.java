package postogasolina.models;
import postogasolina.enums.TipoCombustivel;
import postogasolina.interfaces.Abastecivel;

public class BombaCombustivel implements Abastecivel
{
    private int id;
    private static int proximoId = 1;
    private double volumeAtual;
    private double capacidadeMaxima;

    public BombaCombustivel(TipoCombustivel tipo, double preco, double capacidade) {}

    public double abastecer (double litros) {}
    public double verificarVolume() {}
    public boolean nivelCritico() {}
    public void reporCombustivel (double litros) {}
    public void setPrecoPorLitro (double novoPreco) {}
    public TipoCombustivel getTipoCombustivel() {}
    public int getId() { return id; }

    
}