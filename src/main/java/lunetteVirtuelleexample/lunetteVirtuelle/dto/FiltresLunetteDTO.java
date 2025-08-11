package lunetteVirtuelleexample.lunetteVirtuelle.dto;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.*;
import lunetteVirtuelleexample.lunetteVirtuelle.model.Marque;
@Setter
@Getter
public class FiltresLunetteDTO {
	public List<Categorie> categories;
    public List<Long> marques;
    public List<Couleur> couleurs;
    public List<FormeLunette> formes;
    public List<Genre> genres;
    public List<Montage> montages;
    public List<Matiere> matieres;

}
