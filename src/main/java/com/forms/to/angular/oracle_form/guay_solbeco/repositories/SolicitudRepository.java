package com.forms.to.angular.oracle_form.guay_solbeco.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.forms.to.angular.oracle_form.guay_solbeco.dto.SolicitudDTO;

import java.util.List;

@Repository
public interface SolicitudRepository extends JpaRepository<SolicitudDTO, String> {

    @Query(value = """
            SELECT s.nmexpte, s.nmsolicitud, d.dsabrv,
                   c.cd_centro || DECODE (c.cd_centro, NULL, NULL, '-') || g.dsabrv || ' ' || c.ds_centro AS centro,
                   a.apell1 || ' ' || a.apell2 || ', ' || a.nombre AS solicitante,
                   r.dstpresult, s.puntos, s.imp_ayuda,
                   s.nmexpte_emp_s, s.nmexpte_emp, s.cdcurso,
                   c.cdsubdir, c.cd_centro, s.cdfamiliasol,
                   s.cdtpresult, s.cdestado, a.apell1,
                   a.apell2, a.nombre, a.cdtpident,
                   a.nifcif, s.fcsolicitud, s.cdalumno,
                   c.ds_centro, s.cdcentro, a.cdfamilia,
                   s.cdayuda, s.fcsubsanacion, s.fcbaremacion,
                   s.nmcurso, s.cdturno, s.itgrabado,
                   s.itgrabado_s, s.nmregistro, s.nmregistro_s,
                   s.nmregistro_ereg, s.CDSUBTIPO
            FROM guay_solicitud s
            JOIN guay_alumno a ON s.cdalumno = a.cdalumno
            LEFT JOIN gice_ce_centros c ON s.cdcentro = c.cd_centro
            LEFT JOIN gice_dg_dat d ON c.cdsubdir = d.cdsubdir
            JOIN guay_tpresultado r ON s.cdtpresult = r.cdtpresult
            LEFT JOIN gice_dg_generico g ON c.cdgenerico = g.cdgenerico
            """, nativeQuery = true)
    List<SolicitudDTO> findSolicitudes();

  
    @Query(value = """
            SELECT s.nmsolicitud, s.IMP_AYUDA
            FROM guay_solicitud s
            """, nativeQuery = true)
    List<SolicitudDTO> findSolicitudesTable();

}