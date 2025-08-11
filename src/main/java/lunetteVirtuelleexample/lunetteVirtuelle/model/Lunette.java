package lunetteVirtuelleexample.lunetteVirtuelle.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.Categorie;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.Couleur;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.FormeLunette;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.Genre;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.Matiere;
import lunetteVirtuelleexample.lunetteVirtuelle.enums.Montage;
import jakarta.persistence.*;

@Entity
@Getter
@Setter
public class Lunette {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    @Enumerated(EnumType.STRING)
    private Couleur couleur;

    @Enumerated(EnumType.STRING)
    private FormeLunette forme;

    @Enumerated(EnumType.STRING)
    private Matiere matieres;

    @Enumerated(EnumType.STRING)
    private Montage montage;
    @Enumerated(EnumType.STRING)
    private Categorie categorie;
    private double prix;
    @Column(name = "like_count", nullable = false, columnDefinition = "int default 0")
    private int like = 0;
    @Enumerated(EnumType.STRING)
    private Genre genres;
    
    private String imageUrl; // pour afficher une photo de la lunette (optionnel)
    private String model3DPath;
    @ManyToOne
    @JoinColumn(name = "marque_id",nullable=false)
    private Marque marque;
	

}
