package com.forms.to.angular.oracle_form.guay_lespca_fp.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


public class InsertTRentaTemp {

    private String resolucion;
    private String dsresultado;
    private String itdesglose;
    private Long nmProceso;
    private Integer nmLinea;
    private String cdAyuda;
    private Integer cdCurso;
    private String cdTurno;
    private Double  desde;
    private Double  hasta;
    private Long numSol;
    private String cdTpResult;
    private String cdTpRes;
    private String itAmbas;
    

    // Getters and Setters
    public String getResolucion() {
        return resolucion;
    }

    public void setResolucion(String resolucion) {
        this.resolucion = resolucion;
    }

    public String getDsResultado() {
        return dsresultado;
    }

    public void setDsResultado(String dsresultado) {
        this.dsresultado = dsresultado;
    }

    public String getItDesglose() {
        return itdesglose;
    }

    public void setItDesglose(String itdesglose) {
        this.itdesglose = itdesglose;
    }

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


    public String getCdTpRes() {
        return cdTpRes;
    }

    public void setCdTpRes(String cdTpRes) {
        this.cdTpRes = cdTpRes;
    }



    public String getItAmbas() {
        return itAmbas;
    }

    public void setItAmbas(String itAmbas) {
        this.itAmbas = itAmbas;
    }



}
