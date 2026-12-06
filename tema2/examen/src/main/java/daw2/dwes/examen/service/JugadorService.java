package daw2.dwes.examen.service;

import daw2.dwes.examen.model.Jugador;
import daw2.dwes.examen.model.dto.JugadorDTO;
import daw2.dwes.examen.repository.JugadorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JugadorService {
    private final JugadorRepository jugadorRepository;

    public JugadorService(JugadorRepository jugadorRepository){
        this.jugadorRepository = jugadorRepository;
    }

    public void guardar(JugadorDTO jugadorDTO){
        Jugador jugador = new Jugador();
        jugador.setDni(jugadorDTO.getDni());
        jugador.setName(jugadorDTO.getName());
        jugador.setSalario(jugadorDTO.getSalario());
        jugador.setDorsal(jugadorDTO.getDorsal());
        jugador.setEquipo(jugadorDTO.getEquipo());
        jugador.setCapitan(jugadorDTO.getCapitan());

        jugadorRepository.save(jugador);
    }
    public List<Jugador> findAll(){
        return jugadorRepository.findAll();
    }
    public void borrado(String dni){
        jugadorRepository.deleteById(dni);
    }
    public Jugador detalles(String dni){return jugadorRepository.findById(dni).orElse(null);}
}
