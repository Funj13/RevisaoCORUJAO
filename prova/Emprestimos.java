public class Emprestimos {
    // Vai ter as datas de emprestimos
    // O numero de vezes que posso devolver
    // a data da devoluçao
    // as informações do livro
    String data_emprestada;
    String num_de_devolucoes;
    String data_devolucao;
    

    public String GetData_emprestada(){
        return data_emprestada;
    }
    public void SetData_emprestada(){
        this.data_emprestada = data_emprestada;
    }

    public String GetNum_de_devolucoes(){
        return num_de_devolucoes;
    }
    public void SetNum_de_devolucoes(){
        this.num_de_devolucoes = num_de_devolucoes;
    }
    public String GetData_devolucao(){
        return data_devolucao;
    }
    public void SetData_devolucao(){
        this.data_devolucao = data_devolucao;
    }

    public void Disponibilidade(){
        if(disponibilidade == 0){
            return true;
        }else if (disponibilidade == 1){
            return false;
        }
    }
    
}
