package com.forms.to.angular.oracle_form.guay_curso.entities;


import java.math.BigDecimal;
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
@Table(name = "GUAY_CONVENIO_AYUN")
public class GuayConvenioAyun {
    

    @Id
    @Column(name = "CDAYUDA", nullable = false, length = 4)
    private String cdAyuda;

    @Column(name = "CDCURSO", nullable = false)
    private Integer cdCurso;

    @Column(name = "CDMUNI", nullable = false, length = 3)
    private String cdMuni;

    @Column(name = "IMP_PTO", precision = 13, scale = 2)
    private BigDecimal impPto;

    @Column(name = "IMP_GTO", precision = 13, scale = 2)
    private BigDecimal impGto;

    @Column(name = "IMP_PAGADO", precision = 13, scale = 2)
    private BigDecimal impPagado;

    @Column(name = "FCDESDE")
    @Temporal(TemporalType.DATE)
    private Date fcDesde;

    @Column(name = "FCHASTA")
    @Temporal(TemporalType.DATE)
    private Date fcHasta;

    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "FCALTA", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fcAlta;

    @Column(name = "IDMODI", length = 20)
    private String idModi;

    @Column(name = "FCMODI")
    @Temporal(TemporalType.DATE)
    private Date fcModi;

    @Column(name = "IDBAJA", length = 12)
    private String idBaja;

    @Column(name = "FCBAJA")
    @Temporal(TemporalType.DATE)
    private Date fcBaja;

    @Column(name = "DSORIGEN", nullable = false, length = 50)
    private String dsOrigen;

    @Column(name = "PORCEN_PRIM_PAG", precision = 5, scale = 2)
    private BigDecimal porcenPrimPag;

    @Column(name = "IMP_PRIM_PAG", precision = 13, scale = 2)
    private BigDecimal impPrimPag;

    @Column(name = "PORCEN_SEG_PAG", precision = 5, scale = 2)
    private BigDecimal porcenSegPag;

    @Column(name = "IMP_SEG_PAG", precision = 13, scale = 2)
    private BigDecimal impSegPag;

    @Column(name = "IMP_TER_PAG", precision = 13, scale = 2)
    private BigDecimal impTerPag;

    // Getters and Setters

    public String getCdAyuda() {
        return cdAyuda;
    }

    public void setCdAyuda(String cdAyuda) {
        this.cdAyuda = cdAyuda;
    }

    public Integer getCdCurso() {
        return cdCurso;
    }

    public void setCdCurso(Integer cdCurso) {
        this.cdCurso = cdCurso;
    }

    public String getCdMuni() {
        return cdMuni;
    }

    public void setCdMuni(String cdMuni) {
        this.cdMuni = cdMuni;
    }

    public BigDecimal getImpPto() {
        return impPto;
    }

    public void setImpPto(BigDecimal impPto) {
        this.impPto = impPto;
    }

    public BigDecimal getImpGto() {
        return impGto;
    }

    public void setImpGto(BigDecimal impGto) {
        this.impGto = impGto;
    }

    public BigDecimal getImpPagado() {
        return impPagado;
    }

    public void setImpPagado(BigDecimal impPagado) {
        this.impPagado = impPagado;
    }

    public Date getFcDesde() {
        return fcDesde;
    }

    public void setFcDesde(Date fcDesde) {
        this.fcDesde = fcDesde;
    }

    public Date getFcHasta() {
        return fcHasta;
    }

    public void setFcHasta(Date fcHasta) {
        this.fcHasta = fcHasta;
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

    public String getIdBaja() {
        return idBaja;
    }

    public void setIdBaja(String idBaja) {
        this.idBaja = idBaja;
    }

    public Date getFcBaja() {
        return fcBaja;
    }

    public void setFcBaja(Date fcBaja) {
        this.fcBaja = fcBaja;
    }

    public String getDsOrigen() {
        return dsOrigen;
    }

    public void setDsOrigen(String dsOrigen) {
        this.dsOrigen = dsOrigen;
    }

    public BigDecimal getPorcenPrimPag() {
        return porcenPrimPag;
    }

    public void setPorcenPrimPag(BigDecimal porcenPrimPag) {
        this.porcenPrimPag = porcenPrimPag;
    }

    public BigDecimal getImpPrimPag() {
        return impPrimPag;
    }

    public void setImpPrimPag(BigDecimal impPrimPag) {
        this.impPrimPag = impPrimPag;
    }

    public BigDecimal getPorcenSegPag() {
        return porcenSegPag;
    }

    public void setPorcenSegPag(BigDecimal porcenSegPag) {
        this.porcenSegPag = porcenSegPag;
    }

    public BigDecimal getImpSegPag() {
        return impSegPag;
    }

    public void setImpSegPag(BigDecimal impSegPag) {
        this.impSegPag = impSegPag;
    }

    public BigDecimal getImpTerPag() {
        return impTerPag;
    }

    public void setImpTerPag(BigDecimal impTerPag) {
        this.impTerPag = impTerPag;
    }
}
