package com.forms.to.angular.oracle_form.guay_lespca_fp.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "GUAY_T_RENTA_TEMP")
public class GuayTRentaTemp {
    @Id
    @Column(name = "NMPROCESO", nullable = false)
    private Long nmProceso;

    @Column(name = "NMLINEA", nullable = false)
    private Integer nmLinea;

    @Column(name = "CDAYUDA", nullable = false)
    private String cdAyuda;

    @Column(name = "CDCURSO", nullable = false)
    private Integer cdCurso;

    @Column(name = "CDTURNO", nullable = false)
    private String cdTurno;

    @Column(name = "DESDE", nullable = false)
    private Double  desde;

    @Column(name = "HASTA", nullable = false)
    private Double  hasta;

    @Column(name = "NUMSOL")
    private Long numSol;

    @Column(name = "CDTPRESULT")
    private String cdTpResult;

    @Column(name = "CDSUBTIPO")
    private String cdSubTipo;

    @Column(name = "CDTPRES")
    private String cdTpRes;

    @Column(name = "NMCURSO")
    private Integer nmCurso;

    @Column(name = "ITAMBAS")
    private String itAmbas;

    // Getters and Setters
    public Long getNmProceso() {
        return nmProceso;
    }

    public void setNmProceso(Long nmProceso) {
        this.nmProceso = nmProceso;
    }

    public Integer getNmLinea() {
        return nmLinea;
    }

    public void setNmLinea(Integer nmLinea) {
        this.nmLinea = nmLinea;
    }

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

    public String getCdTurno() {
        return cdTurno;
    }

    public void setCdTurno(String cdTurno) {
        this.cdTurno = cdTurno;
    }

    public Double getDesde() {
        return desde;
    }

    public void setDesde(Double  desde) {
        this.desde = desde;
    }

    public Double getHasta() {
        return hasta;
    }

    public void setHasta(Double  hasta) {
        this.hasta = hasta;
    }

    public Long getNumSol() {
        return numSol;
    }

    public void setNumSol(Long numSol) {
        this.numSol = numSol;
    }

    public String getCdTpResult() {
        return cdTpResult;
    }

    public void setCdTpResult(String cdTpResult) {
        this.cdTpResult = cdTpResult;
    }

    public String getCdSubTipo() {
        return cdSubTipo;
    }

    public void setCdSubTipo(String cdSubTipo) {
        this.cdSubTipo = cdSubTipo;
    }

    public String getCdTpRes() {
        return cdTpRes;
    }

    public void setCdTpRes(String cdTpRes) {
        this.cdTpRes = cdTpRes;
    }

    public Integer getNmCurso() {
        return nmCurso;
    }

    public void setNmCurso(Integer nmCurso) {
        this.nmCurso = nmCurso;
    }

    public String getItAmbas() {
        return itAmbas;
    }

    public void setItAmbas(String itAmbas) {
        this.itAmbas = itAmbas;
    }



}
