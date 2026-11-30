package postogasolina.models.unidade;
import postogasolina.models.Veiculo;
import postogasolina.models.unidade.UnidadeNegocio;
import postogasolina.enums.*;

class LavaJato extends UnidadeNegocio 
{
    private int capacidadeBoxes;
    private int boxesOcupados;

    public LavaJato (String nome, int capacidadeBoxes)
    {
        this.nome = nome;
        this.capacidadeBoxes = capacidadeBoxes;
    }

    public OrdemServico agendarLavagem (Veiculo veiculo, TipoLavagem tipo) {}
    public OrdemServico iniciarProximaLavagem() {}
    public void finalizarLavagem (int idOrdem) {}
    public int getTamanhoFila() {}
    public double calcularFaturamento() {}
}