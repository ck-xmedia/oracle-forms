package com.forms.to.angular.oracle_form.guay_solbeco.dto;

import java.math.BigDecimal;


import java.sql.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class SolicitudDTO {
    @Id
    private String nmexpte;
    private String nmsolicitud;
    private String dsabrv;
    private String centro;
    private String solicitante;
    private String dstpresult;
    private BigDecimal puntos;
    private BigDecimal impAyuda;
    private String nmexpteEmpS;
    private String nmexpteEmp;
    private String cdcurso;
    private String cdsubdir;
    private String cdcentro;
    private String cdfamiliasol;
    private String cdtpresult;
    private String cdestado;
    private String apell1;
    private String apell2;
    private String nombre;
    private String cdtpident;
    private String nifcif;
    private Date fcsolicitud;
    private String cdalumno;
    private String dsCentro;
    private String cdfamilia;
    private String cdayuda;
    private Date fcsubsanacion;
    private Date fcbaremacion;
    private String nmcurso;
    private String cdturno;
    private String itgrabado;
    private String itgrabadoS;
    private String nmregistro;
    private String nmregistroS;
    private String nmregistroEreg;
    private String cdsubtipo;
}
