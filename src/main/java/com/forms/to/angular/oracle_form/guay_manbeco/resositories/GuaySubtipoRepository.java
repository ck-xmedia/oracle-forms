package com.forms.to.angular.oracle_form.guay_manbeco.resositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuaySubtipo;
import jakarta.transaction.Transactional;


@Repository
public interface GuaySubtipoRepository extends JpaRepository<GuaySubtipo, String> {

    @Query(value = """
            SELECT 
            G.CDAYUDA as CDAYUDA,
            G.CDSUBTIPO as CDSUBTIPO,
            G.DSSUBTIPO as DSSUBTIPO,
            G.FCALTA as FCALTA,
            G.FCBAJA as FCBAJA,
            G.FCMODI as FCMODI,
            G.IDALTA as IDALTA,
            G.IDMODI as IDMODI,
            G.ITEXENCION as ITEXENCION
            FROM guay_subtipo G
            WHERE G.cdayuda = :cdayuda
              AND G.fcbaja IS NULL
              AND G.cdsubtipo IN (
                SELECT b.cdsubtipo
                FROM guay_baremo b
                WHERE b.cdayuda = :cdayuda
                  AND b.cdcurso = :cdcurso
                  AND b.cdsubtipo <> 'MM'
              )
            ORDER BY G.dssubtipo
            """, nativeQuery = true)
    List<GuaySubtipo> findSubtiposByAyudaAndCurso(String cdayuda, String cdcurso);


    @Query(value = "SELECT * FROM GUAY_SUBTIPO  ORDER BY CDSUBTIPO" , nativeQuery = true)
    List<GuaySubtipo> findAllOrderedByCdSubtipo();

    @Transactional
    @Modifying
    @Query(value ="DELETE FROM GUAY_SUBTIPO g WHERE g.cdSubtipo = :cdsubtipo" , nativeQuery = true)
    int deleteByCdsubtipo(String cdsubtipo);


    @Query(value ="SELECT * FROM GUAY_SUBTIPO  WHERE CDAYUDA = :cdAyuda", nativeQuery = true)
    List<GuaySubtipo> findByCdAyuda(String cdAyuda);

    @Query(value ="SELECT * FROM GUAY_SUBTIPO  WHERE CDSUBTIPO = :cdsubtipo", nativeQuery = true)
    List<GuaySubtipo> findByCdsubtipo(String cdsubtipo);
}