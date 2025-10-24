package com.forms.to.angular.oracle_form.guay_curso.entities;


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
@Table(name = "GUAY_CURSO")
public class GuayCursoUpdate {

    @Id
    @Column(name = "CDCURSO", nullable = false, precision = 2, scale = 0)
    private Integer cdCurso;

    @Column(name = "DSCURSO", nullable = false, length = 9)
    private String dsCurso;

    @Column(name = "ACTUAL", nullable = false, length = 1)
    private String actual;
 
    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "FCMODI")
    @Temporal(TemporalType.DATE)
    private Date fCModi;


    public Integer getCdCurso() {
        return cdCurso;
    }

    public void setCdCurso(Integer cdCurso) {
        this.cdCurso = cdCurso;
    }

    public String getDsCurso() {
        return dsCurso;
    }

    public void setDsCurso(String dsCurso) {
        this.dsCurso = dsCurso;
    }

    public String getActual() {
        return actual;
    }

    public void setActual(String actual) {
        this.actual = actual;
    }


    public String getIdModi() {
        return idModi;
    }

    public void setIdModi(String idModi) {
        this.idModi = idModi;
    }

    public Date getfCModi() {
        return fCModi;
    }

    public void setfCModi(Date fCModi) {
        this.fCModi = fCModi;
    }

}