package br.edu.ifpr.bsi.portfoliohabilidades.mappers;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.request.UsuarioRequestDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.response.UsuarioResponseDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.model.Usuario;
import org.mapstruct.*;
@Mapper(componentModel = "spring")
public interface UsuarioMapper {
    @Mapping(target="id", ignore=true)


    Usuario toEntity(UsuarioRequestDTO dto);
    UsuarioResponseDTO toResponseDTO(Usuario entity);
}
