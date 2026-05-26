package com.asys.demo.servicios;
import com.asys.demo.persistencia.entidades.PaisEntity;
import com.asys.demo.persistencia.repositorios.PaisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaisService {

    private final PaisRepository paisRepository;

    @Autowired
    public PaisService(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    public PaisEntity save(PaisEntity pais){
        return paisRepository.save(pais);
    }

    public List<PaisEntity> findAll () {
        return paisRepository.findAll();
    }

    public Optional<PaisEntity> findById(Long id) {
        return paisRepository.findById(id);
    }

    public void deleteById(Long id) {
        paisRepository.deleteById(id);
    }

    public void deleteByName(String name) {
        paisRepository.deleteByName(name);
    }





}
