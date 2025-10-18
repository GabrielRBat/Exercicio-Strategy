public class CajadoArcano extends Arma {
    public CajadoArcano() {
        super("Cajado Arcano", TiposDeArma.CAJADO, 8, 25, 0, 0, 12);
    }

    @Override
    public void usar(Jogador atacante, Jogador alvo) {
        if (atacante.getMana() < custoMana) {
            System.out.println("Mana insuficiente para usar " + nome);
            return;
        }
        atacante.setMana(atacante.getMana() - custoMana);
        double dano = danoBase;
        if (Math.random() < 0.1) {
            dano *= 1.5;
            System.out.println("Ataque crítico!");
        }
        System.out.println(atacante.getNome() + " ataca " + alvo.getNome() + " com " + nome + " causando " + dano + " de dano!");
        alvo.tomarDano(dano);
        alvo.adicionarEfeito(new EfeitoStatus(EfeitoStatus.TiposEfeito.QUEIMADURA, 2, 10));
        System.out.println(alvo.getNome() + " está queimando!");
    }
}
