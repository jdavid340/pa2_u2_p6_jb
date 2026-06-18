package ec.edu.uce.domain.model;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "pais")
public class Pais {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_pais_generador")
    @SequenceGenerator(name = "seq_pais_generador", sequenceName = "seq_pais", allocationSize = 1)
    @Column(name = "pais_id")
    private Long id;

    @Column(name = "pais_nombre")
    private String nombre;

    @Column(name = "pais_continente")
    private String continente;

    @Column(name = "pais_idioma_oficial")
    private String idiomaOficial;

    @OneToMany(mappedBy="pais", cascade=CascadeType.PERSIST)
    private List<Ciudad> ciudades;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getContinente() {
        return continente;
    }

    public void setContinente(String continente) {
        this.continente = continente;
    }

    public String getIdiomaOficial() {
        return idiomaOficial;
    }

    public void setIdiomaOficial(String idiomaOficial) {
        this.idiomaOficial = idiomaOficial;
    }

    public List<Ciudad> getCiudades() {
        return ciudades;
    }

    public void setCiudades(List<Ciudad> ciudades) {
        this.ciudades = ciudades;
    }


}
