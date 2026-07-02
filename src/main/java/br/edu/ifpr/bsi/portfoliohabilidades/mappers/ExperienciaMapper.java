package br.edu.ifpr.bsi.portfoliohabilidades.mappers;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.request.ExperienciaRequestDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.response.ExperienciaResponseDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.model.Experiencia;
import org.mapstruct.*;
@Mapper(componentModel = "spring")
public interface ExperienciaMapper {
    @Mapping(target="id", ignore=true)
     @Mapping(target="usuario", ignore=true)

    Experiencia toEntity(ExperienciaRequestDTO dto);
    @Mapping(source="usuario.id", target="usuarioId")
    @Mapping(source="usuario.nome", target="usuarioNome")
    ExperienciaResponseDTO toResponseDTO(Experiencia entity);
}
