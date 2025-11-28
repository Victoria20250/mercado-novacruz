package br.edu.ifrn.mercadonovacruz.web.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import br.edu.ifrn.mercadonovacruz.persistencia.modelo.Categoria;
import br.edu.ifrn.mercadonovacruz.persistencia.repositorio.CategoriaRepository;

@Controller
@RequestMapping("/categorias")
public class CategoriaControler {

    @Autowired
    private CategoriaRepository categoriaRepository;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "categorias/lista-categorias";
    }

    @GetMapping("/nova")
    public String formulario(Model model) {
        model.addAttribute("categoria", new Categoria());
        return "categorias/formulario-categoria";
    }

    @PostMapping
    public String salvar(@ModelAttribute Categoria categoria) {
        categoriaRepository.save(categoria);
        return "redirect:/categorias";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        Categoria categoria = categoriaRepository.findById(id).orElse(null);
        if (categoria != null) {
            model.addAttribute("categoria", categoria);
            return "categorias/formulario-categoria";
        }
        return "redirect:/categorias";
    }

    @GetMapping("/deletar/{id}")
    public String deletar(@PathVariable("id") Long id) {
        categoriaRepository.deleteById(id);
        return "redirect:/categorias";
    }
}