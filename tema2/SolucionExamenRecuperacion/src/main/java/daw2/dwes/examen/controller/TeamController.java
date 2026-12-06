package daw2.dwes.examen.controller;

import daw2.dwes.examen.dto.TeamFormDTO;
import daw2.dwes.examen.model.League;
import daw2.dwes.examen.model.Team;
import daw2.dwes.examen.service.TeamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/teams")
@RequiredArgsConstructor
public class TeamController {

    private final TeamService teams;

    @GetMapping
    public String listTeams(Model model) {
        model.addAttribute("teams", teams.listTeams());
        return "teams/list";
    }

    @GetMapping("/new")
    public String showTeamForm(@ModelAttribute("teamForm") TeamFormDTO form, Model model) {
        model.addAttribute("leagues", League.values());
        return "teams/form";
    }

    @PostMapping
    public String createTeam(@Valid @ModelAttribute("teamForm") TeamFormDTO form,
                             BindingResult errors, Model model) {
        if (errors.hasErrors()) {
            return showTeamForm(form, model);
        }

        teams.createTeam(form);
        return "redirect:/teams";
    }

    @GetMapping("/{id}")
    public String showTeam(@PathVariable Long id, Model model) {
        Team team = teams.findTeam(id);
        if (team == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        model.addAttribute("team", team);
        return "teams/detail";
    }

    @PostMapping("/{id}/captain")
    public String updateCaptain(@PathVariable Long id, @RequestParam String captainDni,
                                RedirectAttributes redirectAttributes) {
        if (!teams.updateCaptain(id, captainDni)) {
            redirectAttributes.addFlashAttribute("captainError", "Selecciona un jugador de este equipo.");
        }

        return "redirect:/teams/{id}";
    }
}
