package daw2.dwes.examen.service;

import daw2.dwes.examen.dto.TeamFormDTO;
import daw2.dwes.examen.model.Player;
import daw2.dwes.examen.model.Team;
import daw2.dwes.examen.repository.PlayerRepository;
import daw2.dwes.examen.repository.TeamRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class TeamService {

    private final TeamRepository teams;
    private final PlayerRepository players;

    public List<Team> listTeams() {
        return teams.findAllByOrderByNameAsc();
    }

    public Team findTeam(Long id) {
        return teams.findById(id).orElse(null);
    }

    public void createTeam(TeamFormDTO form) {
        Team team = new Team();
        team.setName(form.getName());
        team.setFoundingDate(form.getFoundingDate());
        team.setLeague(form.getLeague());
        teams.save(team);
    }

    // Con un save explícito, bastaría la transacción del repositorio. Aquí JPA guarda el cambio al confirmar.
    @Transactional
    public boolean updateCaptain(Long teamId, String captainDni) {
        Team team = findTeam(teamId);
        if (team == null) {
            return false;
        }

        if (captainDni.isEmpty()) {
            team.setCaptain(null);
            return true;
        }

        Player captain = players.findById(captainDni).orElse(null);
        if (captain == null || !teamId.equals(captain.getTeam().getId())) {
            return false;
        }

        team.setCaptain(captain);
        return true;
    }
}
