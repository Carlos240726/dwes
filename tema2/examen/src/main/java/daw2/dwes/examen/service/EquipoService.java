package daw2.dwes.examen.service;

import daw2.dwes.examen.model.Equipo;
import daw2.dwes.examen.model.dto.EquipoDTO;
import daw2.dwes.examen.repository.EquipoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EquipoService {
    private final EquipoRepository repository;
    public EquipoService(EquipoRepository repository){
        this.repository = repository;
    }
    public List<Equipo> findAll(){return repository.findAll();}

    public void guardar(EquipoDTO equipoDTO){
        Equipo equipo = new Equipo();

        equipo.setId(equipoDTO.getId());
        equipo.setName(equipoDTO.getName());
        equipo.setFoundation(equipoDTO.getFoundation());
        equipo.setLeague(equipoDTO.getLeague());

        repository.save(equipo);
    }
}
