import java.util.ArrayList;
import java.util.List;

public class RH {
    private double totalPagamento;
    private List<Funcionario> funcionarios;

    public RH(double totalPagamento, ArrayList<Funcionario> funcionarios) {
        this.totalPagamento = totalPagamento;
        this.funcionarios = new ArrayList<>();
    }

    public double getTotalPagamento() {
        return totalPagamento;
    }

    public void setTotalPagamento(double totalPagamento) {
        this.totalPagamento = totalPagamento;
    }

    public List<Funcionario> getFuncionarios() {
        return funcionarios;
    }

    public void setFuncionarios(List<Funcionario> funcionarios) {
        this.funcionarios = funcionarios;
    };

    public double totalFolhaPagamento(boolean valorTotal){
            double salariosTotal = 0;
            double bonusTotal = 0;
            double descontosTotal = 0;
            for(Funcionario i : funcionarios){
                salariosTotal += i.getSalarioFixo();
                bonusTotal += i.bonusSalarial();
                descontosTotal += i.descontosSalarial();
            }
            totalPagamento = (salariosTotal + bonusTotal) - descontosTotal;
            return totalPagamento;
    }

    public void adicionaFuncionario(Funcionario funcionarios){
        this.funcionarios.add(funcionarios);
    };

    public void removerFuncionario(Funcionario funcionarios){
        this.funcionarios.remove(funcionarios);
    }


}
