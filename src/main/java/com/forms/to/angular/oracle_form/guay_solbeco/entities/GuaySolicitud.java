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
@Table(name = "GUAY_SOLICITUD")
public class GuaySolicitud {


    @Id
    @Column(name = "CDAYUDA", nullable = false, length = 4)
    private String cdAyuda;

    @Column(name = "CDALUMNO", nullable = false)
    private Long cdAlumno;

    @Column(name = "CDBANCO")
    private Long cdBanco;

    @Column(name = "CDCENTRO", length = 8)
    private String cdCentro;

    @Column(name = "CDCENTRO_DUP", length = 8)
    private String cdCentroDup;

    @Column(name = "CDCURSO", nullable = false)
    private Long cdCurso;

    @Column(name = "CDDIGITO")
    private Long cdDigito;

    @Column(name = "CDMOTIBARE", length = 2)
    private String cdMotibare;

    @Column(name = "CDNIVEL_EDUCATIVO", length = 2)
    private String cdNivelEducativo;

    @Column(name = "CDSUBTIPO", length = 5)
    private String cdSubtipo;

    @Column(name = "CDSUCU")
    private Long cdSucu;

    @Column(name = "CDTPIDENT_CUENTA", length = 1)
    private String cdTpIdentCuenta;

    @Column(name = "CDTPRESULT", nullable = false, length = 1)
    private String cdTpResult;

    @Column(name = "CDTURNO", nullable = false, length = 3)
    private String cdTurno;

    @Column(name = "CUOTA")
    private Double cuota;

    @Column(name = "DD_ASISTENCIA")
    private Long ddAsistencia;

    @Column(name = "DSREPARO", length = 2000)
    private String dsReparo;

    @Column(name = "ED_ESPECIAL", length = 1)
    private String edEspecial;

    @Column(name = "FCALTA")
    private Date fcAlta;

    @Column(name = "FCMODI")
    private Date fcModi;

