package Delivery;

public class Mercado extends Pedidos {

    public Mercado(String numPedido, String nomeCliente, double distEntrega, double valorItem) {
        super(numPedido, nomeCliente, distEntrega, valorItem);
    }

    @Override
    public double valorPedido() {
        double total = 0;

        return total += super.getValorItem() + (2 * super.getDistEntrega()) + (super.getValorItem() * 0.05);
    }
    
}
