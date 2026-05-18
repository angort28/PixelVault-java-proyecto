package com.angie.angie_ml;

import com.angie.angie_ml.model.Juego;
import com.angie.angie_ml.model.Usuario;

import com.angie.angie_ml.repository.JuegoRepository;
import com.angie.angie_ml.repository.UsuarioRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class StoreController {

    @Autowired
    private JuegoRepository juegoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    // =========================
    // LOGIN
    // =========================

    @GetMapping("/")
    public String index() {
        return "login";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @PostMapping("/login")
    public String processLogin() {

        return "redirect:/products";
    }

    // =========================
    // REGISTER
    // =========================

    @GetMapping("/register")
    public String register() {
        return "register";
    }

    @PostMapping("/register")
    public String processRegister(
            @RequestParam String nombre,
            @RequestParam String username,
            @RequestParam String password
    ) {

        Usuario usuario = new Usuario();

        usuario.setNombre(nombre);
        usuario.setUsername(username);
        usuario.setPassword(password);

        usuarioRepository.save(usuario);

        return "redirect:/products";
    }

    // =========================
    // PRODUCTS
    // =========================

    @GetMapping("/products")
    public String products(Model model) {

        List<Juego> juegos = juegoRepository.findAll();

        model.addAttribute("juegos", juegos);

        return "products";
    }

    // =========================
    // CLICKS EN JUEGOS
    // =========================

    @PostMapping("/click/{nombre}")
    public String registrarClick(@PathVariable String nombre) {

        Juego juego = juegoRepository.findByNombre(nombre);

        if (juego != null) {

            juego.setClicks(juego.getClicks() + 1);

            juegoRepository.save(juego);
        }

        return "redirect:/products";
    }
}