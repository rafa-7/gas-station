package postogasolina.models.unidade;

import java.time.LocalDateTime;

import postogasolina.enums.StatusOrdem;
import postogasolina.enums.TipoLavagem;
import postogasolina.interfaces.Vendavel;
import postogasolina.models.Veiculo;

public class OrdemServico implements Vendavel
{
    private static int proximoId = 1;

    private final int id;
    private final Veiculo veiculo;
    private final TipoLavagem servico;
    private StatusOrdem status;
    private LocalDateTime dataHoraEntrada;
    private LocalDateTime dataHoraSaida;

    public OrdemServico(Veiculo veiculo, TipoLavagem tipo)
    {
        this.id = proximoId++;
        this.veiculo = veiculo;
        this.servico = tipo;
        this.status = StatusOrdem.AGUARDANDO;
        this.dataHoraEntrada = LocalDateTime.now();
    }

    public void iniciar()
    {
        if (status == StatusOrdem.AGUARDANDO)
            status = StatusOrdem.EM_EXECUCAO;
    }

    public void concluir()
    {
        if (status == StatusOrdem.EM_EXECUCAO)
        {
            status = StatusOrdem.CONCLUIDA;
            dataHoraSaida = LocalDateTime.now();
        }
    }

    public void cancelar()
    {
        if (status != StatusOrdem.CONCLUIDA)
            status = StatusOrdem.CANCELADA;
    }

    @Override
    public String getDescricao()
    {
        return "Lavagem " + servico + " - " + veiculo.getModelo() + " (" + veiculo.getPlaca() + ")";
    }

    /** Preço base do serviço multiplicado pela tarifa do porte do veículo. */
    @Override
    public double getPreco()
    {
        return servico.getPrecoBase() * veiculo.getPorte().getMultiplicadorTarifa();
    }

    public int getId() { return id; }
    public StatusOrdem getStatus() { return status; }
    public Veiculo getVeiculo() { return veiculo; }
    public TipoLavagem getServico() { return servico; }
    public LocalDateTime getDataHoraEntrada() { return dataHoraEntrada; }
    public LocalDateTime getDataHoraSaida() { return dataHoraSaida; }
}
