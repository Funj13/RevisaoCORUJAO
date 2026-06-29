package Delivery;

public class Comida extends Pedidos{

    public Comida(String numPedido, String nomeCliente, double distEntrega, double valorItem) {
        super(numPedido, nomeCliente, distEntrega, valorItem);

    }

    @Override
    public double valorPedido() {
        double total = 0;
        if (super.getValorItem() > 80.00) {
            return super.getValorItem();
        }else{
            return total += super.getValorItem() + ( 1.50 * super.getDistEntrega());
        }
    }
    
}
