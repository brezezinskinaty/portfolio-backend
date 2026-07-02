package br.edu.ifpr.bsi.portfoliohabilidades.model;
import jakarta.persistence.*; import lombok.*;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="habilidades")
public class Habilidade extends GenericModel {
 @Column(nullable=false, length=80) private String nome;
 @Column(nullable=false, length=50) private String nivel;
 @Column(length=80) private String categoria;
 @ManyToOne @JoinColumn(name="usuario_id", nullable=false) private Usuario usuario;
}
