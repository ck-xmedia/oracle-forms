package com.forms.to.angular.oracle_form.guay_solbeco.entities;

import jakarta.persistence.Column;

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
@Table(name = "GUAY_TPRESULTADO")
public class GuayTpresultado {
    
    @Id
    @Column(name = "CDTPRESULT", nullable = false, length = 3)
    private String cdTpresult;  // Assuming CDGENERICO is the primary key

    @Column(name = "DSTPRESULT", length = 20)
    private String dsTpresult;

    

    public String getCdTpresult() {
        return cdTpresult;
    }

    public void setCdTpresult(String cdTpresult) {
        this.cdTpresult = cdTpresult;
    }

    public String getDsTpresult() {
        return dsTpresult;
    }

    public void setDsTpresult(String dsTpresult) {
        this.dsTpresult = dsTpresult;
    }

    
}
