import java.util.*;

public class Mago extends Classe {
    public Mago() {
        super("Mago", 5, 7, 18, 70, 150,
              new HashSet<>(Arrays.asList(TiposDeArma.CAJADO, TiposDeArma.ADAGA)));
    }

    @Override
    public void aoFimDoTurno(Jogador jogador) {
        jogador.setMana(jogador.getMana() + 10);
        System.out.println(jogador.getNome() + " regenera 10 de mana.");
    }
}
