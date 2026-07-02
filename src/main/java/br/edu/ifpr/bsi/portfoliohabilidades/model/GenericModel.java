package br.edu.ifpr.bsi.portfoliohabilidades.model;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import java.io.Serializable;
@Getter @Setter @MappedSuperclass
public abstract class GenericModel implements Serializable {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
}
