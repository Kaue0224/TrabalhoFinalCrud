import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO extends ControleSistema {
    
    public void cadastrarCliente(Cliente cliente) throws SQLException {
        String sql = "INSERT INTO cliente (nome, idade, numero, endereco) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, cliente.getNome());
            pstmt.setInt(2, cliente.getIdade());
            pstmt.setString(3, cliente.getNumero());
            pstmt.setString(4, cliente.getEndereco());
            
            pstmt.executeUpdate();
            System.out.println("Cliente cadastrado com sucesso!");
        }
    }
    
    public List<Cliente> listarClientes() throws SQLException {
        List<Cliente> clientes = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        
        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            
            while (rs.next()) {
                Cliente cliente = new Cliente(
                    rs.getString("nome"),
                    rs.getInt("idade"),
                    rs.getString("numero"),
                    rs.getString("endereco")
                );
                cliente.setId(rs.getInt("id"));
                clientes.add(cliente);
            }
        }
        return clientes;
    }
    
    public Cliente buscarClienteId(int id) throws SQLException {
        String sql = "SELECT * FROM cliente WHERE id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Cliente cliente = new Cliente(
                    rs.getString("nome"),
                    rs.getInt("idade"),
                    rs.getString("numero"),
                    rs.getString("endereco")
                );
                cliente.setId(rs.getInt("id"));
                return cliente;
            }
        }
        return null;
    }
    
    public void atualizarCliente(Cliente cliente) throws SQLException {
        String sql = "UPDATE cliente SET nome = ?, idade = ?, numero = ?, endereco = ? WHERE id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setString(1, cliente.getNome());
            pstmt.setInt(2, cliente.getIdade());
            pstmt.setString(3, cliente.getNumero());
            pstmt.setString(4, cliente.getEndereco());
            pstmt.setInt(5, cliente.getId());
            
            pstmt.executeUpdate();
            System.out.println("Cliente atualizado com sucesso!");
        }
    }
    
    public void deletarCliente(int id) throws SQLException {
        String sql = "DELETE FROM cliente WHERE id = ?";
        
        try (Connection conn = Database.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
            System.out.println("Cliente deletado com sucesso!");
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