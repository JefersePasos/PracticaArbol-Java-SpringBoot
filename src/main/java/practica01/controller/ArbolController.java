package practica01.controller;

import practica01.model.Arbol;
import practica01.service.ArbolService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/arboles")
public class ArbolController {

    private final ArbolService arbolService;

    public ArbolController(ArbolService arbolService) {
        this.arbolService = arbolService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("arboles", arbolService.listar());
        model.addAttribute("titulo", "Listado de Árboles");
        return "arbol/listar";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("arbol", new Arbol());
        model.addAttribute("titulo", "Nuevo Árbol");
        return "arbol/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Arbol arbol) {
        arbolService.guardar(arbol);
        return "redirect:/arboles";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Arbol arbol = arbolService.obtenerPorId(id);
        if (arbol == null) {
            return "redirect:/arboles";
        }
        model.addAttribute("arbol", arbol);
        model.addAttribute("titulo", "Editar Árbol");
        return "arbol/formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        arbolService.eliminar(id);
        return "redirect:/arboles";
    }

    @GetMapping("/test-layout")
    public String testLayout(Model model) {
        model.addAttribute("titulo", "Vista de prueba");
        return "test";
    }
}