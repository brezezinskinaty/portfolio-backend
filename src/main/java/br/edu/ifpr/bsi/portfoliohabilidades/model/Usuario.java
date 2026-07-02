package br.edu.ifpr.bsi.portfoliohabilidades.model;
import jakarta.persistence.*; import lombok.*; import java.util.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="usuarios")
public class Usuario extends GenericModel {
 @Column(nullable=false, length=100) private String nome;
 @Column(nullable=false, unique=true, length=120) private String email;
 @Column(nullable=false, length=120) private String senha;
 @Column(length=80) private String cargo;
 @Column(length=200) private String resumoProfissional;
 @OneToMany(mappedBy="usuario", cascade=CascadeType.ALL, orphanRemoval=true) private List<Portfolio> portfolios = new ArrayList<>();
}
