package postogasolina.interfaces;

public interface Bonificavel 
{
    static int PONTOS_LITRO = 1;
    public boolean direitoBonus();
    public boolean aplicarBonus(Vendavel item);
}