package br.ufba.poo.lista4;

/**
 * Crie uma exceção, `NotaInvalidaException`, que estende `RuntimeException`,
 * cuja mensagem de erro é `"Nota invalida!"` (sem acento). Crie também um
 * classe `Aluno`, com atributos `nome` (String) e `nota` (double), e um
 * construtor público que recebe `nome` e `nota` (nessa ordem). Crie o
 * construtor de forma que seja impossível instanciar objetos com uma nota
 * inválida. Considere que uma nota só é válida se estiver entre `0.0` e `10.0`.
 * Também deve ser impossível alterar a nota de um objeto `Aluno` após sua
 * criação.
 */
public class NotaInvalidaException extends RuntimeException {
}

