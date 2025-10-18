import java.util.*;

public class Paladino extends Classe {
    // Extensão: Personagem híbrido
    public Paladino() {
        super("Paladino", 12, 6, 12, 100, 100,
              new HashSet<>(Arrays.asList(TiposDeArma.ESPADA, TiposDeArma.CAJADO, TiposDeArma.LANCA)));
    }

    @Override
    public void aoFimDoTurno(Jogador jogador) {
        jogador.setVida(jogador.getVida() + 5);
        System.out.println(jogador.getNome() + " recebe Cura Sagrada: +5 de vida.");
    }
}
