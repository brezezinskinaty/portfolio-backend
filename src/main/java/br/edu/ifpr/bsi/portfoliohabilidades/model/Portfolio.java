package br.edu.ifpr.bsi.portfoliohabilidades.model;
import jakarta.persistence.*; import lombok.*; import java.util.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="portfolios")
public class Portfolio extends GenericModel {
 @Column(nullable=false, length=120) private String titulo;
 @Column(length=500) private String descricao;
 @Column(length=255) private String linkPublico;
 @Column(length=50) private String status;
 @ManyToOne @JoinColumn(name="usuario_id", nullable=false) private Usuario usuario;
 @OneToMany(mappedBy="portfolio", cascade=CascadeType.ALL, orphanRemoval=true) private List<Projeto> projetos = new ArrayList<>();
}
