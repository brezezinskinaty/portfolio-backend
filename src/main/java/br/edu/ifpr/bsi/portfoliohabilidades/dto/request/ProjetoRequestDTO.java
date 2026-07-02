package br.edu.ifpr.bsi.portfoliohabilidades.dto.request;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class ProjetoRequestDTO { String nome; String descricao; String linkRepositorio; String linkDemonstracao; java.time.LocalDate dataConclusao; Long portfolioId; }
