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
@Table(name = "GUAY_ALUMNO")
public class GuayAlumno {
    
    @Id
    @Column(name = "CDALUMNO", nullable = false)
    private Long cdAlumno;  // Primary key, assuming it's the identifier

    @Column(name = "CDTPIDENT", length = 1)
    private String cdTpIdent;

    @Column(name = "CDALUMNO_SICE")
    private Long cdAlumnoSice;

    @Column(name = "CDFAMILIA", length = 7)
    private String cdFamilia;

    @Column(name = "NIFCIF", length = 15)
    private String nifCif;

    @Column(name = "NOMBRE", nullable = false, length = 60)
    private String nombre;

    @Column(name = "APELL1", nullable = false, length = 40)
    private String apell1;

    @Column(name = "APELL2", length = 40)
    private String apell2;

    @Column(name = "SEXO", length = 1)
    private String sexo;

    @Column(name = "FON_NOM", length = 4)
    private String fonNom;

    @Column(name = "FON_APE1", length = 4)
    private String fonApe1;

    @Column(name = "PAIS", length = 3)
    private String pais;

    @Column(name = "ENFERMEDAD", length = 1)
    private String enfermedad;

    @Column(name = "FON_APE2", length = 4)
    private String fonApe2;

    @Column(name = "CDTPVIAL", length = 5)
    private String cdTpVial;

    @Column(name = "DSVIAL", length = 50)
    private String dsVial;

    @Column(name = "NMVIAL", length = 5)
    private String nmVial;

    @Column(name = "ESCALERA", length = 2)
    private String escalera;

    @Column(name = "PISO", length = 2)
    private String piso;

    @Column(name = "PUERTA", length = 3)
    private String puerta;

    @Column(name = "CDPROV", length = 2)
    private String cdProv;

    @Column(name = "CDMUNI", length = 3)
    private String cdMuni;

    @Column(name = "CDPOSTAL", length = 5)
    private String cdPostal;

    @Column(name = "TEL1")
    private Long tel1;

    @Column(name = "TEL2")
    private Long tel2;

    @Column(name = "EMAIL", length = 50)
    private String email;

    @Column(name = "FCNACIMIENTO")
    private Date fcNacimiento;

    @Column(name = "INTER_SOCIAL", length = 1)
    private String interSocial;

    @Column(name = "ACOGIMIENTO", length = 1)
    private String acogimiento;

    @Column(name = "IDALTA", nullable = false, length = 12)
    private String idAlta;

    @Column(name = "FCALTA", nullable = false)
    private Date fcAlta;

    @Column(name = "IDMODI", length = 12)
    private String idModi;

    @Column(name = "FCMODI")
    private Date fcModi;

    @Column(name = "NIA")
    private Long nia;

    @Column(name = "FAX")
    private Long fax;

    @Column(name = "PORTAL", length = 6)
    private String portal;

    @Column(name = "BLOQUE", length = 5)
    private String bloque;

    @Column(name = "DUPLICADO", length = 6)
    private String duplicado;

    @Column(name = "CDCURSO")
    private Integer cdCurso;

    @Column(name = "DUE", length = 20)
    private String due;

    @Column(name = "DSMUNI", length = 50)
    private String dsMuni;

    @Column(name = "NOMBRE_NOR", length = 60)
    private String nombreNor;

    @Column(name = "APELL1_NOR", length = 40)
    private String apell1Nor;

    @Column(name = "APELL2_NOR", length = 40)
    private String apell2Nor;

    @Column(name = "TL_OTROS_DATOS_LOC", length = 100)
    private String tlOtrosDatosLoc;

    // Getters and Setters

    public Long getCdAlumno() {
        return cdAlumno;
    }

    public void setCdAlumno(Long cdAlumno) {
        this.cdAlumno = cdAlumno;
    }

    public String getCdTpIdent() {
        return cdTpIdent;
    }

    public void setCdTpIdent(String cdTpIdent) {
        this.cdTpIdent = cdTpIdent;
    }

    public Long getCdAlumnoSice() {
        return cdAlumnoSice;
    }

    public void setCdAlumnoSice(Long cdAlumnoSice) {
        this.cdAlumnoSice = cdAlumnoSice;
    }

