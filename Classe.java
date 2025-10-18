import java.util.*;

public abstract class Classe {
    protected final String nome;
    protected final int forcaBase;
    protected final int destrezaBase;
    protected final int inteligenciaBase;
    protected final double vidaBase;
    protected final double manaBase;
    protected final Set<TiposDeArma> tiposDeArmasPermitidas;

    protected Classe(String nome,
                     int forcaBase,
                     int destrezaBase,
                     int inteligenciaBase,
                     double vidaBase,
                     double manaBase,
                     Set<TiposDeArma> tiposDeArmasPermitidas) {
        this.nome = nome;
        this.forcaBase = forcaBase;
        this.destrezaBase = destrezaBase;
        this.inteligenciaBase = inteligenciaBase;
        this.vidaBase = vidaBase;
        this.manaBase = manaBase;
        this.tiposDeArmasPermitidas = Collections.unmodifiableSet(tiposDeArmasPermitidas);
    }

    public String getNome() { return nome; }
    public int getForcaBase() { return forcaBase; }
    public int getDestrezaBase() { return destrezaBase; }
    public int getInteligenciaBase() { return inteligenciaBase; }
    public double getVidaBase() { return vidaBase; }
    public double getManaBase() { return manaBase; }

    public boolean podeUsarArma(Arma arma) {
        if (!tiposDeArmasPermitidas.contains(arma.getTipo())) {
            return false;
        }
        if (forcaBase < arma.getRequisitoForca()) {
            return false;
        }
        if (destrezaBase < arma.getRequisitoDestreza()) {
            return false;
        }
        if (inteligenciaBase < arma.getRequisitoInteligencia()) {
            return false;
        }
        return true;
    }

    public double modificarDanoRecebido(double dano) {
        return dano;
    }

    public void aoFimDoTurno(Jogador jogador) {
        // Implementação padrão: nada
    }
}
