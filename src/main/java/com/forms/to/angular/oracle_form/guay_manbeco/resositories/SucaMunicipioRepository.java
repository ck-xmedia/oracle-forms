package com.forms.to.angular.oracle_form.guay_manbeco.resositories;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.forms.to.angular.oracle_form.guay_manbeco.entities.SucaMunicipio;

@Repository
public interface SucaMunicipioRepository extends JpaRepository<SucaMunicipio, String>{ 
    
}
