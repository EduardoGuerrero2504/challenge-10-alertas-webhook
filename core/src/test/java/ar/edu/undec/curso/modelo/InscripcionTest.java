package ar.edu.undec.curso.modelo;

import ar.edu.undec.curso.exception.InscripcionInvalidaException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

public class InscripcionTest {

    @Test
    void instance_datosValidos(){

        UUID idCurso =  UUID.randomUUID();

        Curso curso = Curso.instance(
                idCurso,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.PUBLICADO,
                new BigDecimal("50000")
        );

        UUID id = UUID.randomUUID();

        Inscripcion inscripcion = Inscripcion.instance(
                id,
                curso,
                "edu921953@gmail.com",
                "Eduardo Javier Guerrero",
                LocalDateTime.of(2027,2,15,10,40),
                EstadoInscripcion.PENDIENTE_PAGO,
                new BigDecimal("50000")
        );

        assertAll(
                () -> assertEquals(id, inscripcion.getId()),
                () -> assertEquals(curso, inscripcion.getCurso()),
                () -> assertEquals("edu921953@gmail.com", inscripcion.getEstudianteEmail()),
                () -> assertEquals("Eduardo Javier Guerrero", inscripcion.getEstudianteNombre()),
                () -> assertEquals(LocalDateTime.of(2027,2,15,10,40), inscripcion.getFechaInscripcion()),
                () -> assertEquals(EstadoInscripcion.PENDIENTE_PAGO, inscripcion.getEstado()),
                () -> assertEquals(new BigDecimal("50000"), inscripcion.getMontoAbonado())
        );
    }

    @Test
    void instance_cursoNull_lanzaExcepcion(){

        assertThrows(InscripcionInvalidaException.class, () -> Inscripcion.instance(
                UUID.randomUUID(),
                null,
                "edu921953@gmail.com",
                "Eduardo Javier Guerrero",
                LocalDateTime.now(),
                EstadoInscripcion.PENDIENTE_PAGO,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_emailNull_lanzaExcepcion(){

        UUID idCurso =  UUID.randomUUID();

        Curso curso = Curso.instance(
                idCurso,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.PUBLICADO,
                new BigDecimal("50000")
        );

        assertThrows(InscripcionInvalidaException.class, () -> Inscripcion.instance(
                UUID.randomUUID(),
                curso,
                null,
                "Eduardo Javier Guerrero",
                LocalDateTime.now(),
                EstadoInscripcion.PENDIENTE_PAGO,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_nombreNull_lanzaExcepcion(){

        UUID idCurso =  UUID.randomUUID();

        Curso curso = Curso.instance(
                idCurso,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.PUBLICADO,
                new BigDecimal("50000")
        );

        assertThrows(InscripcionInvalidaException.class, () -> Inscripcion.instance(
                UUID.randomUUID(),
                curso,
                "edu921953@gmail.com",
                null,
                LocalDateTime.now(),
                EstadoInscripcion.PENDIENTE_PAGO,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_fechaNull_lanzaExcepcion(){

        UUID idCurso =  UUID.randomUUID();

        Curso curso = Curso.instance(
                idCurso,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.PUBLICADO,
                new BigDecimal("50000")
        );

        assertThrows(InscripcionInvalidaException.class, () -> Inscripcion.instance(
                UUID.randomUUID(),
                curso,
                "edu921953@gmail.com",
                "Eduardo Javier Guerrero",
                null,
                EstadoInscripcion.PENDIENTE_PAGO,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_estadoNull_lanzaExcepcion(){

        UUID idCurso =  UUID.randomUUID();

        Curso curso = Curso.instance(
                idCurso,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.PUBLICADO,
                new BigDecimal("50000")
        );

        assertThrows(InscripcionInvalidaException.class, () -> Inscripcion.instance(
                UUID.randomUUID(),
                curso,
                "edu921953@gmail.com",
                "Eduardo Javier Guerrero",
                LocalDateTime.now(),
                null,
                new BigDecimal("50000")
        ));
    }

    @Test
    void instance_montoNull_lanzaExcepcion(){

        UUID idCurso =  UUID.randomUUID();

        Curso curso = Curso.instance(
                idCurso,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.PUBLICADO,
                new BigDecimal("50000")
        );

        assertThrows(InscripcionInvalidaException.class, () -> Inscripcion.instance(
                UUID.randomUUID(),
                curso,
                "edu921953@gmail.com",
                "Eduardo Javier Guerrero",
                LocalDateTime.now(),
                EstadoInscripcion.PENDIENTE_PAGO,
                null
        ));
    }

    @Test
    void instance_montoNegativo_lanzaExcepcion(){

        UUID idCurso =  UUID.randomUUID();

        Curso curso = Curso.instance(
                idCurso,
                "CUR-001",
                "Programación Java",
                30,
                LocalDate.of(2027,3,1),
                EstadoCurso.PUBLICADO,
                new BigDecimal("50000")
        );

        assertThrows(InscripcionInvalidaException.class, () -> Inscripcion.instance(
                UUID.randomUUID(),
                curso,
                "edu921953@gmail.com",
                "Eduardo Javier Guerrero",
                LocalDateTime.now(),
                EstadoInscripcion.PENDIENTE_PAGO,
                new BigDecimal("-100")
        ));
    }
}
