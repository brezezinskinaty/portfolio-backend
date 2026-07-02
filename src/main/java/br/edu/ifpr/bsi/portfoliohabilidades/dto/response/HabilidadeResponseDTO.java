package br.edu.ifpr.bsi.portfoliohabilidades.dto.response;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class HabilidadeResponseDTO { Long id; String nome; String nivel; String categoria; Long usuarioId; String usuarioNome; }
