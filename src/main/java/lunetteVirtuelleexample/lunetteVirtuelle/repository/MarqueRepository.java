package lunetteVirtuelleexample.lunetteVirtuelle.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import lunetteVirtuelleexample.lunetteVirtuelle.model.Marque;

@Repository
public interface MarqueRepository extends JpaRepository<Marque,Long>{
	Marque findByName(String name);

}
