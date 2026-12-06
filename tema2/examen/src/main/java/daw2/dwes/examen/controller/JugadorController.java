package daw2.dwes.examen.controller;

import daw2.dwes.examen.model.dto.JugadorDTO;
import daw2.dwes.examen.service.EquipoService;
import daw2.dwes.examen.service.JugadorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/jugadores")
public class JugadorController {
    private final JugadorService service;
    private final EquipoService equipoService;
    public JugadorController(JugadorService service, EquipoService equipoService){this.service = service; this.equipoService = equipoService;}

    @GetMapping("/crear")
    public String crearJugador(Model model){
        model.addAttribute("jugador", new JugadorDTO());
        model.addAttribute("equipos", equipoService.findAll());
        return "jugadores/formulario";
    }
    @PostMapping("/guardar")
    public String guardarJugador(@ModelAttribute JugadorDTO jugadorDTO){
        service.guardar(jugadorDTO);
        return "redirect:/jugadores";
    }
    @GetMapping
    public String listado(Model model){
        model.addAttribute("jugadores", service.findAll());
        return "jugadores/listado";
    }
    @GetMapping("/delete/{dni}")
    public String borrado(@PathVariable String dni){
        service.borrado(dni);
        return "redirect:/jugadores";
    }
    @GetMapping("/detalles/{dni}")
    public String detalle(@PathVariable String dni, Model model){
        model.addAttribute("jugador", service.detalles(dni));
        return "jugadores/detalles";
    }
}
