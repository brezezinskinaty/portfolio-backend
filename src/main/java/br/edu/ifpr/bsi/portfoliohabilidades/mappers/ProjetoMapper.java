package br.edu.ifpr.bsi.portfoliohabilidades.mappers;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.request.ProjetoRequestDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.dto.response.ProjetoResponseDTO;
import br.edu.ifpr.bsi.portfoliohabilidades.model.Projeto;
import org.mapstruct.*;
@Mapper(componentModel = "spring")
public interface ProjetoMapper {
    @Mapping(target="id", ignore=true)

     @Mapping(target="portfolio", ignore=true)
    Projeto toEntity(ProjetoRequestDTO dto);
    @Mapping(source="portfolio.id", target="portfolioId")
    @Mapping(source="portfolio.titulo", target="portfolioTitulo")
    ProjetoResponseDTO toResponseDTO(Projeto entity);
}
