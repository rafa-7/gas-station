package postogasolina.models.unidade;

import java.util.ArrayList;
import java.util.List;

import postogasolina.enums.StatusOrdem;
import postogasolina.enums.TipoLavagem;
import postogasolina.models.Veiculo;

public class LavaJato extends UnidadeNegocio
{
    private final int capacidadeBoxes;
    private int boxesOcupados;
    private final List<OrdemServico> filaServicos = new ArrayList<>();

    public LavaJato(String nome, int capacidadeBoxes)
    {
        super(nome);
        this.capacidadeBoxes = capacidadeBoxes;
    }

    /** Cria a ordem com status AGUARDANDO; ela entra na fila até haver box livre. */
    public OrdemServico agendarLavagem(Veiculo veiculo, TipoLavagem tipo)
    {
        OrdemServico ordem = new OrdemServico(veiculo, tipo);
        filaServicos.add(ordem);
        return ordem;
    }

    /** Inicia a próxima ordem AGUARDANDO se houver box livre; null caso contrário. */
    public OrdemServico iniciarProximaLavagem()
    {
        if (boxesOcupados >= capacidadeBoxes)
            return null;

        for (OrdemServico ordem : filaServicos)
        {
            if (ordem.getStatus() == StatusOrdem.AGUARDANDO)
            {
                ordem.iniciar();
                boxesOcupados++;
                return ordem;
            }
        }
        return null;
    }

    public void finalizarLavagem(int idOrdem)
    {
        for (OrdemServico ordem : filaServicos)
        {
            if (ordem.getId() == idOrdem && ordem.getStatus() == StatusOrdem.EM_EXECUCAO)
            {
                ordem.concluir();
                boxesOcupados--;
                return;
            }
        }
    }

    public int getTamanhoFila()
    {
        int aguardando = 0;
        for (OrdemServico ordem : filaServicos)
            if (ordem.getStatus() == StatusOrdem.AGUARDANDO)
                aguardando++;
        return aguardando;
    }

    @Override
    public double calcularFaturamento()
    {
        double total = 0.0;
        for (OrdemServico ordem : filaServicos)
            if (ordem.getStatus() == StatusOrdem.CONCLUIDA)
                total += ordem.getPreco();
        return total;
    }

    public int getCapacidadeBoxes() { return capacidadeBoxes; }
    public int getBoxesOcupados() { return boxesOcupados; }
}
