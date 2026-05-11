package br.ufba.poo.lista4;

import org.junit.Test;
import static org.junit.Assert.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class NotaInvalidaExceptionTest {

    @Test
    public void ehImpossivelAlterarANotaAposInstanciacao() {
        try {
            assertTrue(Modifier.isPrivate(Aluno.class.getDeclaredField("nota").getModifiers()));
        } catch (NoSuchFieldException | SecurityException e) {
            throw new RuntimeException(e);
        }
        try {
            Method m = Aluno.class.getDeclaredMethod("setNota", double.class);
            assertTrue(Modifier.isPrivate(m.getModifiers()));
        } catch (NoSuchMethodException | SecurityException e) {
        }
    }

    @Test
    public void ehImpossivelInstanciarComNotaInvalida() {
        int contador = 0;
        try {
            new Aluno("abc", -0.1);
        } catch (NotaInvalidaException e) {
            contador++;
        }
        try {
            new Aluno("abc", 10.1);
        } catch (NotaInvalidaException e) {
            contador++;
        }
        try {
            new Aluno("abc", 99.0);
        } catch (NotaInvalidaException e) {
            contador++;
        }
        assertEquals(3, contador);
    }

    @Test
    public void testaComNotaValida() {
        new Aluno("abc", 0.0);
        new Aluno("abc", 10.0);
        new Aluno("abc", 5.0);
    }

    @Test
    public void aExcecaoFoiCriadaCorretamente() {
        assertEquals(RuntimeException.class, NotaInvalidaException.class.getSuperclass());
        try {
            throw new NotaInvalidaException();
        } catch (NotaInvalidaException e) {
            assertEquals("Nota invalida!", e.getMessage());
        }
    }

    @Test
    public void todasAsClassesForamCriadas() {
        String pkg = getClass().getPackageName();
        try {
            Class.forName(pkg + ".NotaInvalidaException");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Classe NotaInvalidaException não encontrada.");
        }
        try {
            Class.forName(pkg + ".Aluno");
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("Classe Aluno não encontrada.");
        }
    }
}

