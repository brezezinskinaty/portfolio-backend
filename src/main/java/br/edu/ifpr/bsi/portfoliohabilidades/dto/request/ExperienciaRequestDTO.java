package br.edu.ifpr.bsi.portfoliohabilidades.dto.request;
import lombok.Getter; import lombok.Setter;
@Getter @Setter
public class ExperienciaRequestDTO { String empresa; String cargo; String atividades; java.time.LocalDate dataInicio; java.time.LocalDate dataFim; Long usuarioId; }
