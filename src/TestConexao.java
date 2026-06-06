import java.sql.Connection;

public class TestConexao {
    public static void main(String[] args) {
        try {
            System.out.println("Tentando conectar...");
            Connection conn = Database.getConnection();
            System.out.println("✅ CONEXÃO OK!");
            conn.close();
        } catch (Exception e) {
            System.out.println("❌ ERRO: " + e.getMessage());
            e.printStackTrace();
        }
    }
}