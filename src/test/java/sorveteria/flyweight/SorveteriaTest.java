package sorveteria.flyweight;

import org.junit.jupiter.api.Test;
import java.util.Arrays;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;

class SorveteriaTest {

    @Test
    void deveRetornarPedidos() {
        Sorveteria sorveteria = new Sorveteria();
        sorveteria.realizarPedido("João", "Chocolate");
        sorveteria.realizarPedido("Maria", "Morango");
        sorveteria.realizarPedido("Pedro", "Chocolate");
        sorveteria.realizarPedido("Ana", "Baunilha");

        List<String> saida = Arrays.asList(
                "Pedido{cliente='João', sabor='Chocolate'}",
                "Pedido{cliente='Maria', sabor='Morango'}",
                "Pedido{cliente='Pedro', sabor='Chocolate'}",
                "Pedido{cliente='Ana', sabor='Baunilha'}");

        assertEquals(saida, sorveteria.obterPedidos());
    }

    @Test
    void deveRetornarTotalSabores() {
        Sorveteria sorveteria = new Sorveteria();
        sorveteria.realizarPedido("João", "Chocolate");
        sorveteria.realizarPedido("Maria", "Morango");
        sorveteria.realizarPedido("Pedro", "Chocolate");
        sorveteria.realizarPedido("Ana", "Baunilha");

        // Embora tenhamos 4 pedidos, apenas 3 objetos Sabor devem existir (Chocolate é compartilhado)
        assertEquals(3, SaborFactory.getTotalSabores());
    }
}