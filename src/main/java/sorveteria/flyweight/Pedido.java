package sorveteria.flyweight;

public class Pedido {

    private String nomeCliente;
    private Sabor sabor;

    public Pedido(String nomeCliente, Sabor sabor) {
        this.nomeCliente = nomeCliente;
        this.sabor = sabor;
    }

    public String obterDetalhes() {
        return "Pedido{cliente='" + this.nomeCliente + "', sabor='" + sabor.getNome() + "'}";
    }
}