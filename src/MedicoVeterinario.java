public class MedicoVeterinario extends Pessoa {
    private int id;
    private String tipoAtendimento;
    
    public MedicoVeterinario(String nome, int idade, String tipoAtendimento) {
        super(nome, idade);
        this.tipoAtendimento = tipoAtendimento;
    }
    
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    public String getTipoAtendimento() {
        return tipoAtendimento;
    }
    
    public void setTipoAtendimento(String tipoAtendimento) {
        this.tipoAtendimento = tipoAtendimento;
    }
}