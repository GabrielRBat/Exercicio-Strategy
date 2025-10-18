public class Lanca extends Arma {
    // Extensão: Nova arma com efeito único
    public Lanca() {
        super("Lança", TiposDeArma.LANCA, 14, 0, 10, 5, 0);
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
        if (Math.random() < 0.2) {
            dano *= 2;
            System.out.println("Golpe penetrante! Dano dobrado.");
        }
        System.out.println(atacante.getNome() + " ataca " + alvo.getNome() + " com " + nome + " causando " + dano + " de dano!");
        alvo.tomarDano(dano);
    }
}
