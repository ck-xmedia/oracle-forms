package com.forms.to.angular.oracle_form.guay_manbeco.resositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuayVPais;

import java.util.List;
import java.util.Optional;



@Repository
public interface GuayVPaisRepository extends JpaRepository<GuayVPais, String> {

    Optional<GuayVPais> findByCdPais(String cdPais);
}
