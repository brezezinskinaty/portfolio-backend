package br.edu.ifpr.bsi.portfoliohabilidades.dto.response;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class FormacaoResponseDTO { Long id; String instituicao; String curso; String nivel; Integer anoConclusao; Long usuarioId; String usuarioNome; }
