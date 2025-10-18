public class Main {
    public static void main(String[] args) {
        // Exemplo de uso
        Classe classeGuerreiro = new Guerreiro();
        Arma espada = new EspadaLonga();
        Jogador jogador1 = new Jogador("Guerreiro1", classeGuerreiro, espada);

        Classe classeMago = new Mago();
        Arma cajado = new CajadoArcano();
        Jogador jogador2 = new Jogador("Mago1", classeMago, cajado);

        // Exemplo de troca de arma
        Arma machado = new MachadoDeGuerra();
        jogador1.trocarArma(machado);

        Batalha batalha = new Batalha(jogador1, jogador2);
        batalha.iniciar();
    }
}