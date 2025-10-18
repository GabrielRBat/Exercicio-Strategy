public class AdagaSombria extends Arma {
    public AdagaSombria() {
        super("Adaga Sombria", TiposDeArma.ADAGA, 10, 10, 0, 12, 0);
    }

    @Override
    public void usar(Jogador atacante, Jogador alvo) {
        if (atacante.getMana() < custoMana) {
            System.out.println("Mana insuficiente para usar " + nome);
            return;
        }
        atacante.setMana(atacante.getMana() - custoMana);
        double dano = danoBase;
        if (alvo.isDesprevenido()) {
            dano *= 3;
            System.out.println("Ataque furtivo!");
        }
        if (Math.random() < 0.1) {
            dano *= 1.5;
            System.out.println("Ataque crítico!");
        }
        System.out.println(atacante.getNome() + " ataca " + alvo.getNome() + " com " + nome + " causando " + dano + " de dano!");
        alvo.tomarDano(dano);
    }
}
