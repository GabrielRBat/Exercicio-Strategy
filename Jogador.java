import java.util.*;

public class Jogador {
    private String nome;
    private int pontos;
    private Classe classe;
    private Arma arma;
    private double vida;
    private double mana;
    private boolean desprevenido = true;
    private List<EfeitoStatus> efeitos = new ArrayList<>();

    public Jogador(String nome, Classe classe, Arma arma) {
        this.nome = nome;
        this.classe = classe;
        this.arma = arma;
        this.pontos = 0;
        this.vida = classe.getVidaBase();
        this.mana = classe.getManaBase();
    }

    public void atacar(Jogador alvo) {
        System.out.println(nome + " ataca usando " + arma.getNome() + "!");
        arma.usar(this, alvo);
    }

    public void trocarArma(Arma novaArma) {
        if (classe.podeUsarArma(novaArma)) {
            this.arma = novaArma;
            System.out.println(nome + " agora está usando " + novaArma.getNome());
        } else {
            System.out.println(classe.getNome() + " não pode usar " + novaArma.getNome());
        }
    }

    public void tomarDano(double dano) {
        double danoFinal = classe.modificarDanoRecebido(dano);
        vida -= danoFinal;
        if (vida < 0) vida = 0;
        if (danoFinal > 0) desprevenido = false;
        System.out.println(nome + " recebeu " + danoFinal + " de dano! Vida restante: " + vida);
        if (vida == 0) {
            System.out.println(nome + " foi derrotado!");
        }
    }

    public void adicionarEfeito(EfeitoStatus efeito) {
        efeitos.add(efeito);
    }

    public boolean temEfeito(EfeitoStatus.TiposEfeito tipo) {
        for (EfeitoStatus e : efeitos) {
            if (e.getTipo() == tipo && e.getDuracao() > 0) {
                return true;
            }
        }
        return false;
    }

    public void tickEfeitos() {
        for (EfeitoStatus e : efeitos) {
            if (e.getDuracao() > 0) {
                if (e.getTipo() == EfeitoStatus.TiposEfeito.SANGRAMENTO || e.getTipo() == EfeitoStatus.TiposEfeito.QUEIMADURA) {
                    tomarDano(e.getValor());
                    System.out.println(nome + " sofre de " + e.getTipo() + " tomando " + e.getValor() + " de dano!");
                }
                // Atordoado é verificado separadamente, sem dano no tick
                e.decrementarDuracao();
            }
        }
        efeitos.removeIf(e -> e.getDuracao() <= 0);
    }

    public String getNome() {
        return nome;
    }

    public int getPontos() {
        return pontos;
    }

    public void addPontos(int pontos) {
        this.pontos += pontos;
    }

    public Classe getClasse() {
        return classe;
    }

    public Arma getArma() {
        return arma;
    }

    public double getVida() {
        return vida;
    }

    public void setVida(double vida) {
        this.vida = vida;
    }

    public double getMana() {
        return mana;
    }

    public void setMana(double mana) {
        this.mana = mana;
    }

    public boolean isDesprevenido() {
        return desprevenido;
    }
}
