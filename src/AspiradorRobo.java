import Interfaces.Ligavel;
import Interfaces.Recarregavel;

public class AspiradorRobo implements Ligavel, Recarregavel{
    private boolean isLigado;
    private int nivelBateria;


    public AspiradorRobo(int nivelBateria){ this.nivelBateria = nivelBateria;}

    /// Funções da interface

    @Override
    public void ligar(){ this.isLigado = true; }

    @Override
    public void desligar(){ this.isLigado = false; }

    @Override
    public boolean estaLigado(){ return this.isLigado; }

    @Override
    public void recarregar(int minutos){
        if(minutos > 0){
            if(minutos + this.nivelBateria > 100) this.nivelBateria = 100;
            else this.nivelBateria = this.nivelBateria + minutos;
        }else{
            System.out.println("Tempo de carregamento inválido!");
        }
    }

    @Override
    public int getNivelBateria(){ return this.nivelBateria; }
}
