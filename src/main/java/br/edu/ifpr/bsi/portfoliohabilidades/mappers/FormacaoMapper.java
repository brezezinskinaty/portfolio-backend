package br.edu.ifpr.bsi.portfoliohabilidades.mappers;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.request.FormacaoRequestDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.response.FormacaoResponseDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.model.Formacao;
import org.mapstruct.*;
@Mapper(componentModel = "spring")
public interface FormacaoMapper {
    @Mapping(target="id", ignore=true)
     @Mapping(target="usuario", ignore=true)

    Formacao toEntity(FormacaoRequestDTO dto);
    @Mapping(source="usuario.id", target="usuarioId")
    @Mapping(source="usuario.nome", target="usuarioNome")
    FormacaoResponseDTO toResponseDTO(Formacao entity);
}
