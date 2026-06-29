package Delivery;

import java.util.ArrayList;
import java.util.List;

public class Delivery {
    private String nome;
    private List<Pedidos> pedidos;

    public Delivery(String nome) {
        this.nome = nome;
        this.pedidos = new ArrayList<Pedidos>();
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public List<Pedidos> getPedidos() {
        return pedidos;
    }
    public void setPedidos(List<Pedidos> pedidos) {
        this.pedidos = pedidos;
    }

       
}
