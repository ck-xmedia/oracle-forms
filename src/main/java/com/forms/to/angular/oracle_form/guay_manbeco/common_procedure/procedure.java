package com.forms.to.angular.oracle_form.guay_manbeco.common_procedure;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

@Service
public class procedure {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public String PROC_BORRA_EXCLUSION(String alumno, String motivo, String cdayuda, String cdcurso, String cdturno) {

        String vSubdir = null;
        int vHaySubsanacion = 0;
        int vCountRenuncias = 0;
        int vCountManuales = 0;
        int vCountOtras = 0;
        String vResult = "I"; // Default value

        jdbcTemplate.update(
                "DELETE FROM guay_reparos_sol WHERE cdayuda = ? AND cdcurso = ? AND cdalumno = ? AND cdmotivo = ?",
                cdayuda, cdcurso, alumno, motivo);

        try {
            vSubdir = jdbcTemplate.queryForObject(
                    "SELECT cdsubdir FROM guay_solicitud s, gice_ce_centros c WHERE s.cdayuda = ? AND s.cdcurso = ? AND s.cdalumno = ? AND c.cd_centro (+) = s.cdcentro",
                    String.class, cdayuda, cdcurso, alumno);
        } catch (Exception e) {
            vSubdir = null; // Handle null result
        }

        // Check v_hay_subsanacion
        vHaySubsanacion = jdbcTemplate.queryForObject(
                "SELECT COUNT(0) FROM guay_fase_dat WHERE cdayuda = ? AND cdcurso = ? AND cdturno = ? AND cdsubdir = ? AND cdfase = 'S'",
                Integer.class, cdayuda, cdcurso, cdturno, vSubdir);

        // Check renuncias
        vCountRenuncias = jdbcTemplate.queryForObject(
                "SELECT COUNT(0) FROM guay_reparos_sol r WHERE cdayuda = ? AND cdcurso = ? AND cdalumno = ? AND EXISTS (SELECT 0 FROM guay_mot_no_concesion m WHERE m.cdmotivo = r.cdmotivo AND m.tmotivo = 'R')",
                Integer.class, cdayuda, cdcurso, alumno);

        // Check manuales
        vCountManuales = jdbcTemplate.queryForObject(
                "SELECT COUNT(0) FROM guay_reparos_sol r WHERE cdayuda = ? AND cdcurso = ? AND cdalumno = ? AND EXISTS (SELECT 0 FROM guay_mot_no_concesion m WHERE m.cdmotivo = r.cdmotivo AND m.tmotivo = 'E')",
                Integer.class, cdayuda, cdcurso, alumno);

        // Check otras
        vCountOtras = jdbcTemplate.queryForObject(
                "SELECT COUNT(0) FROM guay_reparos_sol r WHERE cdayuda = ? AND cdcurso = ? AND cdalumno = ? AND EXISTS (SELECT 0 FROM guay_mot_no_concesion m WHERE m.cdmotivo = r.cdmotivo AND m.tmotivo != 'R' AND m.tmotivo != 'E')",
                Integer.class, cdayuda, cdcurso, alumno);

        // Determine result
        if (vCountRenuncias > 0) {
            vResult = "R";
        } else if (vCountManuales > 0 || vCountOtras > 0) {
            vResult = "E";
        } else if (vHaySubsanacion > 0) {
            vResult = "A";
        }

        // Update guay_solicitud
        jdbcTemplate.update(
                "UPDATE guay_solicitud SET cdtpresult = ?, fcmodi = SYSDATE, idmodi = SUBSTR(USER, 1, 12) WHERE cdayuda = ? AND cdcurso = ? AND cdalumno = ?",
                vResult, cdayuda, cdcurso, alumno);

        return vResult;

    }

}
