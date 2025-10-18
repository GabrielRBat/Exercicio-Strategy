public class MachadoDeGuerra extends Arma {
    public MachadoDeGuerra() {
        super("Machado de Guerra", TiposDeArma.MACHADO, 18, 5, 15, 0, 0);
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
        if (Math.random() < 0.25) {
            alvo.adicionarEfeito(new EfeitoStatus(EfeitoStatus.TiposEfeito.ATORDOADO, 1, 0));
            System.out.println(alvo.getNome() + " está atordoado!");
        }
    }
}
