package br.edu.ifrn.mercadonovacruz.web.controladores;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.transaction.annotation.Transactional;

import br.edu.ifrn.mercadonovacruz.persistencia.modelo.ItemVenda;
import br.edu.ifrn.mercadonovacruz.persistencia.modelo.Produto;
import br.edu.ifrn.mercadonovacruz.persistencia.modelo.Usuario;
import br.edu.ifrn.mercadonovacruz.persistencia.modelo.Venda;
import br.edu.ifrn.mercadonovacruz.persistencia.repositorio.ProdutoRepository;
import br.edu.ifrn.mercadonovacruz.persistencia.repositorio.VendaRepository;
import jakarta.servlet.http.HttpSession;

@Controller
public class VendasControler {

    @Autowired private ProdutoRepository produtoRepository;
    @Autowired private VendaRepository vendaRepository;

    // 1. TELA DO CARRINHO
    @GetMapping("/vendas/nova")
    public String telaCarrinho(Model model, HttpSession session) {
        Venda vendaAtual = (Venda) session.getAttribute("vendaAtual");
        
        // Se não tiver carrinho, cria um novo
        if (vendaAtual == null) {
            vendaAtual = new Venda();
            session.setAttribute("vendaAtual", vendaAtual);
        }
        
        model.addAttribute("venda", vendaAtual);
        return "vendas/carrinho";
    }

    // 2. ADICIONAR ITEM (CORRIGIDO PARA NÃO DAR ERRO NULL)
    @PostMapping("/vendas/adicionar-item")
    public String adicionarItem(@RequestParam Long produtoId, 
                                @RequestParam Integer quantidade, 
                                HttpSession session,
                                RedirectAttributes redirect) {
        
        // Recupera o carrinho da sessão
        Venda vendaAtual = (Venda) session.getAttribute("vendaAtual");

        // CORREÇÃO: Se o carrinho não existir (primeira compra), cria agora!
        if (vendaAtual == null) {
            vendaAtual = new Venda();
            session.setAttribute("vendaAtual", vendaAtual);
        }

        Optional<Produto> produtoOpt = produtoRepository.findById(produtoId);

        if (produtoOpt.isPresent() && quantidade > 0) {
            Produto produto = produtoOpt.get();
            
            // Verifica estoque
            if (produto.getQuantidadeEstoque() >= quantidade) {
                ItemVenda item = new ItemVenda();
                item.setProduto(produto);
                item.setQuantidade(quantidade);
                item.setPrecoUnitario(produto.getPreco());
                
                vendaAtual.adicionarItem(item);
                
                // Salva o estado atualizado na sessão
                session.setAttribute("vendaAtual", vendaAtual); 
                
                redirect.addFlashAttribute("sucesso", "Produto adicionado ao carrinho!");
            } else {
                redirect.addFlashAttribute("erro", "Estoque insuficiente! Restam apenas " + produto.getQuantidadeEstoque() + " unidades.");
            }
        } else {
            redirect.addFlashAttribute("erro", "Produto inválido.");
        }

        // Redireciona sempre para a visão do carrinho para confirmar a ação
        return "redirect:/vendas/nova"; 
    }

    // 3. CANCELAR / LIMPAR CARRINHO
    @GetMapping("/vendas/cancelar")
    public String cancelarVenda(HttpSession session) {
        session.removeAttribute("vendaAtual");
        return "redirect:/vendas/nova";
    }

    // 4. FINALIZAR COMPRA
    @PostMapping("/vendas/finalizar")
    @Transactional
    public String finalizarVenda(HttpSession session, RedirectAttributes redirect) {
        Venda vendaAtual = (Venda) session.getAttribute("vendaAtual");
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");

        // Obriga login
        if (usuario == null) {
            return "redirect:/login"; 
        }

        if (vendaAtual != null && !vendaAtual.getItens().isEmpty()) {
            vendaAtual.setUsuario(usuario); // Vincula ao usuário logado
            
            // Salva a venda
            vendaRepository.save(vendaAtual);

            // Baixa de estoque
            for (ItemVenda item : vendaAtual.getItens()) {
                Produto prod = item.getProduto();
                prod.setQuantidadeEstoque(prod.getQuantidadeEstoque() - item.getQuantidade());
                produtoRepository.save(prod);
            }

            session.removeAttribute("vendaAtual"); // Limpa carrinho
            redirect.addFlashAttribute("sucesso", "Pedido #" + vendaAtual.getId() + " realizado com sucesso!");
            return "redirect:/meus-pedidos";
        } 
        
        redirect.addFlashAttribute("erro", "Carrinho vazio!");
        return "redirect:/vendas/nova";
    }

    // 5. MEUS PEDIDOS
    @GetMapping("/meus-pedidos")
    public String meusPedidos(Model model, HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        
        if (usuario == null) {
            return "redirect:/login";
        }

        model.addAttribute("vendas", vendaRepository.findByUsuarioIdOrderByDataHoraDesc(usuario.getId()));
        return "usuarios/meus-pedidos";
    }
}