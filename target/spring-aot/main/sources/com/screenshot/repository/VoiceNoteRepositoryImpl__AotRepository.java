package com.screenshot.repository;

import com.screenshot.entity.VoiceNote;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import java.lang.Double;
import java.lang.String;
import java.time.LocalDateTime;
import java.util.List;
import org.springframework.aot.generate.Generated;
import org.springframework.data.jpa.repository.aot.AotRepositoryFragmentSupport;
import org.springframework.data.jpa.repository.query.QueryEnhancerSelector;
import org.springframework.data.repository.core.support.RepositoryFactoryBeanSupport;
import org.springframework.data.repository.query.Param;

/**
 * AOT generated JPA repository implementation for {@link VoiceNoteRepository}.
 */
@Generated
public class VoiceNoteRepositoryImpl__AotRepository extends AotRepositoryFragmentSupport {
  private final RepositoryFactoryBeanSupport.FragmentCreationContext context;

  private final EntityManager entityManager;

  public VoiceNoteRepositoryImpl__AotRepository(EntityManager entityManager,
      RepositoryFactoryBeanSupport.FragmentCreationContext context) {
    super(QueryEnhancerSelector.DEFAULT_SELECTOR, context);
    this.entityManager = entityManager;
    this.context = context;
  }

  /**
   * AOT generated implementation of {@link VoiceNoteRepository#searchByCriteria(java.time.LocalDateTime,java.time.LocalDateTime,java.lang.Double,java.lang.Double,java.lang.String)}.
   */
  public List<VoiceNote> searchByCriteria(@Param("startDate") LocalDateTime startDate,
      @Param("endDate") LocalDateTime endDate, @Param("minDuration") Double minDuration,
      @Param("maxDuration") Double maxDuration, @Param("fileNamePattern") String fileNamePattern) {
    String queryString = "SELECT v FROM VoiceNote v WHERE (:startDate IS NULL OR v.createdAt >= :startDate) AND (:endDate IS NULL OR v.createdAt <= :endDate) AND (:minDuration IS NULL OR v.durationSec >= :minDuration) AND (:maxDuration IS NULL OR v.durationSec <= :maxDuration) AND (LOWER(v.screenshotPath) LIKE :fileNamePattern OR LOWER(v.audioPath) LIKE :fileNamePattern)";
    Query query = this.entityManager.createQuery(queryString);
    query.setParameter("startDate", startDate);
    query.setParameter("endDate", endDate);
    query.setParameter("minDuration", minDuration);
    query.setParameter("maxDuration", maxDuration);
    query.setParameter("fileNamePattern", fileNamePattern);

    return (List<VoiceNote>) query.getResultList();
  }
}
