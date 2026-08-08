import Interfaces.Ligavel;

public class Lampada implements Ligavel{
    private boolean isLigado;
    private String comodo;

    public Lampada(String comodo){
        this.comodo = comodo;
    }

    public String get_comodo(){ return this.comodo; }

    /// Funções da interface
    @Override
    public void ligar(){ this.isLigado = true; }

    @Override
    public void desligar(){ this.isLigado = false; }

    @Override
    public boolean estaLigado(){ return this.isLigado; }
}
