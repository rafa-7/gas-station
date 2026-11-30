package postogasolina.interfaces;

public interface IBonificavel 
{
    static int PONTOS_LITRO = 1;
    public boolean direitoBonus();
    public boolean aplicarBonus(IVendavel item);
}