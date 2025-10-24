package com.forms.to.angular.oracle_form.guay_solbeco.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.forms.to.angular.oracle_form.guay_solbeco.entities.GiceDgDat;

public interface GiceDgDatRepository extends JpaRepository<GiceDgDat, String> {
   
    // List<GiceDgDat> findByName(String name);
}
