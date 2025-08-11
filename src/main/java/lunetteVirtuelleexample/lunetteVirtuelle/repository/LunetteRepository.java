package lunetteVirtuelleexample.lunetteVirtuelle.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import lunetteVirtuelleexample.lunetteVirtuelle.enums.*;
import lunetteVirtuelleexample.lunetteVirtuelle.model.Lunette;

@Repository
public interface LunetteRepository extends JpaRepository<Lunette, Long> , JpaSpecificationExecutor<Lunette>{
	// Exemple : chercher les lunettes par marque
	Page<Lunette> findByMarque_Id(Long marqueId, Pageable pageable);


    // Exemple : chercher par couleur
    Page<Lunette> findByCouleur(Couleur couleur,Pageable pageable);
    Page<Lunette> findByCategorie(Categorie categorie,Pageable pageable);
    
    /*
     * REPOSITORY – méthode personnalisée
Si tu veux un filtrage combiné et dynamique, tu dois utiliser Specification (via JpaSpecificationExecutor) ou QueryDSL.
     */
    /*
     * ✅ Quelle est la méthode la plus utilisée ?
👉 La méthode la plus utilisée et recommandée pour les recherches multi-critères dynamiques est :

🔷 JpaSpecificationExecutor avec Specification<T>
C’est la méthode officielle et flexible fournie par Spring Data JPA pour construire dynamiquement des requêtes avec des conditions optionnelles.
     */

}
