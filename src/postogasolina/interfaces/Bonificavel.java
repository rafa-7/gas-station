package postogasolina.interfaces;

public interface Bonificavel
{
    int PONTOS_POR_LITRO = 1;

    boolean direitoBonus();
    boolean aplicarBonus(Vendavel item);
}
