package com.forms.to.angular.oracle_form.guay_manbeco.entities;

import java.sql.Date;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "GUAY_TPIDENT")
public class GuayTpident {

    @Id
    @Column(name = "CDTPIDENT", nullable = false, length = 1)
    private String cdtpIdent;

    @Column(name = "DSTPIDENT", nullable = false, length = 20)
    private String dstpIdent;

    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "FCALTA", nullable = false)
    private Date fcAlta;

    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "FCMODI")
    private Date fcModi;

    @Column(name = "FCBAJA")
    private Date fcBaja;

    // Getters and setters
    public String getCdtpIdent() {
        return cdtpIdent;
    }

    public void setCdtpIdent(String cdtpIdent) {
        this.cdtpIdent = cdtpIdent;
    }

    public String getDstpIdent() {
        return dstpIdent;
    }

    public void setDstpIdent(String dstpIdent) {
        this.dstpIdent = dstpIdent;
    }

    public String getIdAlta() {
        return idAlta;
    }

    public void setIdAlta(String idAlta) {
        this.idAlta = idAlta;
    }

    public Date getFcAlta() {
        return fcAlta;
    }

    public void setFcAlta(Date fcAlta) {
        this.fcAlta = fcAlta;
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

    public Date getFcBaja() {
        return fcBaja;
    }

    public void setFcBaja(Date fcBaja) {
        this.fcBaja = fcBaja;
    }
}
