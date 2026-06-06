public class Cliente extends Pessoa {
    private int id;
    private String numero;
    private String endereco;
    
    public Cliente(String nome, int idade, String numero, String endereco) {
        super(nome, idade);
        this.numero = numero;
        this.endereco = endereco;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getNumero() {
        return numero;
    }
    
    public void setNumero(String numero) {
        this.numero = numero;
    }
    
    public String getEndereco() {
        return endereco;
    }
    
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
}