package Delivery;

public abstract class Pedidos {
    private String numPedido;
    private String nomeCliente;
    private double distEntrega;
    private double valorItem;


    public Pedidos(String numPedido, String nomeCliente, double distEntrega, double valorItem) {
        this.numPedido = numPedido;
        this.nomeCliente = nomeCliente;
        this.distEntrega = distEntrega;
        this.valorItem = valorItem;
    }

    public String getNumPedido() {
        return numPedido;
    }

    public void setNumPedido(String numPedido) {
        this.numPedido = numPedido;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }


    public double getDistEntrega() {
        return distEntrega;
    }

    public void setDistEntrega(double distEntrega) {
        this.distEntrega = distEntrega;
    }

    public double getValorItem() {
        return valorItem;
    }

    public void setValorItem(double valorItem) {
        this.valorItem = valorItem;
    }

    public abstract double valorPedido();
}
