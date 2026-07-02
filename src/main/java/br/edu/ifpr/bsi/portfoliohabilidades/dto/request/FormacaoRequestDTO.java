package br.edu.ifpr.bsi.portfoliohabilidades.dto.request;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class FormacaoRequestDTO { String instituicao; String curso; String nivel; Integer anoConclusao; Long usuarioId; }
