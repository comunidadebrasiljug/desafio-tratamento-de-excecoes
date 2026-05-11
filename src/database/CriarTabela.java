package database;

import java.sql.Connection;
import java.sql.Statement;

public class CriarTabela {

    public static void criarTabelaContas() {

        String sql = """
                CREATE TABLE IF NOT EXISTS contas (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    titular VARCHAR(100) NOT NULL,
                    numero_conta VARCHAR(20) NOT NULL UNIQUE,
                    saldo DOUBLE NOT NULL
                )
                """;

        try (
                Connection conn = ConexaoH2.conectar();
                Statement stmt = conn.createStatement()
        ) {

            stmt.execute(sql);

            System.out.println("Tabela criada com sucesso!");

        } catch (Exception e) {

            System.out.println(
                    "Erro ao criar tabela: "
                            + e.getMessage()
            );
        }
    }
}