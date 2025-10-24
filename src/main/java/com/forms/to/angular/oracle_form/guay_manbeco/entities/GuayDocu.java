package com.forms.to.angular.oracle_form.guay_manbeco.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "GUAY_DOCU")
public class GuayDocu {

    @Id
    @Column(name = "CDDOCU", nullable = false, length = 4)
    private String cddocu;

    @Column(name = "DSDOCU", nullable = false, length = 100)
    private String dsdocu;

    @Column(name = "CDMOTIVO", nullable = false, length = 4)
    private String cdmotivo;

    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "FCALTA", nullable = false)
    private LocalDate fcAlta;

    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "FCMODI")
    private LocalDate fcModi;

    @Column(name = "FCBAJA")
    private LocalDate fcBaja;

    @Column(name = "CDMOTIVO_NV", length = 4)
    private String cdmotivoNv;

    // Getters and Setters
    public String getCddocu() {
        return cddocu;
    }

    public void setCddocu(String cddocu) {
        this.cddocu = cddocu;
    }

    public String getDsdocu() {
        return dsdocu;
    }

    public void setDsdocu(String dsdocu) {
        this.dsdocu = dsdocu;
    }

    public String getCdmotivo() {
        return cdmotivo;
    }

    public void setCdmotivo(String cdmotivo) {
        this.cdmotivo = cdmotivo;
    }

    public String getIdAlta() {
        return idAlta;
    }

    public void setIdAlta(String idAlta) {
        this.idAlta = idAlta;
    }

    public LocalDate getFcAlta() {
        return fcAlta;
    }

    public void setFcAlta(LocalDate fcAlta) {
        this.fcAlta = fcAlta;
    }

    public String getIdModi() {
        return idModi;
    }

    public void setIdModi(String idModi) {
        this.idModi = idModi;
    }

    public LocalDate getFcModi() {
        return fcModi;
    }

    public void setFcModi(LocalDate fcModi) {
        this.fcModi = fcModi;
    }

    public LocalDate getFcBaja() {
        return fcBaja;
    }

    public void setFcBaja(LocalDate fcBaja) {
        this.fcBaja = fcBaja;
    }

    public String getCdmotivoNv() {
        return cdmotivoNv;
    }

    public void setCdmotivoNv(String cdmotivoNv) {
        this.cdmotivoNv = cdmotivoNv;
    }

}
