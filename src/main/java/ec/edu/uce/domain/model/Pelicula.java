package ec.edu.uce.domain.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;

@Entity
@Table(name = "pelicula")
public class Pelicula {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_pelicula_generador")
    @SequenceGenerator(name = "seq_pelicula_generador", sequenceName = "seq_pelicula", allocationSize = 1)
    @Column(name = "pel_id")
    private Long id;

    @Column(name = "pel_titulo")
    private String titulo;

    @Column(name = "pel_genero")
    private String genero;

    @Column(name = "pel_fecha_estreno")
    private LocalDate fechaEstreno;

    @Column(name = "pel_duracion_minutos")
    private Integer duracionMinutos;

    @ManyToMany(mappedBy="peliculas", cascade=CascadeType.ALL, fetch=FetchType.EAGER)
    private List<Actor> actores;
    
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public LocalDate getFechaEstreno() {
        return fechaEstreno;
    }

    public void setFechaEstreno(LocalDate fechaEstreno) {
        this.fechaEstreno = fechaEstreno;
    }

    public Integer getDuracionMinutos() {
        return duracionMinutos;
    }

    public void setDuracionMinutos(Integer duracionMinutos) {
        this.duracionMinutos = duracionMinutos;
    }

    public List<Actor> getActores() {
        return actores;
    }

    public void setActores(List<Actor> actores) {
        this.actores = actores;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Pelicula{");
        sb.append("id=").append(id);
        sb.append(", titulo=").append(titulo);
        sb.append(", genero=").append(genero);
        sb.append(", fechaEstreno=").append(fechaEstreno);
        sb.append(", duracionMinutos=").append(duracionMinutos);
        sb.append('}');
        return sb.toString();
    }

    
}