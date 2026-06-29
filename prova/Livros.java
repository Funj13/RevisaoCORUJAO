public class Livros{
     String titulo;
     String ident_isbn;
     String autores;
     String ano_pub;
    public int disponibilidade;

    public String Gettitulo(){
        return titulo;
    }
    public void Settitulo(){
        this.titulo = titulo;
    }
    public String Getident_isbn(){
        return ident_isbn;
    }
    public void Setident_isbn(){
         this.ident_isbn = ident_isbn;
    }
    public String Getautores(){
        return autores;
    }
    public void Setautores(){
        this.autores = autores;
    }
    public String Getano_pub(){
        return ano_pub;
    }
    public void Setano_pub(){
        this.ano_pub = ano_pub;
    }
    public int GetDisponibilidade(){
        return  disponibilidade;
    }
    public void SetDisponibilidade(){
        this.disponibilidade = disponibilidade;
    }

}