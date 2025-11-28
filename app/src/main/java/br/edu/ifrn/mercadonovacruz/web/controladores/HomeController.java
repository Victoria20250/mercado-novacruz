package br.edu.ifrn.mercadonovacruz.web.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import br.edu.ifrn.mercadonovacruz.persistencia.repositorio.ProdutoRepository;

@Controller
public class HomeController {

    @Autowired
    private ProdutoRepository produtoRepository;

    @GetMapping("/")
    public String index(Model model) {
        // Mostra alguns produtos em destaque na Home
        model.addAttribute("produtos", produtoRepository.findAll());
        return "index";
    }
}