    @Column(name = "FCSOLICITUD")
    private Date fcSolicitud;

    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "IMP_AYUDA")
    private Double impAyuda;

    @Column(name = "INTEGRACION", length = 1)
    private String integracion;

    @Column(name = "ITDUPLICADO", nullable = false, length = 1)
    private String itDuplicado;

    @Column(name = "ITIMP_MODIF", nullable = false, length = 1)
    private String itImpModif;

    @Column(name = "ITSOLAT", nullable = false, length = 1)
    private String itSolat;

    @Column(name = "KM_CENTRO")
    private Double kmCentro;

    @Column(name = "NIF_CUENTA", length = 15)
    private String nifCuenta;

    @Column(name = "NMBENEF")
    private Long nmBenef;

    @Column(name = "NMCUENTA", length = 10)
    private String nmCuenta;

    @Column(name = "NMCURSO")
    private Long nmCurso;

    @Column(name = "NMSOLICITUD")
    private Long nmSolicitud;

    @Column(name = "ORDEN_LETRA")
    private Long ordenLetra;

    @Column(name = "PUNTOS")
    private Double puntos;

    @Column(name = "PUNTOS_ORD")
    private Double puntosOrd;

    // Getters and Setters

    public String getCdAyuda() {
        return cdAyuda;
    }

    public void setCdAyuda(String cdAyuda) {
        this.cdAyuda = cdAyuda;
    }

    public Long getCdAlumno() {
        return cdAlumno;
    }

    public void setCdAlumno(Long cdAlumno) {
        this.cdAlumno = cdAlumno;
    }

    public Long getCdBanco() {
        return cdBanco;
    }

    public void setCdBanco(Long cdBanco) {
        this.cdBanco = cdBanco;
    }

    public String getCdCentro() {
        return cdCentro;
    }

    public void setCdCentro(String cdCentro) {
        this.cdCentro = cdCentro;
    }

    public String getCdCentroDup() {
        return cdCentroDup;
    }

    public void setCdCentroDup(String cdCentroDup) {
        this.cdCentroDup = cdCentroDup;
    }

    public Long getCdCurso() {
        return cdCurso;
    }

    public void setCdCurso(Long cdCurso) {
        this.cdCurso = cdCurso;
    }

    public Long getCdDigito() {
        return cdDigito;
    }

    public void setCdDigito(Long cdDigito) {
        this.cdDigito = cdDigito;
    }

    public String getCdMotibare() {
        return cdMotibare;
    }

    public void setCdMotibare(String cdMotibare) {
        this.cdMotibare = cdMotibare;
    }

    public String getCdNivelEducativo() {
        return cdNivelEducativo;
    }

    public void setCdNivelEducativo(String cdNivelEducativo) {
        this.cdNivelEducativo = cdNivelEducativo;
    }

    public String getCdSubtipo() {
        return cdSubtipo;
    }

    public void setCdSubtipo(String cdSubtipo) {
        this.cdSubtipo = cdSubtipo;
    }

    public Long getCdSucu() {
        return cdSucu;
    }

    public void setCdSucu(Long cdSucu) {
        this.cdSucu = cdSucu;
    }

    public String getCdTpIdentCuenta() {
        return cdTpIdentCuenta;
    }

    public void setCdTpIdentCuenta(String cdTpIdentCuenta) {
        this.cdTpIdentCuenta = cdTpIdentCuenta;
    }

    public String getCdTpResult() {
        return cdTpResult;
    }

    public void setCdTpResult(String cdTpResult) {
        this.cdTpResult = cdTpResult;
    }

    public String getCdTurno() {
        return cdTurno;
    }

    public void setCdTurno(String cdTurno) {
        this.cdTurno = cdTurno;
    }

    public Double getCuota() {
        return cuota;
    }

    public void setCuota(Double cuota) {
        this.cuota = cuota;
    }

    public Long getDdAsistencia() {
        return ddAsistencia;
    }

    public void setDdAsistencia(Long ddAsistencia) {
        this.ddAsistencia = ddAsistencia;
    }

    public String getDsReparo() {
        return dsReparo;
    }

    public void setDsReparo(String dsReparo) {
        this.dsReparo = dsReparo;
    }

    public String getEdEspecial() {
        return edEspecial;
    }

    public void setEdEspecial(String edEspecial) {
        this.edEspecial = edEspecial;
    }

    public Date getFcAlta() {
        return fcAlta;
    }

    public void setFcAlta(Date fcAlta) {
        this.fcAlta = fcAlta;
    }

    public Date getFcModi() {
        return fcModi;
    }

    public void setFcModi(Date fcModi) {
        this.fcModi = fcModi;
    }

    public Date getFcSolicitud() {
        return fcSolicitud;
    }

    public void setFcSolicitud(Date fcSolicitud) {
        this.fcSolicitud = fcSolicitud;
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

    public Double getImpAyuda() {
        return impAyuda;
    }

    public void setImpAyuda(Double impAyuda) {
        this.impAyuda = impAyuda;
    }

    public String getIntegracion() {
        return integracion;
    }

    public void setIntegracion(String integracion) {
        this.integracion = integracion;
    }

    public String getItDuplicado() {
        return itDuplicado;
    }

    public void setItDuplicado(String itDuplicado) {
        this.itDuplicado = itDuplicado;
    }

    public String getItImpModif() {
        return itImpModif;
    }

    public void setItImpModif(String itImpModif) {
        this.itImpModif = itImpModif;
    }

    public String getItSolat() {
        return itSolat;
    }

    public void setItSolat(String itSolat) {
        this.itSolat = itSolat;
    }

    public Double getKmCentro() {
        return kmCentro;
    }

    public void setKmCentro(Double kmCentro) {
        this.kmCentro = kmCentro;
    }

    public String getNifCuenta() {
        return nifCuenta;
    }

    public void setNifCuenta(String nifCuenta) {
        this.nifCuenta = nifCuenta;
    }

    public Long getNmBenef() {
        return nmBenef;
    }

    public void setNmBenef(Long nmBenef) {
        this.nmBenef = nmBenef;
    }

    public String getNmCuenta() {
        return nmCuenta;
    }

    public void setNmCuenta(String nmCuenta) {
        this.nmCuenta = nmCuenta;
    }

    public Long getNmCurso() {
        return nmCurso;
    }

    public void setNmCurso(Long nmCurso) {
        this.nmCurso = nmCurso;
    }

    public Long getNmSolicitud() {
        return nmSolicitud;
    }

    public void setNmSolicitud(Long nmSolicitud) {
        this.nmSolicitud = nmSolicitud;
    }

    public Long getOrdenLetra() {
        return ordenLetra;
    }

    public void setOrdenLetra(Long ordenLetra) {
        this.ordenLetra = ordenLetra;
    }

    public Double getPuntos() {
        return puntos;
    }

    public void setPuntos(Double puntos) {
        this.puntos = puntos;
    }

    public Double getPuntosOrd() {
        return puntosOrd;
    }

    public void setPuntosOrd(Double puntosOrd) {
        this.puntosOrd = puntosOrd;
    }
    
}
