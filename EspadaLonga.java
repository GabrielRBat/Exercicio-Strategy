public class EspadaLonga extends Arma {
    public EspadaLonga() {
        super("Espada Longa", TiposDeArma.ESPADA, 15, 0, 10, 0, 0);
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
        if (Math.random() < 0.3) {
            alvo.adicionarEfeito(new EfeitoStatus(EfeitoStatus.TiposEfeito.SANGRAMENTO, 3, 5));
            System.out.println(alvo.getNome() + " está sangrando!");
        }
    }
}
