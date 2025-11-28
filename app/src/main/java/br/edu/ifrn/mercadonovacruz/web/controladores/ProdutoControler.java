package br.edu.ifrn.mercadonovacruz.web.controladores;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import br.edu.ifrn.mercadonovacruz.persistencia.modelo.Produto;
import br.edu.ifrn.mercadonovacruz.persistencia.repositorio.ProdutoRepository;
import br.edu.ifrn.mercadonovacruz.persistencia.repositorio.CategoriaRepository;
import jakarta.validation.Valid;

@Controller
public class ProdutoControler {

    @Autowired private ProdutoRepository produtoRepository;
    @Autowired private CategoriaRepository categoriaRepository;

    // 1. CATÁLOGO DE PRODUTOS (Para Clientes) - Com Filtro
    @GetMapping("/produtos")
    public String catalogo(@RequestParam(required = false) Long categoriaId, Model model) {
        List<Produto> produtos;
        
        if (categoriaId != null) {
            produtos = produtoRepository.findByCategoriaId(categoriaId);
            model.addAttribute("categoriaAtiva", categoriaId);
        } else {
            produtos = produtoRepository.findAll();
        }

        model.addAttribute("produtos", produtos);
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "produtos/catalogo"; // Novo HTML visual
    }

    // 2. LISTA DE GERENCIAMENTO (Apenas Vendedores)
    @GetMapping("/admin/produtos")
    public String gerenciar(Model model) {
        model.addAttribute("produtos", produtoRepository.findAll());
        return "produtos/lista-gerencia"; // Antigo lista-produtos (Tabela)
    }

    // 3. Formulário de Cadastro
    @GetMapping("/admin/produtos/novo")
    public String formulario(Model model) {
        Produto produto = new Produto();
        produto.setQuantidadeEstoque(0);
        produto.setEstoqueMinimo(5);
        
        model.addAttribute("produto", produto);
        model.addAttribute("categorias", categoriaRepository.findAll());
        return "produtos/formulario-produto";
    }

    // 4. Salvar Produto
    @PostMapping("/admin/produtos/salvar")
    public String salvar(@Valid @ModelAttribute Produto produto, BindingResult result, Model model) {
        // Validações (simplificadas para caber)
        if (produto.getPreco() != null && produto.getPreco().compareTo(BigDecimal.ZERO) <= 0) {
            result.rejectValue("preco", "erro.precoInvalido", "Preço deve ser maior que zero.");
        }

        if (result.hasErrors()) {
            model.addAttribute("categorias", categoriaRepository.findAll());
            return "produtos/formulario-produto";
        }

        produtoRepository.save(produto);
        return "redirect:/admin/produtos";
    }

    // 5. Editar
    @GetMapping("/admin/produtos/editar/{id}")
    public String editar(@PathVariable("id") Long id, Model model) {
        Produto produto = produtoRepository.findById(id).orElse(null);
        if (produto != null) {
            model.addAttribute("produto", produto);
            model.addAttribute("categorias", categoriaRepository.findAll());
            return "produtos/formulario-produto";
        }
        return "redirect:/admin/produtos";
    }

    // 6. Deletar
    @GetMapping("/admin/produtos/deletar/{id}")
    public String deletar(@PathVariable("id") Long id) {
        produtoRepository.deleteById(id);
        return "redirect:/admin/produtos";
    }
}