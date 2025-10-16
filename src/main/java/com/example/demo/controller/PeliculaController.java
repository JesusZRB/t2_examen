package com.example.demo.controller;

import com.example.demo.model.Genero;
import com.example.demo.model.Pelicula;
import com.example.demo.service.CineService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/peliculas")
public class PeliculaController {

    @Autowired
    private CineService cineService;

  
    @GetMapping
    public String listarPeliculas(Model model) {
        List<Pelicula> peliculas = cineService.listarPeliculas();
        model.addAttribute("peliculas", peliculas);
        return "peliculaList"; 
    }

 

    
    @GetMapping("/registrar")
    public String mostrarFormularioRegistro(Model model) {
        List<Genero> generos = cineService.listarGeneros();
        model.addAttribute("generos", generos);
        model.addAttribute("pelicula", new Pelicula());
        return "peliculaRegister"; 
    }


    @PostMapping("/registrar")
    public String registrarPelicula(@ModelAttribute Pelicula pelicula, 
                                    @RequestParam("idgenero") Integer idGenero, 
                                    Model model) {
        
      
        Optional<Genero> generoOpt = cineService.buscarGeneroPorId(idGenero);

        if (generoOpt.isEmpty()) {
           
            model.addAttribute("error", "Género no encontrado o no válido.");
            model.addAttribute("generos", cineService.listarGeneros());
            return "peliculaRegister";
        }

      
        pelicula.setGenero(generoOpt.get());
        
        
        cineService.guardarPelicula(pelicula);

        
        return "redirect:/peliculas";
    }

    

   
    @GetMapping("/editar/{id}")
    public String mostrarFormularioEdicion(@PathVariable Integer id, Model model) {
        Optional<Pelicula> peliculaOpt = cineService.buscarPeliculaPorId(id);
        
        if (peliculaOpt.isEmpty()) {
            model.addAttribute("error", "Película no encontrada");
            return "error";
        }

        List<Genero> generos = cineService.listarGeneros();
        model.addAttribute("pelicula", peliculaOpt.get());
        model.addAttribute("generos", generos);
        
        return "peliculaEdit"; 
    }

   
    @PostMapping("/actualizar")
    public String actualizarPelicula(@ModelAttribute Pelicula pelicula, 
                                     @RequestParam("idgenero") Integer idGenero,
                                     Model model) {

       
        Optional<Genero> generoOpt = cineService.buscarGeneroPorId(idGenero);

        if (generoOpt.isEmpty()) {
            model.addAttribute("error", "Género no encontrado");
            return "error";
        }

       
        if (pelicula.getIdpelicula() == null) {
             model.addAttribute("error", "ID de Película no proporcionado para la actualización");
             return "error";
        }

      
        pelicula.setGenero(generoOpt.get());

        
        cineService.guardarPelicula(pelicula);

        
        return "redirect:/peliculas";
    }

   
    @GetMapping("/eliminar/{id}")
    public String eliminarPelicula(@PathVariable Integer id) {
        cineService.eliminarPelicula(id);
       
        return "redirect:/peliculas";
    }
}
