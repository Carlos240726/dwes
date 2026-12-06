package daw2.dwes.examen.service;

import daw2.dwes.examen.dto.PlayerFormDTO;
import daw2.dwes.examen.model.Player;
import daw2.dwes.examen.model.Team;
import daw2.dwes.examen.repository.PlayerRepository;
import daw2.dwes.examen.repository.TeamRepository;
import jakarta.persistence.EntityManager;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.validation.BindingResult;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PlayerService {

    private final PlayerRepository players;
    private final TeamRepository teams;
    private final EntityManager entityManager;

    public List<Player> searchPlayers(String prefix) {
        return players.findByNameStartingWithIgnoreCaseOrTeam_NameStartingWithIgnoreCaseOrderByNameAsc(
                prefix, prefix);
    }

    public Player findPlayer(String dni) {
        return players.findById(dni).orElse(null);
    }

    // Con players.save(player), la transacción del repositorio bastaría. persist necesita una activa.
    @Transactional
    public void createPlayer(PlayerFormDTO form, BindingResult errors) {
        if (players.existsById(form.getDni())) {
            errors.rejectValue("dni", "duplicate", "Ya existe un jugador con ese DNI.");
        }

        Team team = teams.findById(form.getTeamId()).orElse(null);
        if (team == null) {
            errors.rejectValue("teamId", "unknown", "Selecciona un equipo existente.");
        }

        if (errors.hasErrors()) {
            return;
        }

        Player player = new Player();
        player.setDni(form.getDni());
        player.setName(form.getName());
        player.setSalary(form.getSalary());
        player.setJerseyNumber(form.getJerseyNumber());
        player.setTeam(team);
        entityManager.persist(player);
    }

    // Para un borrado simple basta la transacción del repositorio. Aquí agrupa la baja y el cambio de capitán.
    @Transactional
    public boolean deletePlayer(String dni) {
        Player player = findPlayer(dni);
        if (player == null) {
            return false;
        }

        Team captainedTeam = player.getCaptainedTeam();
        if (captainedTeam != null) {
            captainedTeam.setCaptain(null);
            players.flush();
        }

        players.delete(player);
        return true;
    }
}
