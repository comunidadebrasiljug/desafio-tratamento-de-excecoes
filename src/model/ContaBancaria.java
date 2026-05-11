package model;

import java.lang.classfile.TypeAnnotation.ThrowsTarget;

import exception.ContaInvalidaException;
import exception.SaldoInsuficienteException;
import exception.ValorInvalidoException;

public class ContaBancaria {

	private String titular;
	private String numeroConta;
	private double saldo;

	// CONSTRUTOR
	public ContaBancaria(String titular, String numeroConta, double saldoInicial) throws ContaInvalidaException {
		if (titular == null || titular.trim().isEmpty()) {
			throw new ContaInvalidaException("O nome do titular não pode ser vazio.");
		}

		if (!numeroConta.matches("\\d+")) {
			throw new ContaInvalidaException("O número da conta deve conter apenas números.");
		}

		if (saldoInicial < 0) {
			throw new ContaInvalidaException("O Saldo inicial não pode ser negativo.");
		}
		this.titular = titular;
		this.numeroConta = numeroConta;
		this.saldo = saldoInicial;
	}

	// MÉTODO DE DEPÓSITO
	public void depositar(double valor) throws ValorInvalidoException {

		if (valor <= 0) {
			throw new ValorInvalidoException("O valor do depósito deve ser maior que zero.");
		}

		saldo += valor;

		System.out.println("Depósito realizado com sucesso!");
	}

	// MÉTODO DE SAQUE
	public void sacar(double valor) 
		throws ValorInvalidoException, SaldoInsuficienteException {
			if (valor <= 0) {
				throw new ValorInvalidoException(
						"O valor do saque dever ser maior que zero.");
			}
			if (valor > saldo) {
				throw new SaldoInsuficienteException(
						"Saldo insuficiente para realizar o saque");
			}
			saldo -= valor;
			System.out.println("Saque realizado com sucesso!");
		}

	// Consultar Saldo
	public void consultarSaldo() {
		System.out.println(" \t===== DADOS DA CONTA =====");
		System.out.println("Titular: " + titular);
		System.out.println("Conta: " + numeroConta);
		System.out.println("Saldo: R$" + saldo);
	}

	public String getTitular() {
		return titular;
	}

	public void setTitular(String titular) {
		this.titular = titular;
	}

	public String getNumeroConta() {
		return numeroConta;
	}

	public void setNumeroConta(String numeroConta) {
		this.numeroConta = numeroConta;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
}
