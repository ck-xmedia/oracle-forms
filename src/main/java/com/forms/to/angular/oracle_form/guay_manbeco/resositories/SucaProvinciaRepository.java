package com.forms.to.angular.oracle_form.guay_manbeco.resositories;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.forms.to.angular.oracle_form.guay_manbeco.entities.SucaProvincia;





@Repository
public interface SucaProvinciaRepository extends JpaRepository<SucaProvincia, String>{
    @Query(value = "SELECT * FROM SUCA_PROVINCIA", nativeQuery = true)
    List<SucaProvincia> findAllProvinces();
}
