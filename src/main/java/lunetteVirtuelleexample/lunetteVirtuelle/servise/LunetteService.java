package lunetteVirtuelleexample.lunetteVirtuelle.servise;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import jakarta.persistence.criteria.Predicate;
import lunetteVirtuelleexample.lunetteVirtuelle.dto.FiltresLunetteDTO;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.*;
import lunetteVirtuelleexample.lunetteVirtuelle.exception.NotFoundLunetteException;
import lunetteVirtuelleexample.lunetteVirtuelle.model.Lunette;
import lunetteVirtuelleexample.lunetteVirtuelle.model.*;
import lunetteVirtuelleexample.lunetteVirtuelle.repository.LunetteRepository;
import lunetteVirtuelleexample.lunetteVirtuelle.repository.MarqueRepository;

@RestController
@RequestMapping("/api/lunettes")
@CrossOrigin(origins="https://localhost:4200")
public class LunetteService {
	@Autowired
    private LunetteRepository lunetteRepository;
    @Autowired
    private MarqueRepository marqueRepository;
    // ✅ Récupérer toutes les lunettes par page
    @GetMapping("/pageOperations")
    public Page<Lunette> getLunettes(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "4") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return lunetteRepository.findAll(pageable);
    }
 // ✅ Récupérer toutes les lunettes liste
    @GetMapping("/listeLunette")
    public List<Lunette> getLunettes() {
        return lunetteRepository.findAll();
    }
 // Récupérer une lunette par ID
    @GetMapping("/{id}")
    public ResponseEntity<Lunette> getLunetteById(@PathVariable Long id) throws NotFoundLunetteException{
       Lunette lunette = lunetteRepository.findById(id).orElseThrow(() -> new NotFoundLunetteException("lunette not exist with id :" + id));
		return ResponseEntity.ok(lunette);
    }

    // ✅ Créer une nouvelle lunette (avec l'ID de la marque)
    @PostMapping
    public ResponseEntity<Lunette> createLunette(@RequestBody Lunette lunette) {
        return ResponseEntity.ok(lunetteRepository.save(lunette));
    }
    
    // ✅ Modifier une lunette
    /*@PutMapping("/{id}")
    public ResponseEntity<Lunette> updateLunette(@PathVariable Long id, @RequestBody Lunette updatedLunette) {
        Optional<Lunette> optionalLunette = lunetteRepository.findById(id);
        if (optionalLunette.isEmpty()) return ResponseEntity.notFound().build();

        Lunette lunette = optionalLunette.get();
        lunette.setNom(updatedLunette.getNom());
        lunette.setCouleur(updatedLunette.getCouleur());
        lunette.setForme(updatedLunette.getForme());
        lunette.setMatiere(updatedLunette.getMatiere());
        lunette.setMontage(updatedLunette.getMontage());
        lunette.setImageUrl(updatedLunette.getImageUrl());

        if (updatedLunette.getMarque() != null) {
            Optional<Marque> marque = marqueRepository.findById(updatedLunette.getMarque().getId());
            marque.ifPresent(lunette::setMarque);
        }

        return ResponseEntity.ok(lunetteRepository.save(lunette));
    }*/

    // ✅ Supprimer une lunette
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLunette(@PathVariable Long id) {
        if (!lunetteRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        lunetteRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ Rechercher toutes les lunettes d'une marque
    /*@GetMapping("/marque/{marqueId}")
    public Page<Lunette> getLunettesByMarque(
            @PathVariable Long marqueId,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "4") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return lunetteRepository.findByMarque_Id(marqueId, pageable);
    }*/
 /*// ✅ Rechercher toutes les lunettes d'une couleur
    @GetMapping("/couleur/{couleur}")
    public Page<Lunette> getLunettesByCouleur(
            @PathVariable String couleur,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "4") int size) {
        Pageable pageable = PageRequest.of(page, size);

        Couleur couleurEnum;
        try {
            couleurEnum = Couleur.valueOf(couleur.toUpperCase());  // Conversion String -> Enum
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Couleur inconnue: " + couleur);
        }

        return lunetteRepository.findByCouleur(couleurEnum, pageable);
    }
 // ✅ Rechercher toutes les lunettes d'une Categorie
    @GetMapping("/categorie/{categorie}")
    public Page<Lunette> getLunettesByCategorie(
            @PathVariable Categorie categorie,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "4") int size) {
        Pageable pageable = PageRequest.of(page, size);
        return lunetteRepository.findByCategorie(categorie, pageable);
    }*/
    public Specification<Lunette> creerSpecification(FiltresLunetteDTO filtres) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filtres.getCategories() != null && !filtres.getCategories().isEmpty()) {
                predicates.add(root.get("categorie").in(filtres.getCategories()));
            }

            if (filtres.getMarques() != null && !filtres.getMarques().isEmpty()) {
                predicates.add(root.get("marque").get("id").in(filtres.getMarques()));
            }

            if (filtres.getCouleurs() != null && !filtres.getCouleurs().isEmpty()) {
                predicates.add(root.get("couleur").in(filtres.getCouleurs()));
            }

            if (filtres.getFormes() != null && !filtres.getFormes().isEmpty()) {
                predicates.add(root.get("forme").in(filtres.getFormes()));
            }

            if (filtres.getMatieres() != null && !filtres.getMatieres().isEmpty()) {
                predicates.add(root.get("matiere").in(filtres.getMatieres()));
            }

            if (filtres.getMontages() != null && !filtres.getMontages().isEmpty()) {
                predicates.add(root.get("montage").in(filtres.getMontages()));
            }

            if (filtres.getGenres() != null && !filtres.getGenres().isEmpty()) {
                predicates.add(root.get("genre").in(filtres.getGenres()));
            }


            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
    public Page<Lunette> rechercherParFiltres(FiltresLunetteDTO filtres, Pageable pageable) {
        Specification<Lunette> spec = creerSpecification(filtres);
        return lunetteRepository.findAll(spec, pageable);
    }
    @PostMapping("/search")
    public Page<Lunette> rechercherLunettes(
        @RequestBody FiltresLunetteDTO filtres,
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "4") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return this.rechercherParFiltres(filtres, pageable);
    }

 // ✅ ajouter un like 
    @PostMapping("/{lunetteId}/like")
    public ResponseEntity<Lunette> addLike(@PathVariable Long lunetteId) throws NotFoundLunetteException {
    	Lunette lunette=lunetteRepository.findById(lunetteId).orElseThrow(() -> new NotFoundLunetteException("lunette not exist with id :" +lunetteId));
    	lunette.setLike(lunette.getLike()+1);
        return ResponseEntity.ok(lunetteRepository.save(lunette));
    }
 // ✅suprimer un like 
    @PostMapping("/{lunetteId}/unlike")
    public ResponseEntity<Lunette> removeLike(@PathVariable Long lunetteId) throws NotFoundLunetteException {
    	Lunette lunette=lunetteRepository.findById(lunetteId).orElseThrow(() -> new NotFoundLunetteException("lunette not exist with id :" +lunetteId));
    	lunette.setLike(lunette.getLike()-1);
        return ResponseEntity.ok(lunetteRepository.save(lunette));
    }
    




	

}
