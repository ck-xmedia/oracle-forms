package com.forms.to.angular.oracle_form.guay_tpayuda.repositories;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyuda;

import jakarta.transaction.Transactional;


@Repository("guayAyudaRepositoryTpayuda")
public interface  GuayAyudaRepository extends JpaRepository<GuayAyuda, String>  {
    
    @Query(value = "SELECT * FROM GUAY_TPAYUDA WHERE UPPER(TICONTROL_FASE) = 'S' AND FCBAJA IS NULL ORDER BY 1", nativeQuery = true)
    List<GuayAyuda> findActiveAyudas();


    @Query(value = "SELECT * FROM GUAY_TPAYUDA  ORDER BY CDAYUDA", nativeQuery = true)
    List<GuayAyuda> findAllAyudas();

    @Query(value = "SELECT * FROM GUAY_TPAYUDA WHERE CDAYUDA = :cdayuda", nativeQuery = true)
    List<GuayAyuda> findByCdAyuda(String cdayuda);

    @Query(value = "SELECT * FROM GUAY_TPAYUDA WHERE CDAYUDA =:cdayuda AND UPPER(DSAYUDA) =:dsayuda", nativeQuery = true)
    List<GuayAyuda> findByCdayudaAndDsayuda(String cdayuda, String dsayuda);

    @Query(value = "SELECT * FROM GUAY_TPAYUDA WHERE CDAYUDA = :cdAyuda", nativeQuery = true)
    GuayAyuda findByAyuda(String cdAyuda);

    @Query(value = "SELECT * FROM GUAY_TPAYUDA WHERE FCBAJA IS NULL ORDER BY CDAYUDA", nativeQuery = true)
    List<GuayAyuda> findByLovCdAyuda();

    @Transactional
    @Modifying
    @Query(value = "DELETE FROM GUAY_TPAYUDA WHERE CDAYUDA = :cdayuda", nativeQuery = true)
    int deleteByCdayuda(String cdayuda);



    
}
