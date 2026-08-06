package com.cibertec.app.service;

import com.cibertec.app.model.DocenteRequest;
import com.cibertec.app.model.DocenteResponse;

import java.util.List;

public interface DocenteService {

    List<DocenteResponse> findAll();

    DocenteResponse findById(Long id);

    DocenteResponse create(DocenteRequest request);

    DocenteResponse update(Long id, DocenteRequest request);

    void delete(Long id);
}
