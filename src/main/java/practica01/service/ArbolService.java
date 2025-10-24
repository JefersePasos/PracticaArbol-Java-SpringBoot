package practica01.service;

import practica01.model.Arbol;
import practica01.repository.ArbolRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ArbolService {

    private final ArbolRepository arbolRepository;

    public ArbolService(ArbolRepository arbolRepository) {
        this.arbolRepository = arbolRepository;
    }

    public List<Arbol> listar() {
        return arbolRepository.findAll();
    }

    public Arbol guardar(Arbol arbol) {
        return arbolRepository.save(arbol);
    }

    public Arbol obtenerPorId(Long id) {
        return arbolRepository.findById(id).orElse(null);
    }

    public void eliminar(Long id) {
        arbolRepository.deleteById(id);
    }
}