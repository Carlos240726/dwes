package daw2.dwes.examen.controller;

import daw2.dwes.examen.dto.PlayerFilterDTO;
import daw2.dwes.examen.dto.PlayerFormDTO;
import daw2.dwes.examen.model.Player;
import daw2.dwes.examen.service.PlayerService;
import daw2.dwes.examen.service.TeamService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.server.ResponseStatusException;

@Controller
@RequestMapping("/players")
@RequiredArgsConstructor
public class PlayerController {

    private final PlayerService players;
    private final TeamService teams;

    @GetMapping
    public String listPlayers(@ModelAttribute("filter") PlayerFilterDTO filter, Model model) {
        model.addAttribute("players", players.searchPlayers(filter.getSearchPrefix()));
        return "players/list";
    }

    @GetMapping("/new")
    public String showPlayerForm(@ModelAttribute("playerForm") PlayerFormDTO form, Model model) {
        model.addAttribute("teams", teams.listTeams());
        return "players/form";
    }

    @PostMapping
    public String createPlayer(@Valid @ModelAttribute("playerForm") PlayerFormDTO form,
                               BindingResult errors, Model model) {
        if (!errors.hasErrors()) {
            players.createPlayer(form, errors);
        }
        if (errors.hasErrors()) {
            return showPlayerForm(form, model);
        }
        return "redirect:/players";
    }

    @GetMapping("/detail")
    public String showPlayer(@RequestParam String dni, Model model) {
        Player player = players.findPlayer(dni);
        if (player == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        model.addAttribute("player", player);
        return "players/detail";
    }

    @PostMapping("/delete")
    public String deletePlayer(@RequestParam String dni) {
        if (!players.deletePlayer(dni)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        }
        return "redirect:/players";
    }
}
