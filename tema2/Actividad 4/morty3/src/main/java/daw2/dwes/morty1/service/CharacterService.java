package daw2.dwes.morty1.service;

import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.model.Character;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CharacterService {

    private final CharacterRepository repository;

    public CharacterService(CharacterRepository repository) {
        this.repository = repository;
    }

    public List<Character> findAll() {
        return repository.findAll();
    }

    public Character findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    @Transactional
    public void borrarPersonaje(Long id) {
        repository.borrarPersonaje(id);
    }

    @Transactional
    public void insertarPersonaje(
            String name,
            String status,
            String species,
            String type,
            String gender,
            Long locationId,
            String image,
            Float weight,
            Float height) {

        repository.insertarPersonaje(
                name,
                status,
                species,
                type,
                gender,
                locationId,
                image,
                weight,
                height
        );
    }
    @Transactional
    public void initializaCharacter(Character character){
        repository.save(character);
    }

    public List<Character> filtrarCharacters(String name, String location_name) {
        name = name.trim();
        location_name=location_name.trim();

        boolean hasName = name != null && !name.isBlank();
        boolean hasLocation = location_name != null && !location_name.isBlank();

        if (hasName && hasLocation) {
            return repository.findCharacterByNameIgnoreCaseAndLocation_NameIgnoreCase(name, location_name);
        } else if (hasLocation) {
            return repository.findCharacterByLocation_NameIgnoreCase(location_name);
        } else if (hasName) {
            return repository.findCharacterByNameIgnoreCase(name);
        } else {
            return repository.findAll();
        }
    }
}