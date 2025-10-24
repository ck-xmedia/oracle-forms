package com.forms.to.angular.oracle_form.guay_manbeco.resositories;

import com.forms.to.angular.oracle_form.guay_manbeco.entities.GenuDgNivelEducativo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;



@Repository
public interface NivelEducativoRepository extends JpaRepository<GenuDgNivelEducativo, String> {
   
    @Query(value = """
        SELECT N.CDNIVEL_EDUCATIVO AS CDNIVEL_EDUCATIVO,
               N.CDRNORMA AS CDRNORMA,
               N.DSABRV AS DSABRV,
               N.DSEXTEND AS DSEXTEND, 
               N.ENS_ID_MEC AS ENS_ID_MEC,
               N.FCBAJA AS FCBAJA,
               N.FCALTA AS FCALTA,
               N.FCORDEN AS FCORDEN,
               N.FCPUBLICA AS FCPUBLICA,
               N.NMORDEN AS NMORDEN,
               N.TPBOLETIN AS TPBOLETIN
        FROM GENU_DG_NIVEL_EDUCATIVO N, GICE_CE_CENTROS CE
        WHERE CE.CD_CENTRO = :cdCentro
          AND EXISTS (
              SELECT *
              FROM GENU_CE_NIVEL NC
              WHERE NC.CD_CENTRO = CE.CD_CENTRO
                AND NC.CDNIVEL_EDUCATIVO = N.CDNIVEL_EDUCATIVO
                AND NC.CDCURSO =:cdCurso
          )
        """, nativeQuery = true)
        
    List<GenuDgNivelEducativo> findNivelEducativo(String cdCentro, String cdCurso);    
}
