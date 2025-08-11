package lunetteVirtuelleexample.lunetteVirtuelle.servise;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lunetteVirtuelleexample.lunetteVirtuelle.enums.Categorie;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.Couleur;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.FormeLunette;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.Genre;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.Matiere;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.Montage;

@RestController
@RequestMapping("/api/enums")
@CrossOrigin(origins="https://localhost:4200")
public class EnumService {
/////////*******importer les enumerateurs**********/////////
@GetMapping("/genre")
public Genre[] getGenres() {
    return Genre.values();
}
@GetMapping("/categorie")
public Categorie[] getCategorie() {
    return Categorie.values();
}
@GetMapping("/forme")
public FormeLunette[] getFormes() {
    return FormeLunette.values();
}
@GetMapping("/matiere")
public Matiere[] getMatieres() {
    return Matiere.values();
}
@GetMapping("/montage")
public Montage[] getMontages() {
    return Montage.values();
}
@GetMapping("/couleur")
public Couleur[] getCouleurs() {
    return Couleur.values();
}

}
