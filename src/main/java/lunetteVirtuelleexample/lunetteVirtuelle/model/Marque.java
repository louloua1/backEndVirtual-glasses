package lunetteVirtuelleexample.lunetteVirtuelle.model;

import java.util.ArrayList;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import lombok.*;

@Entity
@Data
@Getter
@Setter
public class Marque {
	@Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	@Column(nullable = false,unique=true)
	private String name;
	private String logoUrl;
	@OneToMany(mappedBy = "marque",fetch=FetchType.EAGER)
	@JsonProperty(access=JsonProperty.Access.WRITE_ONLY)
	private List<Lunette> lunettes = new ArrayList<>();

}
