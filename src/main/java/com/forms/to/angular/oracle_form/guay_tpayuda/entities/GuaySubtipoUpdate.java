package com.forms.to.angular.oracle_form.guay_tpayuda.entities;

import jakarta.persistence.Column;
import java.sql.Date;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;


public class GuaySubtipoUpdate {

    @Id
    @Column(name = "CDSUBTIPO", nullable = false, length = 5)
    private String cdSubtipo;

    @Column(name = "CDAYUDA", nullable = false, length = 4)
    private String cdAyuda;

    @Column(name = "DSSUBTIPO", nullable = false, length = 60)
    private String dsSubtipo;

    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "FCMODI")
    @Temporal(TemporalType.DATE)
    private Date fcModi;


    public String getCdSubtipo() {
        return cdSubtipo;
    }

    public void setCdSubtipo(String cdSubtipo) {
        this.cdSubtipo = cdSubtipo;
    }

    public String getCdAyuda() {
        return cdAyuda;
    }

    public void setCdAyuda(String cdAyuda) {
        this.cdAyuda = cdAyuda;
    }
    
    public String getDsSubtipo() {
        return dsSubtipo;
    }

    public void setDsSubtipo(String dsSubtipo) {
        this.dsSubtipo = dsSubtipo;
    }

    public String getIdModi() {
        return idModi;
    }

    public void setIdModi(String idModi) {
        this.idModi = idModi;
    }

    public Date getFcModi() {
        return fcModi;
    }

    public void setFcModi(Date fcModi) {
        this.fcModi = fcModi;
    }
}
