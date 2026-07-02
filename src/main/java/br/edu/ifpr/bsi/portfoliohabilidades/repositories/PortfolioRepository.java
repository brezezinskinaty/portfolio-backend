package br.edu.ifpr.bsi.portfoliohabilidades.repositories;
import br.edu.ifpr.bsi.portfoliohabilidades.model.Portfolio;
import org.springframework.data.jpa.repository.JpaRepository;
public interface PortfolioRepository extends JpaRepository<Portfolio, Long> { }
