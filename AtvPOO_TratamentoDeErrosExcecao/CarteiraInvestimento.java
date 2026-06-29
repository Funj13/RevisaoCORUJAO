import java.util.ArrayList;
import java.util.List;

public class CarteiraInvestimento {
    private ArrayList<Clientes> Clientes;
    private List<Investimento> investimentos;

    

    public CarteiraInvestimento(ArrayList<Clientes> clientes, List<Investimento> investimentos) {
        Clientes = clientes;
        this.investimentos = investimentos;
    }
    
    public ArrayList<Clientes> getClientes() {
        return Clientes;
    }

    public List<Investimento> getInvestimentos() {
        return investimentos;
    }

    public void setClientes(ArrayList<Clientes> clientes) {
        Clientes = clientes;
    }

    public void setInvestimentos(List<Investimento> investimentos) {
        this.investimentos = investimentos;
    }

    public void adicionarInvestimento(Investimento investimento){
        this.investimentos.add(investimento);
    }

    public double calcularTotalInvestido(){
        if (investimentos != null) {
            double ValorTotal = 0;
            for(Investimento i : investimentos){
                ValorTotal += i.getSaldo();
            }
            return ValorTotal;
        }
        return 0.0;
    }

}
