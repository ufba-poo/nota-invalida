package br.ufba.poo.lista4;

import org.junit.Test;
import static org.junit.Assert.*;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

public class NotaInvalidaExceptionTest {

    @Test
    public void testaComNotaValida() {
        new Aluno("abc", 0.0);
        new Aluno("abc", 10.0);
        new Aluno("abc", 5.0);
    }
}

