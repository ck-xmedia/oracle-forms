package com.forms.to.angular.oracle_form.guay_solbeco.entities;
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
@Table(name = "GICE_CE_CENTROS")
public class GiceCeCentros {
    @Id
    @Column(name = "CD_CENTRO", nullable = false, length = 8)
    private String cdCentro;

    @Column(name = "DS_CENTRO", length = 100)
    private String dsCentro;

    @Column(name = "CDSUBDIR", length = 1)
    private String cdSubdir;

    @Column(name = "CDGENERICO", length = 3)
    private String cdGenerico;

    @Column(name = "CDTPCENTRO", length = 1)
    private String cdTpCentro;

    @Column(name = "CDNATURALEZA", length = 1)
    private String cdNaturaleza;

    @Column(name = "ITCONCIERTO", nullable = false, length = 1)
    private String itConcierto;

    @Column(name = "CDSITUACION", length = 1)
    private String cdSituacion;

    @Column(name = "CDAMBITO", length = 1)
    private String cdAmbito;

    @Column(name = "TPCREA", length = 2)
    private String tpCrea;

    @Column(name = "CDPROV", length = 2)
    private String cdProv;

    @Column(name = "CDMUNI", length = 3)
    private String cdMuni;

    @Column(name = "CDLOCALIDAD", length = 4)
    private String cdLocalidad;

    @Column(name = "CDDISTRITO", length = 2)
    private String cdDistrito;

    @Column(name = "CDBARRIO", length = 1)
    private String cdBarrio;


    @Column(name = "CDTPVIA", length = 5)
    private String cdTpVia;

    @Column(name = "CDVIAL", length = 5)
    private String cdVial;

    @Column(name = "DOMICILIO", length = 45)
    private String domicilio;

    @Column(name = "NMVIAL", length = 5)
    private String nmVial;

    @Column(name = "CDPOSTAL", length = 5)
    private String cdPostal;

    @Column(name = "ESCALERA", length = 2)
    private String escalera;

    @Column(name = "PISO", length = 2)
    private String piso;

    @Column(name = "PUERTA", length = 2)
    private String puerta;

    @Column(name = "UTM_X")
    private Double utmX;

    @Column(name = "UTM_Y")
    private Double utmY;

    @Column(name = "TPCALCULO_LOC", length = 1)
    private String tpCalculoLoc;

    @Column(name = "NIF_TITULAR", length = 9)
    private String nifTitular;

    @Column(name = "TITULAR", length = 60)
    private String titular;

    @Column(name = "NIF_CENTRO", length = 9)
    private String nifCentro;

    @Column(name = "CDENTIDAD", length = 2)
    private String cdEntidad;

    @Column(name = "CDAGRUPACION", length = 1)
    private String cdAgrupacion;

    @Column(name = "CDDERECHO", length = 1)
    private String cdDerecho;

    @Column(name = "NMDOCUMENTO_CREA")
    private Integer nmDocumentoCrea;

    @Column(name = "TPAUTORIZA", length = 2)
    private String tpAutoriza;

    @Column(name = "NMDOCUMENTO_MOD")
    private Integer nmDocumentoMod;

    @Column(name = "FCCREA_INST")
    @Temporal(TemporalType.DATE)
    private Date fcCreaInst;

    @Column(name = "OBSERVACIONES", length = 2000)
    private String observaciones;

    @Column(name = "CDUSUARIO", nullable = false, length = 12)
    private String cdUsuario;

    @Column(name = "FCALTA")
    @Temporal(TemporalType.DATE)
    private Date fcAlta;

    @Column(name = "FCMODIF", nullable = false)
    @Temporal(TemporalType.DATE)
    private Date fcModif;

    @Column(name = "FCTRANSMI_MEC")
    @Temporal(TemporalType.DATE)
    private Date fcTransmiMec;

    @Column(name = "NMSEC_MEC")
    private Integer nmSecMec;

    // Getters and Setters

    public String getCdCentro() {
        return cdCentro;
    }

    public void setCdCentro(String cdCentro) {
        this.cdCentro = cdCentro;
    }

    public String getDsCentro() {
        return dsCentro;
    }

    public void setDsCentro(String dsCentro) {
        this.dsCentro = dsCentro;
    }

    public String getCdSubdir() {
        return cdSubdir;
    }

    public void setCdSubdir(String cdSubdir) {
        this.cdSubdir = cdSubdir;
    }

    public String getCdGenerico() {
        return cdGenerico;
    }

    public void setCdGenerico(String cdGenerico) {
        this.cdGenerico = cdGenerico;
    }

    public String getCdTpCentro() {
        return cdTpCentro;
    }

    public void setCdTpCentro(String cdTpCentro) {
        this.cdTpCentro = cdTpCentro;
    }

    public String getCdNaturaleza() {
        return cdNaturaleza;
    }

    public void setCdNaturaleza(String cdNaturaleza) {
        this.cdNaturaleza = cdNaturaleza;
    }

    public String getItConcierto() {
        return itConcierto;
    }

    public void setItConcierto(String itConcierto) {
        this.itConcierto = itConcierto;
    }

    public String getCdSituacion() {
        return cdSituacion;
    }

    public void setCdSituacion(String cdSituacion) {
        this.cdSituacion = cdSituacion;
    }

    public String getCdAmbito() {
        return cdAmbito;
    }

