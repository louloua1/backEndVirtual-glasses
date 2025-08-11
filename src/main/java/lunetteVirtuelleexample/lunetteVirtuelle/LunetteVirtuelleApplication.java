package lunetteVirtuelleexample.lunetteVirtuelle;

import java.util.List;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import lunetteVirtuelleexample.lunetteVirtuelle.enums.*;
import lunetteVirtuelleexample.lunetteVirtuelle.model.*;
import lunetteVirtuelleexample.lunetteVirtuelle.repository.LunetteRepository;
import lunetteVirtuelleexample.lunetteVirtuelle.repository.MarqueRepository;


@SpringBootApplication
public class LunetteVirtuelleApplication {

	@Bean
	CommandLineRunner start(MarqueRepository marqueRepository, LunetteRepository lunetteRepository) {
	    return args -> {
	    	Marque m1 = new Marque();
	    	m1.setName("Ray-Ban");
	    	m1.setLogoUrl("https://logo.rayban.com");

	    	Marque m2 = new Marque();
	    	m2.setName("Oakley");
	    	m2.setLogoUrl("https://logo.oakley.com");

	    	Marque m3 = new Marque();
	    	m3.setName("Gucci");
	    	m3.setLogoUrl("https://logo.gucci.com");

	    	List<Marque> marques = List.of(m1, m2, m3);
	        marqueRepository.saveAll(marques);

	        for (Marque marque : marques) {
	            for (int i = 1; i <= 10; i++) {
	                Lunette lunette = new Lunette();
	                lunette.setNom(marque.getName() + " Model " + i);
	                lunette.setGenres(Genre.values()[(int) (Math.random() * Genre.values().length)]);
	                lunette.setCouleur(Couleur.values()[(int) (Math.random() * Couleur.values().length)]);
	                lunette.setForme(FormeLunette.values()[(int) (Math.random() * FormeLunette.values().length)]);
	                lunette.setMatieres(Matiere.values()[(int) (Math.random() * Matiere.values().length)]);
	                lunette.setMontage(Montage.values()[(int) (Math.random() * Montage.values().length)]);
	                lunette.setCategorie(Categorie.values()[(int) (Math.random() * Montage.values().length)]);
	                double prix = 100.0 + Math.random() * 200.0;
	                lunette.setPrix(Math.round(prix * 100.0) / 100.0); 
	                lunette.setImageUrl("assets/glasses/model" + i + ".png");
	                lunette.setModel3DPath("model"+i+".glb");
	                lunette.setMarque(marque);

	                lunetteRepository.save(lunette);
	            }
	        }
	    };
	}
	//D:\LIG 3ème\ProjetStage\virtual-glassesAncien\virtual-glasses\src\assets\glasses\model1.png
	public static void main(String[] args) {
		SpringApplication.run(LunetteVirtuelleApplication.class, args);
	}

}
