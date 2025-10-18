public class ArcoElfico extends Arma {
    public ArcoElfico() {
        super("Arco Élfico", TiposDeArma.ARCO, 12, 15, 0, 8, 0);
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
        // Nota: Em batalhas com múltiplos inimigos, atingiria todos. Aqui, assume 1v1.
    }
}
