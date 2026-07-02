package br.edu.ifpr.bsi.portfoliohabilidades.dto.response;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class ProjetoResponseDTO { Long id; String nome; String descricao; String linkRepositorio; String linkDemonstracao; java.time.LocalDate dataConclusao; Long portfolioId; String portfolioTitulo; }
