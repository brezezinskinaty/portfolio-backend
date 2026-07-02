package br.edu.ifpr.bsi.portfoliohabilidades.model;
import jakarta.persistence.*; import lombok.*; import java.time.LocalDate;
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Entity @Table(name="experiencias")
public class Experiencia extends GenericModel {
 @Column(nullable=false, length=100) private String empresa;
 @Column(nullable=false, length=100) private String cargo;
 @Column(length=500) private String atividades;
 private LocalDate dataInicio; private LocalDate dataFim;
 @ManyToOne @JoinColumn(name="usuario_id", nullable=false) private Usuario usuario;
}
