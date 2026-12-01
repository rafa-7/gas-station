package postogasolina.models;

import postogasolina.interfaces.Vendavel;

public class ItemPedido
{
    private final Vendavel itemVendavel;
    private final int quantidade;

    /** Preço congelado no momento da compra (rastreabilidade de preços). */
    private final double precoUnitarioRegistrado;

    public ItemPedido(Vendavel item, int quantidade)
    {
        this.itemVendavel = item;
        this.quantidade = quantidade;
        this.precoUnitarioRegistrado = item.getPreco();
    }

    public double calcularSubtotal()
    {
        return precoUnitarioRegistrado * quantidade;
    }

    public Vendavel getItemVendavel() { return itemVendavel; }
    public int getQuantidade() { return quantidade; }
    public double getPrecoUnitarioRegistrado() { return precoUnitarioRegistrado; }

    @Override
    public String toString()
    {
        return String.format("%dx %s - R$ %.2f",
                quantidade, itemVendavel.getDescricao(), calcularSubtotal());
    }
}
