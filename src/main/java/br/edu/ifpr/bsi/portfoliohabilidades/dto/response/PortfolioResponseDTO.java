package br.edu.ifpr.bsi.portfoliohabilidades.dto.response;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class PortfolioResponseDTO { Long id; String titulo; String descricao; String linkPublico; String status; Long usuarioId; String usuarioNome; }
