package com.forms.to.angular.oracle_form.guay_lespca_fp.repositories;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.GuayTRentaTemp;

@Repository
public interface GuayTRentaTempRepository extends JpaRepository<GuayTRentaTemp, Long> {

    @Query(value = """
        SELECT COUNT(0) 
        FROM GUAY_T_RENTA_TEMP 
        WHERE NMPROCESO = :nmproceso
          AND CDCURSO   = :cdCurso
          AND CDAYUDA   = :cdAyuda
          AND (CDTURNO  = :cdTurno OR :cdTurno IS NULL)
          AND ((:cdDesde >= DESDE AND :cdDesde <= HASTA) 
              OR (:cdDesde < DESDE AND :cdHasta > DESDE)
              OR (:cdHasta >= DESDE AND :cdHasta <= HASTA))
          AND (:itDesglose = 'N' 
              OR (:itDesglose = 'S' AND :nmcurso_muestra = 'N' AND NMCURSO IS NULL)
              OR (:itDesglose = 'S' AND :nmcurso_muestra = 'T')
              OR (:itDesglose = 'S' AND :nmcurso_muestra NOT IN ('N', 'T') AND NMCURSO = :nmCursdo)
          )
        """, nativeQuery = true)
    int countByCriteria(Long nmproceso,Integer cdCurso,String cdAyuda, String cdTurno, Double cdDesde, Double cdHasta, String itDesglose, String nmcurso_muestra ,String nmCursdo);


    @Query(value = "INSERT INTO guay_t_renta_temp (nmproceso, nmlinea, cdayuda, cdcurso, cdturno, desde, hasta, numsol, cdtpresult, cdtpres, nmcurso, itambas) VALUES (:nmproceso, :nmlinea, :cdayuda, :cdcurso, :cdturno, :desde, :hasta, :numsol, :cdtpresult, :cdtpres, :nmcurso, :itambas)", nativeQuery = true)
    int insertGuayTRentaTemp( Long nmproceso, Integer nmlinea, String cdayuda, Integer cdcurso, String cdturno, Double desde, Double hasta, Long numsol , String cdtpresult, String cdtpres, Integer nmcurso, String itambas);




}