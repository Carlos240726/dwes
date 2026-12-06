package daw2.dwes.examen.repository;

import daw2.dwes.examen.model.Team;
import org.springframework.data.jpa.repository.JpaRepository;
// import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TeamRepository extends JpaRepository<Team, Long> {

    // @Query("select team from Team team order by team.name")
    List<Team> findAllByOrderByNameAsc();
}
