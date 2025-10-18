public class Batalha {
    private Jogador jogador1;
    private Jogador jogador2;

    public Batalha(Jogador jogador1, Jogador jogador2) {
        this.jogador1 = jogador1;
        this.jogador2 = jogador2;
    }

    public void iniciar() {
        int turno = 0;
        while (jogador1.getVida() > 0 && jogador2.getVida() > 0) {
            turno++;
            System.out.println("\nTurno " + turno);
            realizarTurno(jogador1, jogador2);
            if (jogador2.getVida() > 0) {
                realizarTurno(jogador2, jogador1);
            }
        }
        Jogador vencedor = (jogador1.getVida() > 0) ? jogador1 : jogador2;
        vencedor.addPontos(10);
        System.out.println(vencedor.getNome() + " venceu a batalha e ganhou 10 pontos!");
    }

    private void realizarTurno(Jogador atacante, Jogador alvo) {
        if (atacante.temEfeito(EfeitoStatus.TiposEfeito.ATORDOADO)) {
            System.out.println(atacante.getNome() + " está atordoado e perde o turno!");
        } else {
            atacante.atacar(alvo);
        }
        atacante.tickEfeitos();
        atacante.getClasse().aoFimDoTurno(atacante);
    }
}
