package postogasolina.models;

public enum TipoLavagem 
{
    SIMPLES,
    COMPLETA,
    HIGIENIZACAO_INTERNA,
    POLIMENTO;

    private double precoBase;
    private int duracaoMinutos;

    public double getPrecoBase() { return precoBase; }
    public int getDuracaoMinutos() { return duracaoMinutos; }

}