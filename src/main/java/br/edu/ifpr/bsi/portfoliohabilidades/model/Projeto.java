package br.edu.ifpr.bsi.portfoliohabilidades.model;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDate;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="projetos")
public class Projeto extends GenericModel {
 @Column(nullable=false, length=120) private String nome;
 @Column(length=500) private String descricao;
 @Column(length=255) private String linkRepositorio;
 @Column(length=255) private String linkDemonstracao;
 private LocalDate dataConclusao;
 @ManyToOne @JoinColumn(name="portfolio_id", nullable=false) private Portfolio portfolio;
}
