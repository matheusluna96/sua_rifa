package com.luna.sua_rifa.services;

import com.luna.sua_rifa.entities.Rifa;
import com.luna.sua_rifa.repositories.RifaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RifaService {

    @Autowired
    private RifaRepository rifaRepository;

    public List<Rifa> listarTodas() {
        return rifaRepository.findAll();
    }

    public Optional<Rifa> buscarPorId(Long id) {
        return rifaRepository.findById(id);
    }

    public Rifa salvar(Rifa rifa) {
        return rifaRepository.save(rifa);
    }

    public void deletar(Long id) {
        rifaRepository.deleteById(id);
    }
}
