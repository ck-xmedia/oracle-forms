
package com.forms.to.angular.oracle_form.guay_tpayuda.repositories;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayTpDistribucion;
public interface GuayTpDistribucionRepository extends JpaRepository<GuayTpDistribucion, String> {

    @Query(value = "SELECT * FROM GUAY_TPDISTRIBUCION  WHERE CDTPDIS= :cdtpdis", nativeQuery = true)
    GuayTpDistribucion findDstpdisByCdtpdis(String cdtpdis);


}