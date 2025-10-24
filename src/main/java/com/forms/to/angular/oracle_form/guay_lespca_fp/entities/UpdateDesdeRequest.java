package com.forms.to.angular.oracle_form.guay_lespca_fp.entities;

public class UpdateDesdeRequest {
    
    private Long nmProceso;
    private String cdAyuda;
    private Integer cdCurso;
    private Double vMinimo;
    private Double rentaMin;

    // Getters and Setters
    public Long getNmProceso() {
        return nmProceso;
    }

    public void setNmProceso(Long nmProceso) {
        this.nmProceso = nmProceso;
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

    public Double getVMinimo() {
        return vMinimo;
    }

    public void setVMinimo(Double vMinimo) {
        this.vMinimo = vMinimo;
    }

    public Double getRentaMin() {
        return rentaMin;
    }

    public void setRentaMin(Double rentaMin) {
        this.rentaMin = rentaMin;
    }
}
