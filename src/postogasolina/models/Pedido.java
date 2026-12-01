package postogasolina.models;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import postogasolina.interfaces.Bonificavel;
import postogasolina.interfaces.Vendavel;
import postogasolina.models.pessoa.Cliente;
import postogasolina.models.pessoa.Funcionario;

public class Pedido implements Bonificavel
{
    /** Pontos de fidelidade necessários para resgatar um bônus. */
    public static final int PONTOS_PARA_BONUS = 50;

    private static int proximoId = 1;

    private final int id;
    private final Cliente cliente;
    private final Funcionario funcionario;
    private final LocalDateTime dataCompra;
    private final List<ItemPedido> itens = new ArrayList<>();

    private BombaCombustivel bombaUtilizada;
    private double litrosAbastecidos;
    private double valorCombustivel;
    private Vendavel bonus;

    public Pedido(Cliente c, Funcionario f)
    {
        this.id = proximoId++;
        this.cliente = c;
        this.funcionario = f;
        this.dataCompra = LocalDateTime.now();
    }

    /**
     * Abastece na bomba (limitado ao volume disponível), congela o valor
     * com o preço vigente e credita pontos de fidelidade ao cliente.
     */
    public void registrarAbastecimento(BombaCombustivel bomba, double litros)
    {
        double litrosFornecidos = bomba.abastecer(litros);
        if (litrosFornecidos <= 0)
            return;

        this.bombaUtilizada = bomba;
        this.litrosAbastecidos += litrosFornecidos;
        this.valorCombustivel += litrosFornecidos * bomba.getPrecoPorLitro();

        cliente.adicionarPontos((int) (litrosFornecidos * PONTOS_POR_LITRO));
    }

    public void adicionarItem(Vendavel item, int quantidade)
    {
        if (item != null && quantidade > 0)
            itens.add(new ItemPedido(item, quantidade));
    }

    public double calcularValorCombustivel() { return valorCombustivel; }

    /** Soma combustível e itens; o bônus é gratuito e não entra no total. */
    public double calcularTotal()
    {
        double total = valorCombustivel;
        for (ItemPedido item : itens)
            total += item.calcularSubtotal();
        return total;
    }

    @Override
    public boolean direitoBonus()
    {
        return cliente.getPontosFidelidade() >= PONTOS_PARA_BONUS;
    }

    @Override
    public boolean aplicarBonus(Vendavel item)
    {
        if (item == null || bonus != null || !direitoBonus())
            return false;

        if (!cliente.resgatarPontos(PONTOS_PARA_BONUS))
            return false;

        this.bonus = item;
        return true;
    }

    public int getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public Funcionario getFuncionario() { return funcionario; }
    public LocalDateTime getDataCompra() { return dataCompra; }
    public BombaCombustivel getBombaUtilizada() { return bombaUtilizada; }
    public double getLitrosAbastecidos() { return litrosAbastecidos; }
    public Vendavel getBonus() { return bonus; }
    public List<ItemPedido> getItens() { return Collections.unmodifiableList(itens); }
}
