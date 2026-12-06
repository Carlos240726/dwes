package daw2.dwes.examen.controller;

import daw2.dwes.examen.model.Equipo;
import daw2.dwes.examen.model.Liga;
import daw2.dwes.examen.model.dto.EquipoDTO;
import daw2.dwes.examen.service.EquipoService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/equipos")
public class EquipoController {
    private final EquipoService service;
    public EquipoController(EquipoService service){
        this.service = service;
    }
    @GetMapping("/crear")
    public String crearEquipo(Model model){
        model.addAttribute("equipo", new EquipoDTO());
        model.addAttribute("league", Liga.values());
        return "equipos/formulario";
    }

    @PostMapping("/guardar")
    public String guardarEquipo(@ModelAttribute EquipoDTO equipoDTO){
        service.guardar(equipoDTO);
        return "redirect:/jugadores/crear";
    }
}
