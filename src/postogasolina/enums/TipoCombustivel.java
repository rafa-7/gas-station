package postogasolina.models;

public enum TipoCombustivel 
{
    GASOLINA_COMUM("Gasolina comum"),
    GASOLINA_ADITIVADA("Gasolina aditivada"),
    ETANOL("Etanol"),
    DIESEL_S500("Diesel S500"),
    DIESEL_S10("Diesel S10");

    private final String descricao;

    TipoCombustivel(String descricao)
    {
        this.descricao = descricao;
    }

    public String getDescricao() { return descricao; }
}