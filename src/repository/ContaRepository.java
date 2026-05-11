package repository;

import database.ConexaoH2;
import model.ContaBancaria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ContaRepository {
	// MÉTODO SALVAR
	public void salvar(ContaBancaria conta) throws SQLException {
		String sql = """
				INSERT INTO contas (titular, numero_conta, saldo)
				VALUES (?, ?, ?)
				""";
		try (Connection conn = ConexaoH2.conectar(); PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, conta.getTitular());
			stmt.setString(2, conta.getNumeroConta());
			stmt.setDouble(3, conta.getSaldo());
			stmt.executeUpdate();
		}
	}
	// =======================================
	// MÉTODO LISTAR CONTAS
	// =======================================

	public void listarContas() {
		String sql = "SELECT * FROM contas";

		try (Connection conn = ConexaoH2.conectar();

				Statement stmt = conn.createStatement();

				ResultSet rs = stmt.executeQuery(sql)) {
			System.out.println("\t ========= CONTAS CADASTRADAS =========");
			while (rs.next()) {
				System.out.println("ID: " + rs.getInt("id"));
				System.out.println("Titular: " + rs.getString("Titular"));
				System.out.println("Núemro Conta: " + rs.getString("numero_conta"));
				System.out.println("Saldo: R$ " + rs.getDouble("saldo"));
				System.out.println("\t-----------------------------------");
			}
		} catch (Exception e) {
			System.out.println("Erro ao listar contas:" + e.getMessage());
		}
	}
}
