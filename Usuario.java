public class Usuario {
    private String nome;
    private double saldo;
    private Carrinho carrinho;

    public Usuario(String nome, double saldo) {
        this.nome = nome;
        this.saldo = saldo;
        this.carrinho = new Carrinho();
    }

    public String getNome() {
        return nome;
    }

    public double getSaldo() {
        return saldo;
    }

    public void adicionarSaldo(double valor) {
        saldo += valor;
    }

    public void debitarSaldo(double valor) throws Exception {
        if (valor > saldo) {
            throw new Exception("Saldo insuficiente!");
        }
        saldo -= valor;
    }

    public Carrinho getCarrinho() {
        return carrinho;
    }
}
