package com.forms.to.angular.oracle_form.guay_lespca_fp.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.GuayDistCheque;

@Repository
public interface GuayDistChequeRepository extends JpaRepository<GuayDistCheque, String> {
    @Query(value = "SELECT * FROM guay_dist_cheque g WHERE g.cdAyuda = :cdAyuda AND g.cdCurso = :cdCurso ORDER BY g.RENTA_DESDE", nativeQuery = true)
    List<GuayDistCheque> findDistinctRentaDesdeAndRentaHasta( String cdAyuda,  Integer cdCurso);
    
}

