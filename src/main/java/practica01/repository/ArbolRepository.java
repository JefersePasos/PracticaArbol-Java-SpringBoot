package practica01.repository;

import practica01.model.Arbol;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ArbolRepository extends JpaRepository<Arbol, Long> {
}