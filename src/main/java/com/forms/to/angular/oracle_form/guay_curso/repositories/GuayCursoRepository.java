package com.forms.to.angular.oracle_form.guay_curso.repositories;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;


@Repository
public interface GuayCursoRepository extends JpaRepository<GuayCurso, Integer>  {
    
    @Query(value = "select * from GUAY_CURSO C WHERE c.cdcurso BETWEEN 1 AND (SELECT MAX (DISTINCT (cu.cdcurso)) FROM guay_curso cu, guay_convocatoria t WHERE cu.cdcurso = t.cdcurso AND cu.fcbaja IS NULL AND t.cdayuda = :cdayuda ) AND c.fcbaja IS NULL ORDER BY c.cdcurso DESC", nativeQuery = true)
    List<GuayCurso> findByGuayCursoCdayuda(String cdayuda);

    @Query(value = "SELECT * FROM GUAY_CURSO WHERE FCBAJA IS NULL ORDER BY 1", nativeQuery = true)
    List<GuayCurso> findAllActiveCoursesOrderByDescription();

    @Query(value = "SELECT * FROM GUAY_CURSO  WHERE CDCURSO =:cdcurso", nativeQuery = true)
    List<GuayCurso> findByCdCurso(Integer cdcurso);


    @Query(value = "SELECT * FROM GUAY_CURSO ORDER BY 1", nativeQuery = true)
    List<GuayCurso> findAllGuayCurso();
}