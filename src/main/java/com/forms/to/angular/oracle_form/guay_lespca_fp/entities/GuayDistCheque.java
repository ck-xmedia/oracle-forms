package com.forms.to.angular.oracle_form.guay_lespca_fp.entities;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TemporalType;

import java.math.BigDecimal;
import java.sql.Date;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "GUAY_DIST_CHEQUE")
public class GuayDistCheque {
    @Id
    @Column(name = "CDAYUDA", nullable = false, length = 4)
    private String cdAyuda;

    @Column(name = "CDCURSO", nullable = false)
    private Long cdCurso;

    @Column(name = "CUANTIA", precision = 38, scale = 2)
    private BigDecimal cuantia;

    @Column(name = "FCALTA", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fAlta;

    @Column(name = "FCMODI")
    @Temporal(TemporalType.DATE)
    private Date fModi;

    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "NMCURSO")
    private Long nmCurso;

    @Column(name = "RENTA_DESDE", precision = 38, scale = 2)
    private BigDecimal rentaDesde;

    @Column(name = "RENTA_HASTA", precision = 38, scale = 2)
    private BigDecimal rentaHasta;

    // Getters and Setters

    public String getCdAyuda() {
        return cdAyuda;
    }

    public void setCdAyuda(String cdAyuda) {
        this.cdAyuda = cdAyuda;
    }

    public Long getCdCurso() {
        return cdCurso;
    }

    public void setCdCurso(Long cdCurso) {
        this.cdCurso = cdCurso;
    }

    public BigDecimal getCuantia() {
        return cuantia;
    }

    public void setCuantia(BigDecimal cuantia) {
        this.cuantia = cuantia;
    }

    public Date getfAlta() {
        return fAlta;
    }

    public void setfAlta(Date fAlta) {
        this.fAlta = fAlta;
    }

    public Date getfModi() {
        return fModi;
    }

    public void setfModi(Date fModi) {
        this.fModi = fModi;
    }

    public String getIdAlta() {
        return idAlta;
    }

    public void setIdAlta(String idAlta) {
        this.idAlta = idAlta;
    }

    public String getIdModi() {
        return idModi;
    }

    public void setIdModi(String idModi) {
        this.idModi = idModi;
    }

    public Long getNmCurso() {
        return nmCurso;
    }

    public void setNmCurso(Long nmCurso) {
        this.nmCurso = nmCurso;
    }

    public BigDecimal getRentaDesde() {
        return rentaDesde;
    }

    public void setRentaDesde(BigDecimal rentaDesde) {
        this.rentaDesde = rentaDesde;
    }

    public BigDecimal getRentaHasta() {
        return rentaHasta;
    }

    public void setRentaHasta(BigDecimal rentaHasta) {
        this.rentaHasta = rentaHasta;
    }
}
