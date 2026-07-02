package br.edu.ifpr.bsi.portfoliohabilidades.dto.response;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class ExperienciaResponseDTO { Long id; String empresa; String cargo; String atividades; java.time.LocalDate dataInicio; java.time.LocalDate dataFim; Long usuarioId; String usuarioNome; }
