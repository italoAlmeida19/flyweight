package sorveteria.flyweight;

import java.util.ArrayList;
import java.util.List;

public class Sorveteria {

    private List<Pedido> pedidos = new ArrayList<>();

    public void realizarPedido(String nomeCliente, String nomeSabor) {
        Sabor sabor = SaborFactory.getSabor(nomeSabor);
        Pedido pedido = new Pedido(nomeCliente, sabor);
        pedidos.add(pedido);
    }

    public List<String> obterPedidos() {
        List<String> saida = new ArrayList<>();
        for (Pedido pedido : this.pedidos) {
            saida.add(pedido.obterDetalhes());
        }
        return saida;
    }
}