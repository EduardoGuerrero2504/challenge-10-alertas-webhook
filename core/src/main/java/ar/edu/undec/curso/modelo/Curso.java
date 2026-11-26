package ar.edu.undec.curso.modelo;

import ar.edu.undec.curso.exception.CursoInvalidaException;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public class Curso {

    private UUID id;
    private String codigo;
    private String titulo;
    private Integer cupoMaximo;
    private LocalDate fechaInicio;
    private EstadoCurso estado;
    private BigDecimal arancel;

    private Curso (UUID id, String codigo, String titulo, Integer cupoMaximo, LocalDate fechaInicio, EstadoCurso estado, BigDecimal arancel ) {
        this.id = id;
        this.codigo = codigo;
        this.titulo = titulo;
        this.cupoMaximo = cupoMaximo;
        this.fechaInicio = fechaInicio;
        this.estado = estado;
        this.arancel = arancel;
    }

    public static Curso instance(UUID id, String codigo, String titulo, Integer cupoMaximo, LocalDate fechaInicio, EstadoCurso estado, BigDecimal arancel) {

        if (id == null) {
            throw new CursoInvalidaException("El id del Curso no puede ser nulo");
        }

        if (codigo == null || !codigo.matches("CUR-[0-9]{3}")) {
            throw new CursoInvalidaException("El codigo del curso es invalido");
        }

        if (titulo == null || titulo.isBlank()) {
            throw new CursoInvalidaException("El titulo no puede ser nulo o vacío");
        }

        if  (cupoMaximo == null || cupoMaximo <= 0) {
            throw new CursoInvalidaException("El cupo maximo del curso es invalido");
        }

        if (fechaInicio == null) {
            throw new CursoInvalidaException("La fecha no puede ser nula");
        }

        if (estado == null) {
            throw new CursoInvalidaException("El estado no puede ser nulo");
        }

        if (arancel == null || arancel.compareTo(BigDecimal.ZERO) <= 0) {
            throw new CursoInvalidaException("El arancel no puede ser nulo ni negativo");
        }

        return new Curso(id,codigo,titulo,cupoMaximo,fechaInicio,estado,arancel);
    }

    public boolean estaCompleto(int totalInscripto) {
        return totalInscripto == cupoMaximo;
    }

    public UUID getId() {
        return id;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getCupoMaximo() {
        return cupoMaximo;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public EstadoCurso getEstado() {
        return estado;
    }

    public BigDecimal getArancel() {
        return arancel;
    }


}
