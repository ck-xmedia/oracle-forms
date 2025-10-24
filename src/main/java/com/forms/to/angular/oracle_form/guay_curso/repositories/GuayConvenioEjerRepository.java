package com.forms.to.angular.oracle_form.guay_curso.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.forms.to.angular.oracle_form.guay_curso.entities.GuayConvenioEjer;

public interface GuayConvenioEjerRepository extends JpaRepository<GuayConvenioEjer, String> {
    
    @Query(value = "SELECT * FROM GUAY_CONVENIO_EJER WHERE CDEJERC = :cdejerc", nativeQuery = true)
    GuayConvenioEjer findByCdEjerc(Integer cdejerc);
    
}
