import Interfaces.Ligavel;

public class Televisao implements Ligavel{
    private boolean isLigado;
    private String marca;

    public Televisao(String marca){
        this.marca = marca;
    }

    public String get_marca(){ return this.marca; }

    /// Funções da interface
    @Override
    public void ligar(){ this.isLigado = true; }

    @Override
    public void desligar(){ this.isLigado = false; }

    @Override
    public boolean estaLigado(){ return this.isLigado; }
}
