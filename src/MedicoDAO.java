import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MedicoDAO extends ControleSistema {
    
    public void cadastrarMedico(MedicoVeterinario medico) throws SQLException {
        String sql = "INSERT INTO medico (nome, idade, tipo_atendimento) VALUES (?, ?, ?)";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, medico.getNome());
            pstmt.setInt(2, medico.getIdade());
            pstmt.setString(3, medico.getTipoAtendimento());
            
            pstmt.executeUpdate();
            System.out.println("Médico cadastrado com sucesso!");
        }
    }
    
    public List<MedicoVeterinario> listarMedicos() throws SQLException {
        List<MedicoVeterinario> medicos = new ArrayList<>();
        String sql = "SELECT * FROM medico";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                MedicoVeterinario medico = new MedicoVeterinario(
                    rs.getString("nome"),
                    rs.getInt("idade"),
                    rs.getString("tipo_atendimento")
                );
                medico.setId(rs.getInt("id"));
                medicos.add(medico);
            }
        }
        return medicos;
    }
    
    public MedicoVeterinario buscarMedicoId(int id) throws SQLException {
        String sql = "SELECT * FROM medico WHERE id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                MedicoVeterinario medico = new MedicoVeterinario(
                    rs.getString("nome"),
                    rs.getInt("idade"),
                    rs.getString("tipo_atendimento")
                );
                medico.setId(rs.getInt("id"));
                return medico;
            }
        }
        return null;
    }
    
    public void atualizarMedico(MedicoVeterinario medico) throws SQLException {
        String sql = "UPDATE medico SET nome = ?, idade = ?, tipo_atendimento = ? WHERE id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, medico.getNome());
            pstmt.setInt(2, medico.getIdade());
            pstmt.setString(3, medico.getTipoAtendimento());
            pstmt.setInt(4, medico.getId());
            
            pstmt.executeUpdate();
            System.out.println("Médico atualizado com sucesso!");
        }
    }
    
    public void deletarMedico(int id) throws SQLException {
        String sql = "DELETE FROM medico WHERE id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Médico deletado com sucesso!");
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