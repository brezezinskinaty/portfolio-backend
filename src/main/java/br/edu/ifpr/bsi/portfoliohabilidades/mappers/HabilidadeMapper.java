package br.edu.ifpr.bsi.portfoliohabilidades.mappers;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.request.HabilidadeRequestDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.response.HabilidadeResponseDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.model.Habilidade;
import org.mapstruct.*;
@Mapper(componentModel = "spring")
public interface HabilidadeMapper {
    @Mapping(target="id", ignore=true)
     @Mapping(target="usuario", ignore=true)

    Habilidade toEntity(HabilidadeRequestDTO dto);
    @Mapping(source="usuario.id", target="usuarioId")
    @Mapping(source="usuario.nome", target="usuarioNome")
    HabilidadeResponseDTO toResponseDTO(Habilidade entity);
}
