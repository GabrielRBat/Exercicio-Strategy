public class EfeitoStatus {
    public enum TiposEfeito {
        SANGRAMENTO,
        QUEIMADURA,
        ATORDOADO
    }

    private TiposEfeito tipo;
    private int duracao;
    private double valor;

    public EfeitoStatus(TiposEfeito tipo, int duracao, double valor) {
        this.tipo = tipo;
        this.duracao = duracao;
        this.valor = valor;
    }

    public TiposEfeito getTipo() {
        return tipo;
    }

    public int getDuracao() {
        return duracao;
    }

    public void decrementarDuracao() {
        duracao--;
    }

    public double getValor() {
        return valor;
    }
}
