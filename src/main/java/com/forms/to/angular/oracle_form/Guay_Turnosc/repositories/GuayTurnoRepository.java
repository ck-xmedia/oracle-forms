package com.forms.to.angular.oracle_form.Guay_Turnosc.repositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.forms.to.angular.oracle_form.Guay_Turnosc.entities.GuayTurnos;

import java.util.List;

@Repository
public interface GuayTurnoRepository extends JpaRepository<GuayTurnos, String> {

    // @Query("SELECT g FROM GUAY_TURNOS g WHERE g.cdayuda = :cdayuda ORDER BY g.id")
    @Query(value = "SELECT * FROM GUAY_TURNOS g WHERE g.cdayuda = :cdayuda ORDER BY 1", nativeQuery = true)
    List<GuayTurnos> findByGuayTurnosCdayuda(String cdayuda);


    @Query(value = "SELECT * FROM GUAY_TURNOS g WHERE g.cdayuda = :cdAyuda AND g.fcbaja IS NULL  ORDER BY 1", nativeQuery = true)
    List<GuayTurnos> findByCdAyudaAndActiveTurnosOrderByCdTurno( String cdAyuda);

    @Query(value = "SELECT * FROM GUAY_TURNOS WHERE CDTURNO = :cdTurno", nativeQuery = true)
    List<GuayTurnos> findByCdTurno(String cdTurno);

    @Query(value = "SELECT * FROM GUAY_TURNOS WHERE CDTURNO = :cdturnoAsoc", nativeQuery = true)
    GuayTurnos findByCdTurnoAsoc(String cdturnoAsoc);

    @Query(value = "SELECT * FROM GUAY_TURNOS WHERE CDAYUDA = :cdayuda", nativeQuery = true)
    List<GuayTurnos> findByCdAyuda(String cdayuda);

    @Query(value = "SELECT * FROM GUAY_TURNOS", nativeQuery = true)
    List<GuayTurnos> findAllGuayTurnos();

    @Query(value = "SELECT * FROM GUAY_TURNOS ORDER BY 1", nativeQuery = true)
    List<GuayTurnos> findAllTurnos();


    @Query(value = "SELECT * FROM GUAY_TURNOS WHERE CDTURNO = :cdTurno AND CDAYUDA =:cdAyuda", nativeQuery = true)
    List<GuayTurnos> findByCdTurnoAndCdAyuda(String cdTurno, String cdAyuda);
}
