package postogasolina.enums;

public enum TipoLavagem
{
    SIMPLES(30.0, 30),
    COMPLETA(60.0, 60),
    HIGIENIZACAO_INTERNA(120.0, 120),
    POLIMENTO(200.0, 180);

    private final double precoBase;
    private final int duracaoMinutos;

    TipoLavagem(double precoBase, int duracaoMinutos)
    {
        this.precoBase = precoBase;
        this.duracaoMinutos = duracaoMinutos;
    }

    public double getPrecoBase() { return precoBase; }
    public int getDuracaoMinutos() { return duracaoMinutos; }
}
