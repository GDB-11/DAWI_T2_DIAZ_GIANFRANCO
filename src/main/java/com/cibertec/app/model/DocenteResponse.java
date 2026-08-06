package com.cibertec.app.model;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;

@Schema(name = "Docente")
public class DocenteResponse {

    @Schema(example = "1")
    private final Long id;

    @Schema(example = "Juan Carlos")
    private final String nombres;

    @Schema(example = "Pérez Gómez")
    private final String apellidos;

    @Schema(example = "juan.perez@universidad.edu.pe")
    private final String correo;

    @Schema(example = "987654321")
    private final String telefono;

    @Schema(example = "Ingeniería de Software")
    private final String especialidad;

    @Schema(example = "2024-03-01")
    private final LocalDate fechaIngreso;

    private DocenteResponse(Builder builder) {
        this.id = builder.id;
        this.nombres = builder.nombres;
        this.apellidos = builder.apellidos;
        this.correo = builder.correo;
        this.telefono = builder.telefono;
        this.especialidad = builder.especialidad;
        this.fechaIngreso = builder.fechaIngreso;
    }

    public static Builder builder() {
        return new Builder();
    }

    public Long getId() {
        return id;
    }

    public String getNombres() {
        return nombres;
    }

    public String getApellidos() {
        return apellidos;
    }

    public String getCorreo() {
        return correo;
    }

    public String getTelefono() {
        return telefono;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public static final class Builder {

        private Long id;
        private String nombres;
        private String apellidos;
        private String correo;
        private String telefono;
        private String especialidad;
        private LocalDate fechaIngreso;

        private Builder() {
        }

        public Builder id(Long id) {
            this.id = id;
            return this;
        }

        public Builder nombres(String nombres) {
            this.nombres = nombres;
            return this;
        }

        public Builder apellidos(String apellidos) {
            this.apellidos = apellidos;
            return this;
        }

        public Builder correo(String correo) {
            this.correo = correo;
            return this;
        }

        public Builder telefono(String telefono) {
            this.telefono = telefono;
            return this;
        }

        public Builder especialidad(String especialidad) {
            this.especialidad = especialidad;
            return this;
        }

        public Builder fechaIngreso(LocalDate fechaIngreso) {
            this.fechaIngreso = fechaIngreso;
            return this;
        }

        public DocenteResponse build() {
            return new DocenteResponse(this);
        }
    }
}
