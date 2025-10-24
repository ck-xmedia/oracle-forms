package com.forms.to.angular.oracle_form.guay_lespca_fp.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.TemporalType;
import java.sql.Date;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;

@Entity
@Table(name = "GUAY_H_FAMILIA")
public class GuayHFamilia {
        @Id
    @Column(name = "CDAYUDA", nullable = false, length = 4)
    private String cdAyuda;

    @Column(name = "CDCURSO", nullable = false)
    private Integer cdCurso;

    @Column(name = "CDFAMILIA", nullable = false, length = 7)
    private String cdFamilia;

    @Column(name = "CDSITULAB", length = 1)
    private String cdSituLab;

    @Column(name = "CDSITUSOCI", length = 1)
    private String cdSitusoci;

    @Column(name = "CDSITUCONVI", length = 1)
    private String cdSituConvi;

    @Column(name = "NMMIEMBROS")
    private Integer nmMiembros;

    @Column(name = "ITNUMEROSA", length = 1)
    private String itNumerosa;

    @Column(name = "MENORES3")
    private Integer menores3;

    @Column(name = "MENORES16")
    private Integer menores16;

    @Column(name = "RENTA")
    private Double renta;

    @Column(name = "NMHERMANOS_ENF")
    private Integer nmHermanosEnf;

    @Column(name = "ACOGIMIENTO", length = 1)
    private String acogimiento;

    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "FCALTA", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fAlta;

    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "FCMODI")
    @Temporal(TemporalType.DATE)
    private Date fModi;

    @Column(name = "NMINCIDENCIA")
    private Integer nmIncidencia;

    @Column(name = "ITVT", nullable = false, length = 1)
    private String itvt;

    @Column(name = "TITULO_FN", length = 50)
    private String tituloFn;

    @Column(name = "FCVIGENCIA_FN")
    @Temporal(TemporalType.DATE)
    private Date fVigenciaFn;

    @Column(name = "ITENVIADO_EMAIL", length = 9)
    private String itEnviadoEmail;

    @Column(name = "RENTA_FAM")
    private Double rentaFam;

    @Column(name = "NMMIEMBROS_RENTA")
    private Integer nmMiembrosRenta;

    @Column(name = "CD_CATEGORIA", length = 1)
    private String cdCategoria;

    @Column(name = "ITMONOPARENTAL", length = 1)
    private String itMonoParental;

    @Column(name = "ITEMANCIPACION", length = 1)
    private String itEmancipacion;

    @Column(name = "CD_CCAA_FN", length = 2)
    private String cdCcaaFn;

    @Column(name = "NM_RENTA_FAM_IMV")
    private Double nmRentaFamImv;

    @Column(name = "NM_RENTA_CAP_IMV")
    private Double nmRentaCapImv;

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

    public String getCdFamilia() {
        return cdFamilia;
    }

    public void setCdFamilia(String cdFamilia) {
        this.cdFamilia = cdFamilia;
    }

    public String getCdSituLab() {
        return cdSituLab;
    }

    public void setCdSituLab(String cdSituLab) {
        this.cdSituLab = cdSituLab;
    }

    public String getCdSitusoci() {
        return cdSitusoci;
    }

    public void setCdSitusoci(String cdSitusoci) {
        this.cdSitusoci = cdSitusoci;
    }

    public String getCdSituConvi() {
        return cdSituConvi;
    }

    public void setCdSituConvi(String cdSituConvi) {
        this.cdSituConvi = cdSituConvi;
    }

    public Integer getNmMiembros() {
        return nmMiembros;
    }

    public void setNmMiembros(Integer nmMiembros) {
        this.nmMiembros = nmMiembros;
    }

    public String getItNumerosa() {
        return itNumerosa;
    }

    public void setItNumerosa(String itNumerosa) {
        this.itNumerosa = itNumerosa;
    }

    public Integer getMenores3() {
        return menores3;
    }

    public void setMenores3(Integer menores3) {
        this.menores3 = menores3;
    }

    public Integer getMenores16() {
        return menores16;
    }

    public void setMenores16(Integer menores16) {
        this.menores16 = menores16;
    }

    public Double getRenta() {
        return renta;
    }

    public void setRenta(Double renta) {
        this.renta = renta;
    }

    public Integer getNmHermanosEnf() {
        return nmHermanosEnf;
    }

    public void setNmHermanosEnf(Integer nmHermanosEnf) {
        this.nmHermanosEnf = nmHermanosEnf;
    }

    public String getAcogimiento() {
        return acogimiento;
    }

    public void setAcogimiento(String acogimiento) {
        this.acogimiento = acogimiento;
    }

    public String getIdAlta() {
        return idAlta;
    }

    public void setIdAlta(String idAlta) {
        this.idAlta = idAlta;
    }

    public Date getfAlta() {
        return fAlta;
    }

    public void setfAlta(Date fAlta) {
        this.fAlta = fAlta;
    }

    public String getIdModi() {
        return idModi;
    }

    public void setIdModi(String idModi) {
        this.idModi = idModi;
    }

    public Date getfModi() {
        return fModi;
    }

    public void setfModi(Date fModi) {
        this.fModi = fModi;
    }

    public Integer getNmIncidencia() {
        return nmIncidencia;
    }

    public void setNmIncidencia(Integer nmIncidencia) {
        this.nmIncidencia = nmIncidencia;
    }

    public String getItvt() {
        return itvt;
    }

    public void setItvt(String itvt) {
        this.itvt = itvt;
    }

    public String getTituloFn() {
        return tituloFn;
    }

    public void setTituloFn(String tituloFn) {
        this.tituloFn = tituloFn;
    }

    public Date getfVigenciaFn() {
        return fVigenciaFn;
    }

    public void setfVigenciaFn(Date fVigenciaFn) {
        this.fVigenciaFn = fVigenciaFn;
    }

    public String getItEnviadoEmail() {
        return itEnviadoEmail;
    }

    public void setItEnviadoEmail(String itEnviadoEmail) {
        this.itEnviadoEmail = itEnviadoEmail;
    }

    public Double getRentaFam() {
        return rentaFam;
    }

    public void setRentaFam(Double rentaFam) {
        this.rentaFam = rentaFam;
    }

    public Integer getNmMiembrosRenta() {
        return nmMiembrosRenta;
    }

    public void setNmMiembrosRenta(Integer nmMiembrosRenta) {
        this.nmMiembrosRenta = nmMiembrosRenta;
    }

    public String getCdCategoria() {
        return cdCategoria;
    }

    public void setCdCategoria(String cdCategoria) {
        this.cdCategoria = cdCategoria;
    }

    public String getItMonoParental() {
        return itMonoParental;
    }

    public void setItMonoParental(String itMonoParental) {
        this.itMonoParental = itMonoParental;
    }

    public String getItEmancipacion() {
        return itEmancipacion;
    }

    public void setItEmancipacion(String itEmancipacion) {
        this.itEmancipacion = itEmancipacion;
    }

    public String getCdCcaaFn() {
        return cdCcaaFn;
    }

    public void setCdCcaaFn(String cdCcaaFn) {
        this.cdCcaaFn = cdCcaaFn;
    }

    public Double getNmRentaFamImv() {
        return nmRentaFamImv;
    }

    public void setNmRentaFamImv(Double nmRentaFamImv) {
        this.nmRentaFamImv = nmRentaFamImv;
    }

    public Double getNmRentaCapImv() {
        return nmRentaCapImv;
    }

    public void setNmRentaCapImv(Double nmRentaCapImv) {
        this.nmRentaCapImv = nmRentaCapImv;
    }
}
