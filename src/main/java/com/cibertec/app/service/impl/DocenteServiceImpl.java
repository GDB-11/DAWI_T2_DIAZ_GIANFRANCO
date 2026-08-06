package com.cibertec.app.service.impl;

import com.cibertec.app.entity.Docente;
import com.cibertec.app.exception.DocenteNotFoundException;
import com.cibertec.app.model.DocenteRequest;
import com.cibertec.app.model.DocenteResponse;
import com.cibertec.app.model.mapper.DocenteMapper;
import com.cibertec.app.repository.DocenteRepository;
import com.cibertec.app.service.DocenteService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class DocenteServiceImpl implements DocenteService {

    private final DocenteRepository docenteRepository;

    public DocenteServiceImpl(DocenteRepository docenteRepository) {
        this.docenteRepository = docenteRepository;
    }

    @Override
    public List<DocenteResponse> findAll() {
        return docenteRepository.findAllDocentes()
                .stream()
                .map(DocenteMapper::toResponse)
                .toList();
    }

    @Override
    public DocenteResponse findById(Long id) {
        return docenteRepository.findDocenteById(id)
                .map(DocenteMapper::toResponse)
                .orElseThrow(() -> new DocenteNotFoundException(id));
    }

    @Override
    public DocenteResponse create(DocenteRequest request) {
        Docente docente = DocenteMapper.toEntity(request);
        Docente saved = docenteRepository.save(docente);
        return DocenteMapper.toResponse(saved);
    }

    @Override
    public DocenteResponse update(Long id, DocenteRequest request) {
        Docente docente = docenteRepository.findDocenteById(id)
                .orElseThrow(() -> new DocenteNotFoundException(id));
        DocenteMapper.updateEntity(docente, request);
        Docente updated = docenteRepository.save(docente);
        return DocenteMapper.toResponse(updated);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!docenteRepository.existsById(id)) {
            throw new DocenteNotFoundException(id);
        }
        docenteRepository.deleteDocenteById(id);
    }
}
