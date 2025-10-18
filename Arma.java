public abstract class Arma {
    protected String nome;
    protected TiposDeArma tipo;
    protected double danoBase;
    protected double custoMana;
    protected int requisitoForca;
    protected int requisitoDestreza;
    protected int requisitoInteligencia;

    public Arma(String nome, TiposDeArma tipo, double danoBase, double custoMana,
                int requisitoForca, int requisitoDestreza, int requisitoInteligencia) {
        this.nome = nome;
        this.tipo = tipo;
        this.danoBase = danoBase;
        this.custoMana = custoMana;
        this.requisitoForca = requisitoForca;
        this.requisitoDestreza = requisitoDestreza;
        this.requisitoInteligencia = requisitoInteligencia;
    }

    public String getNome() { return nome; }
    public TiposDeArma getTipo() { return tipo; }
    public double getDanoBase() { return danoBase; }
    public double getCustoMana() { return custoMana; }
    public int getRequisitoForca() { return requisitoForca; }
    public int getRequisitoDestreza() { return requisitoDestreza; }
    public int getRequisitoInteligencia() { return requisitoInteligencia; }

    public abstract void usar(Jogador atacante, Jogador alvo);
}
