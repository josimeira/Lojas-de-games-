import java.util.ArrayList;
import java.util.List;

public class Carrinho {
    private List<Jogo> jogos;

    public Carrinho() {
        this.jogos = new ArrayList<>();
    }

    public void adicionarJogo(Jogo jogo) {
        jogos.add(jogo);
    }

    public double getTotal() {
        return jogos.stream().mapToDouble(Jogo::getPreco).sum();
    }

    public void limpar() {
        jogos.clear();
    }

    public List<Jogo> getJogos() {
        return jogos;
    }
}
