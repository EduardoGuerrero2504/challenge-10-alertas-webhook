package ar.edu.undec.curso.modelo;

import ar.edu.undec.curso.exception.CursoInvalidaException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class CursoTest {

    @Test
    void instance_datosValidos(){

        UUID id = UUID.randomUUID();

        Curso curso = Curso.instance(
                id,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")
        );

        assertAll(
                () -> assertEquals(id, curso.getId()),
                () -> assertEquals("CUR-001", curso.getCodigo()),
                () -> assertEquals("Programación Java", curso.getTitulo()),
                () -> assertEquals(30,curso.getCupoMaximo()),
                () -> assertEquals(LocalDate.of(2027,3,1), curso.getFechaInicio()),
                () -> assertEquals(EstadoCurso.BORRADOR, curso.getEstado()),
                () -> assertEquals(new BigDecimal("50000"), curso.getArancel())

        );
    }

    @Test
    void instance_idNull_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                null,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")

        ));
    }

    @Test
    void instance_codigoNull_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                null,
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")

        ));
    }

    @Test
    void instance_codigoVacio_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")

        ));

    }

    @Test
    void instance_codigoInvalido_lanzaExcepcion() {

        assertThrows(CursoInvalidaException.class, () ->
                Curso.instance(
                        UUID.randomUUID(),
                        "CUR001",
                        "Programacion Java",
                        30,
                        LocalDate.of(2027, 3, 10),
                        EstadoCurso.BORRADOR,
                        new BigDecimal("50000")
                )
        );
    }

    @Test
    void instance_tituloNull_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "CUR-001",
                null,
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_tituloVacio_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "CUR-001",
                "",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_cupoNull_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "CUR-001",
                "Programación Java",
                null,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_cupoCero_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "CUR-001",
                "Programación Java",
                0,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_cupoNegativo_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "CUR-001",
                "Programación Java",
                -1,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_fechaInicioNull_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "CUR-001",
                "Programación Java",
                30,
                null,
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_estadoNull_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                null,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_arancelNull_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                null
        ));
    }

    @Test
    void instance_arancelNegativo_lanzaExcepcion(){

        assertThrows(CursoInvalidaException.class, () -> Curso.instance(
                UUID.randomUUID(),
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("-1")
        ));
    }

    @Test
    void estaCompleto_cupoNoAlcanzado_returnFalse(){

        UUID id = UUID.randomUUID();

        Curso curso = Curso.instance(
                id,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")

        );

        assertFalse(curso.estaCompleto(29));
    }

    @Test
    void estaCompleto_cupoAlcanzado_returnTrue(){

        UUID id = UUID.randomUUID();

        Curso curso = Curso.instance(
                id,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")

        );

        assertTrue(curso.estaCompleto(30));
    }

    @Test
    void estaCompleto_cupoSuperado_returnFalse(){

        UUID id = UUID.randomUUID();

        Curso curso = Curso.instance(
                id,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.BORRADOR,
                new BigDecimal("50000")

        );

        assertFalse(curso.estaCompleto(31));
    }

}
