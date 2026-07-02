package br.edu.ifpr.bsi.portfoliohabilidades.dto.request;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class PortfolioRequestDTO { String titulo; String descricao; String linkPublico; String status; Long usuarioId; }
