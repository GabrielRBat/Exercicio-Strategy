import java.util.*;

public class Arqueiro extends Classe {
    public Arqueiro() {
        super("Arqueiro", 8, 15, 7, 90, 80,
              new HashSet<>(Arrays.asList(TiposDeArma.ARCO, TiposDeArma.ADAGA)));
    }

    @Override
    public double modificarDanoRecebido(double dano) {
        if (Math.random() < 0.25) {
            System.out.println("Esquiva! Nenhum dano recebido.");
            return 0;
        }
        return dano;
    }
}
