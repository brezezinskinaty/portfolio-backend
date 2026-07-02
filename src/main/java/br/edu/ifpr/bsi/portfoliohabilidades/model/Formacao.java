package br.edu.ifpr.bsi.portfoliohabilidades.model;
import jakarta.persistence.*; import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="formacoes")
public class Formacao extends GenericModel {
 @Column(nullable=false, length=120) private String instituicao;
 @Column(nullable=false, length=120) private String curso;
 @Column(length=50) private String nivel;
 private Integer anoConclusao;
 @ManyToOne @JoinColumn(name="usuario_id", nullable=false) private Usuario usuario;
}