    public String getCdFamilia() {
        return cdFamilia;
    }

    public void setCdFamilia(String cdFamilia) {
        this.cdFamilia = cdFamilia;
    }

    public String getNifCif() {
        return nifCif;
    }

    public void setNifCif(String nifCif) {
        this.nifCif = nifCif;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApell1() {
        return apell1;
    }

    public void setApell1(String apell1) {
        this.apell1 = apell1;
    }

    public String getApell2() {
        return apell2;
    }

    public void setApell2(String apell2) {
        this.apell2 = apell2;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getFonNom() {
        return fonNom;
    }

    public void setFonNom(String fonNom) {
        this.fonNom = fonNom;
    }

    public String getFonApe1() {
        return fonApe1;
    }

    public void setFonApe1(String fonApe1) {
        this.fonApe1 = fonApe1;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getEnfermedad() {
        return enfermedad;
    }

    public void setEnfermedad(String enfermedad) {
        this.enfermedad = enfermedad;
    }

    public String getFonApe2() {
        return fonApe2;
    }

    public void setFonApe2(String fonApe2) {
        this.fonApe2 = fonApe2;
    }

    public String getCdTpVial() {
        return cdTpVial;
    }

    public void setCdTpVial(String cdTpVial) {
        this.cdTpVial = cdTpVial;
    }

    public String getDsVial() {
        return dsVial;
    }

    public void setDsVial(String dsVial) {
        this.dsVial = dsVial;
    }

    public String getNmVial() {
        return nmVial;
    }

    public void setNmVial(String nmVial) {
        this.nmVial = nmVial;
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

    public String getCdPostal() {
        return cdPostal;
    }

    public void setCdPostal(String cdPostal) {
        this.cdPostal = cdPostal;
    }

    public Long getTel1() {
        return tel1;
    }

    public void setTel1(Long tel1) {
        this.tel1 = tel1;
    }

    public Long getTel2() {
        return tel2;
    }

    public void setTel2(Long tel2) {
        this.tel2 = tel2;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Date getFcNacimiento() {
        return fcNacimiento;
    }

    public void setFcNacimiento(Date fcNacimiento) {
        this.fcNacimiento = fcNacimiento;
    }

    public String getInterSocial() {
        return interSocial;
    }

    public void setInterSocial(String interSocial) {
        this.interSocial = interSocial;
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

    public Long getNia() {
        return nia;
    }

    public void setNia(Long nia) {
        this.nia = nia;
    }

    public Long getFax() {
        return fax;
    }

    public void setFax(Long fax) {
        this.fax = fax;
    }

    public String getPortal() {
        return portal;
    }

    public void setPortal(String portal) {
        this.portal = portal;
    }

    public String getBloque() {
        return bloque;
    }

    public void setBloque(String bloque) {
        this.bloque = bloque;
    }

    public String getDuplicado() {
        return duplicado;
    }

    public void setDuplicado(String duplicado) {
        this.duplicado = duplicado;
    }

    public Integer getCdCurso() {
        return cdCurso;
    }

    public void setCdCurso(Integer cdCurso) {
        this.cdCurso = cdCurso;
    }

    public String getDue() {
        return due;
    }

    public void setDue(String due) {
        this.due = due;
    }

    public String getDsMuni() {
        return dsMuni;
    }

    public void setDsMuni(String dsMuni) {
        this.dsMuni = dsMuni;
    }

    public String getNombreNor() {
        return nombreNor;
    }

    public void setNombreNor(String nombreNor) {
        this.nombreNor = nombreNor;
    }

    public String getApell1Nor() {
        return apell1Nor;
    }

    public void setApell1Nor(String apell1Nor) {
        this.apell1Nor = apell1Nor;
    }

    public String getApell2Nor() {
        return apell2Nor;
    }

    public void setApell2Nor(String apell2Nor) {
        this.apell2Nor = apell2Nor;
    }

    public String getTlOtrosDatosLoc() {
        return tlOtrosDatosLoc;
    }

    public void setTlOtrosDatosLoc(String tlOtrosDatosLoc) {
        this.tlOtrosDatosLoc = tlOtrosDatosLoc;
    }
}
