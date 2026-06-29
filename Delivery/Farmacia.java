package Delivery;

public class Farmacia extends Pedidos{
    private int hr_Pedido;

    public Farmacia(String numPedido, String nomeCliente, double distEntrega, double valorItem, int hr_Pedido) {
        super(numPedido, nomeCliente, distEntrega, valorItem);
        this.hr_Pedido = hr_Pedido;
    }

    @Override
    public double valorPedido() {
        double total = 0;
        if (hr_Pedido == 22 || hr_Pedido == 23 || hr_Pedido == 0 || hr_Pedido == 1 || hr_Pedido == 2 || hr_Pedido == 3 || hr_Pedido == 4 || hr_Pedido == 5 || hr_Pedido == 6) {
            return total += super.getValorItem() + 13;
        }else{
            return total += super.getValorItem() + 8;
        }
    }

    public int getHr_Pedido() {
        return hr_Pedido;
    }

    public void setHr_Pedido(int hr_Pedido) {
        this.hr_Pedido = hr_Pedido;
    }
    
}
