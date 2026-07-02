package br.edu.ifpr.bsi.portfoliohabilidades.mappers;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.request.PortfolioRequestDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.response.PortfolioResponseDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.model.Portfolio;
import org.mapstruct.*;
@Mapper(componentModel = "spring")
public interface PortfolioMapper {
    @Mapping(target="id", ignore=true)
     @Mapping(target="usuario", ignore=true)

    Portfolio toEntity(PortfolioRequestDTO dto);
    @Mapping(source="usuario.id", target="usuarioId")
    @Mapping(source="usuario.nome", target="usuarioNome")
    PortfolioResponseDTO toResponseDTO(Portfolio entity);
}
