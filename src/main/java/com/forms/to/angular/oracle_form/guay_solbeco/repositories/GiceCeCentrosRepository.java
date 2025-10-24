
package com.forms.to.angular.oracle_form.guay_solbeco.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import com.forms.to.angular.oracle_form.guay_solbeco.entities.GiceCeCentros;
import java.util.List;

@Repository
public interface GiceCeCentrosRepository extends JpaRepository<GiceCeCentros, String> {

  @Query(value = """
      SELECT DISTINCT
          C.CD_CENTRO AS CD_CENTRO,
          C.DS_CENTRO AS DS_CENTRO,
          C.CDSUBDIR AS CDSUBDIR,
          C.CDGENERICO AS CDGENERICO,
          C.CDTPCENTRO AS CDTPCENTRO,
          C.CDNATURALEZA AS CDNATURALEZA,
          C.ITCONCIERTO AS ITCONCI  ERTO,
          C.CDSITUACION AS CDSITUACION,
          C.CDAMBITO AS CDAMBITO,
          C.TPCREA AS TPCREA,
          C.CDPROV AS CDPROV,
          C.CDMUNI AS CDMUNI,
          C.CDLOCALIDAD AS CDLOCALIDAD,
          C.CDDISTRITO AS CDDISTRITO,
          C.CDBARRIO AS CDBARRIO,
          C.CDDERECHO AS CDDERECHO,
          C.CDTPVIA AS CDTPVIA,
          C.CDVIAL AS CDVIAL,
          C.DOMICILIO AS DOMICILIO,
          C.NMVIAL AS NMVIAL,
          C.CDPOSTAL AS CDPOSTAL,
          C.ESCALERA AS ESCALERA,
          C.PISO AS PISO,
          C.PUERTA AS PUERTA,
          C.UTM_X AS UTM_X,
          C.UTM_Y AS UTM_Y,
          C.TPCALCULO_LOC AS TPCALCULO_LOC,
          C.NIF_TITULAR AS NIF_TITULAR,
          C.TITULAR AS TITULAR,
          C.NIF_CENTRO AS NIF_CENTRO,
          C.CDENTIDAD AS CDENTIDAD,
          C.CDAGRUPACION AS CDAGRUPACION,
          C.NMDOCUMENTO_CREA AS NMDOCUMENTO_CREA,
          C.TPAUTORIZA AS TPAUTORIZA,
          C.NMDOCUMENTO_MOD AS NMDOCUMENTO_MOD,
          C.FCCREA_INST AS FCCREA_INST,
          C.OBSERVACIONES AS OBSERVACIONES,
          C.CDUSUARIO AS CDUSUARIO,
          C.FCALTA AS FCALTA,
          C.FCMODIF AS FCMODIF,
          C.FCTRANSMI_MEC AS FCTRANSMI_MEC,
          C.NMSEC_MEC AS NMSEC_MEC
      FROM GUAY_TPCENTRO_CONV A, GICE_CE_CENTROS C, GICE_DG_GENERICO G, GICE_DG_DAT D, SUCA_MUNICIPIO M
      WHERE  C.CDGENERICO  = A.CDGENERICO
        AND A.CDGENERICO = G.CDGENERICO
        AND M.CDPROV = C.CDPROV
        AND M.CDMUNI = C.CDMUNI
        AND C.CDSUBDIR = D.CDSUBDIR
      ORDER BY C.CD_CENTRO
      """, nativeQuery = true)
  List<GiceCeCentros> findCeCentros();
}
