package Delivery;

import java.util.ArrayList;
import java.util.List;

public class Plataforma {
    private List<Pedidos> pedidos;

    public Plataforma(List<Pedidos> pedidos) {
        this.pedidos = new ArrayList<Pedidos>();
    }

    public List<Pedidos> getPedidos() {
        return pedidos;
    }

    public void setPedidos(List<Pedidos> pedidos) {
        this.pedidos = pedidos;
    }
    
    public void adicionarPedidos(Pedidos pedidos){
        this.pedidos.add(pedidos);
    }
        public void removerPedidos(Pedidos pedidos){
        this.pedidos.remove(pedidos);
    }

    public double faturamentoTotal(){
        double total = 0;
        for (Pedidos pedidos2 : pedidos) {
            total += pedidos2.valorPedido();
        }
        return total;
    }

    public String listarPedidosGratuitos(){
        String total = "";
        for (Pedidos pedidos2 : pedidos) {
            if (pedidos2 instanceof Comida) {
                return total += pedidos2;
            }
        }
        return total;
    }
}
