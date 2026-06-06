import java.sql.SQLException;

public abstract class ControleSistema {
    public abstract void cadastrar() throws SQLException;
    public abstract void editar() throws SQLException;
    public abstract void deletar() throws SQLException;
    public abstract void consultar() throws SQLException;
}