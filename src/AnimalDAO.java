import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AnimalDAO extends ControleSistema {
    
    public void cadastrarAnimal(Animal animal) throws SQLException {
        String sql = "INSERT INTO animal (especie, idade, peso, nome, cliente_id) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, animal.getEspecie());
            pstmt.setInt(2, animal.getIdade());
            pstmt.setFloat(3, animal.getPeso());
            pstmt.setString(4, animal.getNome());
            pstmt.setInt(5, animal.getClienteId());
            
            pstmt.executeUpdate();
            System.out.println("Animal cadastrado com sucesso!");
        }
    }
    
    public List<Animal> listarAnimais() throws SQLException {
        List<Animal> animais = new ArrayList<>();
        String sql = "SELECT * FROM animal";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Animal animal = new Animal(
                    rs.getString("especie"),
                    rs.getInt("idade"),
                    rs.getFloat("peso"),
                    rs.getString("nome"),
                    rs.getInt("cliente_id")
                );
                animal.setId(rs.getInt("id"));
                animais.add(animal);
            }
        }
        return animais;
    }
    
    public Animal buscarAnimalId(int id) throws SQLException {
        String sql = "SELECT * FROM animal WHERE id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Animal animal = new Animal(
                    rs.getString("especie"),
                    rs.getInt("idade"),
                    rs.getFloat("peso"),
                    rs.getString("nome"),
                    rs.getInt("cliente_id")
                );
                animal.setId(rs.getInt("id"));
                return animal;
            }
        }
        return null;
    }
    
    public void atualizarAnimal(Animal animal) throws SQLException {
        String sql = "UPDATE animal SET especie = ?, idade = ?, peso = ?, nome = ?, cliente_id = ? WHERE id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, animal.getEspecie());
            pstmt.setInt(2, animal.getIdade());
            pstmt.setFloat(3, animal.getPeso());
            pstmt.setString(4, animal.getNome());
            pstmt.setInt(5, animal.getClienteId());
            pstmt.setInt(6, animal.getId());
            
            pstmt.executeUpdate();
            System.out.println("Animal atualizado com sucesso!");
        }
    }
    
    public void deletarAnimal(int id) throws SQLException {
        String sql = "DELETE FROM animal WHERE id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Animal deletado com sucesso!");
        }
    }
    
    @Override
    public void cadastrar() throws SQLException {}
    
    @Override
    public void editar() throws SQLException {}
    
    @Override
    public void deletar() throws SQLException {}
    
    @Override
    public void consultar() throws SQLException {}
}