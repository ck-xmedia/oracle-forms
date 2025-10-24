package com.forms.to.angular.oracle_form.guay_manbeco.entities;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;



@Entity
@Table(name = "GUAY_V_PAIS")
public class GuayVPais {
    @Id
    @Column(name = "CDPAIS")
    private String cdPais;

    @Column(name = "DSPAIS")
    private String dsPais;

    public String getCdPais() {
        return cdPais;
    }

    public void setCdPais(String cdPais) {
        this.cdPais = cdPais;
    }

    public String getDsPair() {
        return dsPais;
    }

    public void setDsPair(String dsPais) {
        this.dsPais = dsPais;
    }
}
