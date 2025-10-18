import java.util.*;

public class Guerreiro extends Classe {
    public Guerreiro() {
        super("Guerreiro", 15, 8, 5, 120, 50,
              new HashSet<>(Arrays.asList(TiposDeArma.ESPADA, TiposDeArma.MACHADO)));
    }

    @Override
    public double modificarDanoRecebido(double dano) {
        return dano * 0.8;
    }
}
