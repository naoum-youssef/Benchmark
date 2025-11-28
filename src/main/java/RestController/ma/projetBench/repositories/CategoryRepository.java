package RestController.ma.projetBench.repositories;

import RestController.ma.projetBench.entities.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {}