    public void setCdAmbito(String cdAmbito) {
        this.cdAmbito = cdAmbito;
    }

    public String getTpCrea() {
        return tpCrea;
    }

    public void setTpCrea(String tpCrea) {
        this.tpCrea = tpCrea;
    }

    public String getCdProv() {
        return cdProv;
    }

    public void setCdProv(String cdProv) {
        this.cdProv = cdProv;
    }

    public String getCdMuni() {
        return cdMuni;
    }

    public void setCdMuni(String cdMuni) {
        this.cdMuni = cdMuni;
    }

    public String getCdLocalidad() {
        return cdLocalidad;
    }

    public void setCdLocalidad(String cdLocalidad) {
        this.cdLocalidad = cdLocalidad;
    }

    public String getCdDistrito() {
        return cdDistrito;
    }

    public void setCdDistrito(String cdDistrito) {
        this.cdDistrito = cdDistrito;
    }

    public String getCdBarrio() {
        return cdBarrio;
    }

    public void setCdBarrio(String cdBarrio) {
        this.cdBarrio = cdBarrio;
    }

    public String getCdTpVia() {
        return cdTpVia;
    }

    public void setCdTpVia(String cdTpVia) {
        this.cdTpVia = cdTpVia;
    }

    public String getCdVial() {
        return cdVial;
    }

    public void setCdVial(String cdVial) {
        this.cdVial = cdVial;
    }

    public String getDomicilio() {
        return domicilio;
    }

    public void setDomicilio(String domicilio) {
        this.domicilio = domicilio;
    }

    public String getNmVial() {
        return nmVial;
    }

    public void setNmVial(String nmVial) {
        this.nmVial = nmVial;
    }

    public String getCdPostal() {
        return cdPostal;
    }

    public void setCdPostal(String cdPostal) {
        this.cdPostal = cdPostal;
    }

    public String getEscalera() {
        return escalera;
    }

    public void setEscalera(String escalera) {
        this.escalera = escalera;
    }

    public String getPiso() {
        return piso;
    }

    public void setPiso(String piso) {
        this.piso = piso;
    }

    public String getPuerta() {
        return puerta;
    }

    public void setPuerta(String puerta) {
        this.puerta = puerta;
    }

    public Double getUtmX() {
        return utmX;
    }

    public void setUtmX(Double utmX) {
        this.utmX = utmX;
    }

    public Double getUtmY() {
        return utmY;
    }

    public void setUtmY(Double utmY) {
        this.utmY = utmY;
    }

    public String getTpCalculoLoc() {
        return tpCalculoLoc;
    }

    public void setTpCalculoLoc(String tpCalculoLoc) {
        this.tpCalculoLoc = tpCalculoLoc;
    }

    public String getNifTitular() {
        return nifTitular;
    }

    public void setNifTitular(String nifTitular) {
        this.nifTitular = nifTitular;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public String getNifCentro() {
        return nifCentro;
    }

    public void setNifCentro(String nifCentro) {
        this.nifCentro = nifCentro;
    }

    public String getCdEntidad() {
        return cdEntidad;
    }

    public void setCdEntidad(String cdEntidad) {
        this.cdEntidad = cdEntidad;
    }

    public String getCdAgrupacion() {
        return cdAgrupacion;
    }

    public void setCdAgrupacion(String cdAgrupacion) {
        this.cdAgrupacion = cdAgrupacion;
    }

    public String getCdDerecho() {
        return cdDerecho;
    }

    public void setCdDerecho(String cdDerecho) {
        this.cdDerecho = cdDerecho;
    }

    public Integer getNmDocumentoCrea() {
        return nmDocumentoCrea;
    }

    public void setNmDocumentoCrea(Integer nmDocumentoCrea) {
        this.nmDocumentoCrea = nmDocumentoCrea;
    }

    public String getTpAutoriza() {
        return tpAutoriza;
    }

    public void setTpAutoriza(String tpAutoriza) {
        this.tpAutoriza = tpAutoriza;
    }

    public Integer getNmDocumentoMod() {
        return nmDocumentoMod;
    }

    public void setNmDocumentoMod(Integer nmDocumentoMod) {
        this.nmDocumentoMod = nmDocumentoMod;
    }

    public Date getFcCreaInst() {
        return fcCreaInst;
    }

    public void setFcCreaInst(Date fcCreaInst) {
        this.fcCreaInst = fcCreaInst;
    }

    public String getObservaciones() {
        return observaciones;
    }

    public void setObservaciones(String observaciones) {
        this.observaciones = observaciones;
    }

    public String getCdUsuario() {
        return cdUsuario;
    }

    public void setCdUsuario(String cdUsuario) {
        this.cdUsuario = cdUsuario;
    }

    public Date getFcAlta() {
        return fcAlta;
    }

    public void setFcAlta(Date fcAlta) {
        this.fcAlta = fcAlta;
    }

    public Date getFcModif() {
        return fcModif;
    }

    public void setFcModif(Date fcModif) {
        this.fcModif = fcModif;
    }

    public Date getFcTransmiMec() {
        return fcTransmiMec;
    }

    public void setFcTransmiMec(Date fcTransmiMec) {
        this.fcTransmiMec = fcTransmiMec;
    }

    public Integer getNmSecMec() {
        return nmSecMec;
    }

    public void setNmSecMec(Integer nmSecMec) {
        this.nmSecMec = nmSecMec;
    }
}
