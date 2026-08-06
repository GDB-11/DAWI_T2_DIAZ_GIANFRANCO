package com.cibertec.app.model.mapper;

import com.cibertec.app.entity.Docente;
import com.cibertec.app.model.DocenteRequest;
import com.cibertec.app.model.DocenteResponse;

public final class DocenteMapper {

    private DocenteMapper() {
    }

    public static Docente toEntity(DocenteRequest request) {
        Docente docente = new Docente();
        docente.setNombres(request.getNombres());
        docente.setApellidos(request.getApellidos());
        docente.setCorreo(request.getCorreo());
        docente.setTelefono(request.getTelefono());
        docente.setEspecialidad(request.getEspecialidad());
        docente.setFechaIngreso(request.getFechaIngreso());
        return docente;
    }

    public static void updateEntity(Docente docente, DocenteRequest request) {
        docente.setNombres(request.getNombres());
        docente.setApellidos(request.getApellidos());
        docente.setCorreo(request.getCorreo());
        docente.setTelefono(request.getTelefono());
        docente.setEspecialidad(request.getEspecialidad());
        docente.setFechaIngreso(request.getFechaIngreso());
    }

    public static DocenteResponse toResponse(Docente docente) {
        return DocenteResponse.builder()
                .id(docente.getId())
                .nombres(docente.getNombres())
                .apellidos(docente.getApellidos())
                .correo(docente.getCorreo())
                .telefono(docente.getTelefono())
                .especialidad(docente.getEspecialidad())
                .fechaIngreso(docente.getFechaIngreso())
                .build();
    }
}
