package com.forms.to.angular.oracle_form.guay_manbeco.entities;

import jakarta.persistence.Column;
import java.sql.Date;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;



@Entity
@Table(name = "SUCA_PROVINCIA")
public class SucaProvincia {
    
    @Id
    @Column(name = "CDPAIS", nullable = false, length = 3)
    private String countryId;

    @Column(name = "CDCOMU", nullable = false, length = 2)
    private String communityId;

    @Column(name = "CDPROV", nullable = false, length = 2)
    private String provinceId;

    @Column(name = "DSPROV", nullable = false, length = 30)
    private String provinceName;

    @Column(name = "NMPROV", nullable = false)
    private Integer provinceNumber;

    @Column(name = "PREFIJO_TF")
    private Integer telephonePrefix;

    @Column(name = "MATRICULA", length = 2)
    private String matricula;

    @Column(name = "MATRICULA_2", length = 2)
    private String matricula2;

    @Column(name = "DSPROV_PRES", length = 30)
    private String provincePresentation;

    @Column(name = "DSPROVNORMA", length = 30)
    private String provinceStandardName;

    @Column(name = "CDAUTO", length = 2)
    private String autoCode;

    // Getters and Setters
    public String getCountryId() {
        return countryId;
    }

    public void setCountryId(String countryId) {
        this.countryId = countryId;
    }

    public String getCommunityId() {
        return communityId;
    }

    public void setCommunityId(String communityId) {
        this.communityId = communityId;
    }

    public String getProvinceId() {
        return provinceId;
    }

    public void setProvinceId(String provinceId) {
        this.provinceId = provinceId;
    }

    public String getProvinceName() {
        return provinceName;
    }

    public void setProvinceName(String provinceName) {
        this.provinceName = provinceName;
    }

    public Integer getProvinceNumber() {
        return provinceNumber;
    }

    public void setProvinceNumber(Integer provinceNumber) {
        this.provinceNumber = provinceNumber;
    }

    public Integer getTelephonePrefix() {
        return telephonePrefix;
    }

    public void setTelephonePrefix(Integer telephonePrefix) {
        this.telephonePrefix = telephonePrefix;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getMatricula2() {
        return matricula2;
    }

    public void setMatricula2(String matricula2) {
        this.matricula2 = matricula2;
    }

    public String getProvincePresentation() {
        return provincePresentation;
    }

    public void setProvincePresentation(String provincePresentation) {
        this.provincePresentation = provincePresentation;
    }

    public String getProvinceStandardName() {
        return provinceStandardName;
    }

    public void setProvinceStandardName(String provinceStandardName) {
        this.provinceStandardName = provinceStandardName;
    }

    public String getAutoCode() {
        return autoCode;
    }

    public void setAutoCode(String autoCode) {
        this.autoCode = autoCode;
    }
}
