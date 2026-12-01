package postogasolina.models;

import postogasolina.enums.TipoCombustivel;
import postogasolina.interfaces.Abastecivel;

public class BombaCombustivel implements Abastecivel
{
    private static final double PERCENTUAL_NIVEL_CRITICO = 0.10;
    private static int proximoId = 1;

    private final int id;
    private final TipoCombustivel tipo;
    private double precoPorLitro;
    private double volumeAtual;
    private final double capacidadeMaxima;

    public BombaCombustivel(TipoCombustivel tipo, double preco, double capacidade)
    {
        this.id = proximoId++;
        this.tipo = tipo;
        this.precoPorLitro = preco;
        this.capacidadeMaxima = capacidade;
        this.volumeAtual = capacidade;
    }

    /**
     * Libera combustível da bomba, limitado ao volume disponível.
     * @return os litros efetivamente abastecidos.
     */
    @Override
    public double abastecer(double litros)
    {
        if (litros <= 0)
            return 0.0;

        double litrosFornecidos = Math.min(litros, volumeAtual);
        volumeAtual -= litrosFornecidos;
        return litrosFornecidos;
    }

    @Override
    public double verificarVolume() { return volumeAtual; }

    public boolean nivelCritico()
    {
        return volumeAtual <= capacidadeMaxima * PERCENTUAL_NIVEL_CRITICO;
    }

    public void reporCombustivel(double litros)
    {
        if (litros <= 0)
            return;

        volumeAtual = Math.min(volumeAtual + litros, capacidadeMaxima);
    }

    public void setPrecoPorLitro(double novoPreco)
    {
        if (novoPreco > 0)
            this.precoPorLitro = novoPreco;
    }

    @Override
    public TipoCombustivel getTipoCombustivel() { return tipo; }

    public double getPrecoPorLitro() { return precoPorLitro; }
    public double getCapacidadeMaxima() { return capacidadeMaxima; }
    public int getId() { return id; }

    @Override
    public String toString()
    {
        return String.format("Bomba %d - %s (R$ %.2f/L, %.1f/%.1f L)",
                id, tipo.getDescricao(), precoPorLitro, volumeAtual, capacidadeMaxima);
    }
}
