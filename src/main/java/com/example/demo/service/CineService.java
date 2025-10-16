package com.example.demo.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Genero;
import com.example.demo.model.Pelicula;
import com.example.demo.repository.GeneroRepository;
import com.example.demo.repository.PeliculaRepository;

@Service
public class CineService {

    @Autowired
    private GeneroRepository generoRepository;

    @Autowired
    private PeliculaRepository peliculaRepository;

  

    public List<Genero> listarGeneros() {
        return generoRepository.findAll();
    }

    public Optional<Genero> buscarGeneroPorId(Integer id) {
        return generoRepository.findById(id);
    }


   
    public Pelicula guardarPelicula(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

  
    public List<Pelicula> listarPeliculas() {
        return peliculaRepository.findAll();
    }

   
    public Optional<Pelicula> buscarPeliculaPorId(Integer id) {
        return peliculaRepository.findById(id);
    }

    public void eliminarPelicula(Integer id) {
        peliculaRepository.deleteById(id);
    }
}