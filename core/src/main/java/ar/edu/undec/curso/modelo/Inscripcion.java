package ar.edu.undec.curso.modelo;

import ar.edu.undec.curso.exception.InscripcionInvalidaException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public class Inscripcion {

    private UUID id;
    private Curso curso;
    private String estudianteEmail;
    private String estudianteNombre;
    private LocalDateTime fechaInscripcion;
    private EstadoInscripcion estado;
    private BigDecimal montoAbonado;

    private Inscripcion (UUID id, Curso curso, String estudianteEmail, String estudianteNombre, LocalDateTime fechaInscripcion, EstadoInscripcion estado, BigDecimal montoAbonado) {
        this.id = id;
        this.curso = curso;
        this.estudianteEmail = estudianteEmail;
        this.estudianteNombre = estudianteNombre;
        this.fechaInscripcion = fechaInscripcion;
        this.estado = estado;
        this.montoAbonado = montoAbonado;
    }

    public static Inscripcion instance(UUID id, Curso curso, String estudianteEmail, String estudianteNombre, LocalDateTime fechaInscripcion, EstadoInscripcion estado, BigDecimal montoAbonado ){

        if (id == null){
            throw new InscripcionInvalidaException("El id no puede ser nulo");
        }

        if (curso == null){
            throw new InscripcionInvalidaException("El curso no puede ser nulo");
        }

        if (estudianteEmail == null || estudianteEmail.isBlank()){
            throw new InscripcionInvalidaException("El estudiante no puede tener un email nulo o vacio");
        }

        if (estudianteNombre == null || estudianteNombre.isBlank()){
            throw new InscripcionInvalidaException("El nombre del estudiante no puede ser nulo o vacio");
        }

        if (fechaInscripcion == null){
            throw new InscripcionInvalidaException("La fecha de inscripcion no puede ser nula");
        }

        if (estado == null){
            throw new InscripcionInvalidaException("El estado no puede ser nulo");
        }

        if (montoAbonado == null || montoAbonado.compareTo(BigDecimal.ZERO) <= 0){
            throw new InscripcionInvalidaException("La monto de inscripcion no puede ser nulo ni negativo");
        }

        return new Inscripcion(id,curso,estudianteEmail,estudianteNombre,fechaInscripcion,estado,montoAbonado);
    }

    public UUID getId() {
        return id;
    }

    public Curso getCurso() {
        return curso;
    }

    public String getEstudianteEmail() {
        return estudianteEmail;
    }

    public String getEstudianteNombre() {
        return estudianteNombre;
    }

    public LocalDateTime getFechaInscripcion() {
        return fechaInscripcion;
    }

    public EstadoInscripcion getEstado() {
        return estado;
    }

    public BigDecimal getMontoAbonado() {
        return montoAbonado;
    }

}
