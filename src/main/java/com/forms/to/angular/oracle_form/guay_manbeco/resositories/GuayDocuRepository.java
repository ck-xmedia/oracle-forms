package com.forms.to.angular.oracle_form.guay_manbeco.resositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuayDocu;

public interface GuayDocuRepository extends JpaRepository<GuayDocu, String> {

    @Query(value = """
                select d.CDDOCU as CDDOCU ,
                   d.CDMOTIVO as CDMOTIVO ,
                   d.CDMOTIVO_NV as CDMOTIVO_NV ,
                   d.DSDOCU  as DSDOCU  ,
                   d.FCALTA as FCALTA ,
                   d.FCBAJA as FCBAJA ,
                   d.FCMODI as FCMODI ,
                   d.IDALTA as IDALTA ,
                   d.IDMODI as IDMODI
                from guay_docconv dc,
                    guay_docu    d
                where dc.cdayuda = :cdayuda
                and dc.cdcurso =:cdcurso
                and dc.tipo = 'F'
                and dc.fcbaja is null
                and d.cddocu = dc.cddocu
                order by 1
            """, nativeQuery = true)
    List<GuayDocu> findDocsByAyudaAndCurso(String cdayuda, Integer cdcurso);

    @Query(value = """
            SELECT DISTINCT d.CDDOCU as CDDOCU ,
                   d.CDMOTIVO as CDMOTIVO ,
                   d.CDMOTIVO_NV as CDMOTIVO_NV ,
                   d.DSDOCU  as DSDOCU  ,
                   d.FCALTA as FCALTA ,
                   d.FCBAJA as FCBAJA ,
                   d.FCMODI as FCMODI ,
                   d.IDALTA as IDALTA ,
                   d.IDMODI as IDMODI
              from guay_docconv dc,
                  guay_docu    d,
                  guay_baremo  b,
                  guay_docbare db
              where dc.cdayuda = 'BEC4'
              and dc.cdcurso = :cdCurso 
              and dc.fcbaja is null
              and d.cddocu = dc.cddocu
              and b.cdayuda = dc.cdayuda
              and b.cdcurso = dc.cdcurso
              and b.cdtpbaremo = 'DOC'
              and b.cdsubtipo IN (
                  select cdsubtipo
                  from guay_subtipo
                  where cdayuda = 'BEC4'
                  and fcbaja is null
                  and cdsubtipo <> 'MM')
                  and db.cdayuda = b.cdayuda
                  and db.cdcurso = b.cdcurso
                  and db.cdbaremo = b.cdbaremo
                  and db.cddocu = dc.cddocu
                  and db.cddocu != 'L044'
            """, nativeQuery = true)
    List<GuayDocu> findDistinctDocuments(Integer cdCurso);

    @Query(value = """
            SELECT d.CDDOCU as CDDOCU ,
                   d.CDMOTIVO as CDMOTIVO ,
                   d.CDMOTIVO_NV as CDMOTIVO_NV ,
                   d.DSDOCU  as DSDOCU  ,
                   d.FCALTA as FCALTA ,
                   d.FCBAJA as FCBAJA ,
                   d.FCMODI as FCMODI ,
                   d.IDALTA as IDALTA ,
                   d.IDMODI as IDMODI
                from guay_docconv dc,
                  guay_docu    d,
                  guay_baremo  b,
                  guay_docbare db
                  where dc.cdayuda = :cdayuda
                  and dc.cdcurso = :cdcurso 
                  and dc.fcbaja is null
                  and d.cddocu = dc.cddocu
                  and b.cdayuda = dc.cdayuda
                  and b.cdcurso = dc.cdcurso
                  and b.cdtpbaremo = 'DOC'
                  and b.cdsubtipo = :b_alumnos.cdsubtipo
                  and db.cdayuda = b.cdayuda
                  and db.cdcurso = b.cdcurso
                  and db.cdbaremo = b.cdbaremo
                  and db.cddocu = dc.cddocu
                order by 1
            """, nativeQuery = true)
    List<GuayDocu> findDocumentsByParams(String cdAyuda, Integer cdCurso, String cdSubtipo);
}
