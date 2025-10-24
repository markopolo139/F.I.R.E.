package mskswwmz.f_i_r_e.infrastructure.persistence.repositories;

import mskswwmz.f_i_r_e.app.services.repositories.ProcessedReportRepository;
import mskswwmz.f_i_r_e.infrastructure.persistence.entities.ProcessedReportEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProcessedReportJPARepository extends JpaRepository<ProcessedReportEntity, Integer>, ProcessedReportRepository { }
