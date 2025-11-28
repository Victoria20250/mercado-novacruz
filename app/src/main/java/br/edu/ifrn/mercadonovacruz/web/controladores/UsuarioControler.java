package br.edu.ifrn.mercadonovacruz.web.controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import br.edu.ifrn.mercadonovacruz.persistencia.modelo.Usuario;
import br.edu.ifrn.mercadonovacruz.persistencia.repositorio.UsuarioRepository;
import jakarta.servlet.http.HttpSession;

@Controller
@RequestMapping("/usuarios")
public class UsuarioControler {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @GetMapping("/novo")
    public String formulario(Model model) {
        model.addAttribute("usuario", new Usuario());
        return "usuarios/formulario-usuario";
    }

    @PostMapping("/salvar")
    public String salvar(Usuario usuario) {
        usuario.setTipo("CLIENTE");
        usuarioRepository.save(usuario);
        return "redirect:/login"; 
    }

    // NOVO: Exibir Perfil do Usuário
    @GetMapping("/perfil")
    public String verPerfil(Model model, HttpSession session) {
        Usuario usuario = (Usuario) session.getAttribute("usuarioLogado");
        if (usuario == null) {
            return "redirect:/login";
        }
        model.addAttribute("usuario", usuario);
        return "usuarios/perfil";
    }
}