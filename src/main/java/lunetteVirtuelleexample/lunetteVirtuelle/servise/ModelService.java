package lunetteVirtuelleexample.lunetteVirtuelle.servise;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import lunetteVirtuelleexample.lunetteVirtuelle.model.Lunette;
import lunetteVirtuelleexample.lunetteVirtuelle.model.Marque;
import lunetteVirtuelleexample.lunetteVirtuelle.repository.MarqueRepository;

@RestController
@RequestMapping("/api/marques")
@CrossOrigin(origins="https://localhost:4200")
public class ModelService {
	@Autowired
    private MarqueRepository marqueRepository;
 // ✅ Récupérer toutes les marques
    @GetMapping
    public List<Marque> getLunettes() {
    	return marqueRepository.findAll();
    }

}
