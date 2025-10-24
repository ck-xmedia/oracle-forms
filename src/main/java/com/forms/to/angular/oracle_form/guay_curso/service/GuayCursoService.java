package com.forms.to.angular.oracle_form.guay_curso.service;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.forms.to.angular.oracle_form.guay_curso.entities.GuayConvenioEjer;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCursoUpdate;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCursoUpdateDate;
import com.forms.to.angular.oracle_form.guay_curso.repositories.GuayConvenioEjerRepository;
import com.forms.to.angular.oracle_form.guay_curso.repositories.GuayCursoRepository;


@Service
public class GuayCursoService {
    

    private final JdbcTemplate jdbcTemplate;
    private final GuayCursoRepository guayCursoRepository;
    private final GuayConvenioEjerRepository guayConvenioEjerRepository;
    
    @Autowired
    public GuayCursoService(JdbcTemplate jdbcTemplate , GuayCursoRepository guayCursoRepository , GuayConvenioEjerRepository guayConvenioEjerRepository){
       this.jdbcTemplate=jdbcTemplate;
       this.guayCursoRepository=guayCursoRepository;
       this.guayConvenioEjerRepository = guayConvenioEjerRepository;
    
    }


    public List<GuayCurso> getAllCurso() {
        return guayCursoRepository.findAllGuayCurso();
    }

    public List<GuayCurso> getGuayCursosByCdCurso(Integer cdCurso) {
        return guayCursoRepository.findByCdCurso(cdCurso);
    }


    public GuayConvenioEjer findByCdEjerc(String cdejerc) {
        String substring = cdejerc.length() >= 4 ? cdejerc.substring(0, 4) : cdejerc;
        Integer sub =Integer.parseInt(substring);
        return guayConvenioEjerRepository.findByCdEjerc(sub);
    }

    public GuayConvenioEjer findByCdEjerc2(String cdejerc) {
        String substring = cdejerc.length() >= 9 ? cdejerc.substring(5, 9) : cdejerc;
        Integer sub =Integer.parseInt(substring);
        return guayConvenioEjerRepository.findByCdEjerc(sub);
    }

    public Map<String, Object> updateDateCurso(GuayCursoUpdateDate guayCursoUpdateDate) throws SQLException {
        try {

                String sql = "UPDATE GUAY_CURSO  SET IDMODI = ?, FCMODI = ?, FCBAJA = ? ,ACTUAL =? WHERE CDCURSO = ?";
                int update = jdbcTemplate.update(sql, guayCursoUpdateDate.getIdModi(), guayCursoUpdateDate.getfCModi(), guayCursoUpdateDate.getfCbaja(),guayCursoUpdateDate.getActual(), guayCursoUpdateDate.getCdCurso());
                if (update == 1) {
                    return Map.of("message", "success");
                } else {
                    return Map.of("message", "failure");
                }
            } catch (Exception e) {
                e.printStackTrace();
                return Map.of("message", "failure");
            } 
    }

    public Map<String, Object> restoreDateCurso(GuayCursoUpdateDate guayCursoUpdateDate) throws SQLException {
        try {
                String sql = "UPDATE GUAY_CURSO SET IDMODI = ?, FCMODI = ?, FCBAJA = ? WHERE CDCURSO = ?";
                int update = jdbcTemplate.update(sql, guayCursoUpdateDate.getIdModi(), guayCursoUpdateDate.getfCModi(), guayCursoUpdateDate.getfCbaja(), guayCursoUpdateDate.getCdCurso());
                if (update == 1) {
                    return Map.of("message", "success");
                } else {
                    return Map.of("message", "failure");
                }
            } catch (Exception e) {
                e.printStackTrace();
                return Map.of("message", "failure");
            }
    }

    public Map<String, String> deleteCurso(Integer cdcurso) {
        
        try {
            String sql = "DELETE FROM GUAY_CURSO WHERE CDCURSO = ?";
            int delete = jdbcTemplate.update(sql, cdcurso);
            if (delete == 1) {
                return Map.of("message", "success");
            } else {
                return Map.of("message", "failure");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("message", "failure");
        }
      
    }

    public Map<String, Object> modifyCurso(GuayCursoUpdate guayCursoUpdate) throws SQLException {
        try {
                String sql = "UPDATE GUAY_CURSO SET DSCURSO =? ,ACTUAL=? ,IDMODI = ?, FCMODI = ? WHERE CDCURSO = ?";
                int update = jdbcTemplate.update(sql, guayCursoUpdate.getDsCurso(), guayCursoUpdate.getActual(), guayCursoUpdate.getIdModi(),guayCursoUpdate.getfCModi(), guayCursoUpdate.getCdCurso());
                if (update == 1) {
                    return Map.of("message", "success");
                } else {
                    return Map.of("message", "failure");
                }
            } catch (Exception e) {
                e.printStackTrace();
                return Map.of("message", "failure");
            }
    }

    public Map<String, String> insertGuayCurso(GuayCurso guayCurso) {

        try{
            String sql = "INSERT INTO GUAY_CURSO (CDCURSO, DSCURSO, ACTUAL, FCALTA, IDALTA) VALUES (?, ?, ?, ?, ?)";
            int insert= jdbcTemplate.update(sql ,guayCurso.getCdCurso(),guayCurso.getDsCurso(),guayCurso.getActual(),guayCurso.getfCalta(),guayCurso.getIdAlta());
            if (insert == 1) {
                Map<String, String> convenioAyun=insertGuayConvenioAyun(guayCurso);
                return Map.of("message", "success");
            } else {
                return Map.of("message", "failure");
            }
        }catch (Exception e) {
            return Map.of("message", "failure");
        }
    }





    
    @SuppressWarnings("deprecation")
    public Map<String , Object> countConvenioEjer(String dscurso) {
        Map<String , Object> result = new HashMap<>();
        try{
            String substring = dscurso.length() >= 4 ? dscurso.substring(0, 4) : dscurso;
            Integer curso_val=Integer.parseInt(substring); 
            String sql = "select count(0) from guay_convenio_ejer where cdejerc = ?";
            int count= jdbcTemplate.queryForObject(sql, new Object[]{curso_val}, Integer.class);
            
            
            String substring2 = dscurso.length() >=9 ? dscurso.substring(5, 9) : dscurso;
            Integer curso_val2=Integer.parseInt(substring2); 
            String sql2 = "select count(0) from guay_convenio_ejer where cdejerc = ?";
            int count2= jdbcTemplate.queryForObject(sql2, new Object[]{curso_val2}, Integer.class);


            result.put("count", count);
            result.put("count2", count2);
            result.put("status", "success");
        }catch (Exception e) {
            e.printStackTrace();
            result.put("count", 0);
            result.put("count2", 0);
            result.put("status", "failed");

        }
        return result;
    }


    public Map<String, String> insertGuayConvenioAyun(GuayCurso guayCurso) {

        try{
            Map<String , Object> convenioEjer=countConvenioEjer(guayCurso.getDsCurso());
            Integer v_cont=(Integer) convenioEjer.get("count");

            if(v_cont > 0 ){

                GuayConvenioEjer guayConvenioEjer =findByCdEjerc(guayCurso.getDsCurso());
                String sql = "INSERT INTO GUAY_CONVENIO_AYUN (CDAYUDA, CDCURSO, CDMUNI, DSORIGEN, FCALTA, IDALTA) VALUES (?, ?, ?, ?, ?, ?)";
                int insert= jdbcTemplate.update(sql ,guayConvenioEjer.getCdAyuda() , guayCurso.getCdCurso() ,guayConvenioEjer.getCdMuni() ,"GUAY_CONVO2" , guayCurso.getfCalta(),guayCurso.getIdAlta() );
                
                if (insert == 1) {
                    return Map.of("message", "success");
                } else {
                    return Map.of("message", "ok");
                }

            
                
            }else{
                return Map.of("message", "ok");
            }

        }catch (Exception e) {
            e.printStackTrace();
            return Map.of("message", "failure");
        }
    }


    // public Map<String , Object> validar_baja() {
    //     Map<String , Object> result = new HashMap<>();


    //     String sql = "SELECT COUNT(*) FROM GUAY_CURSO WHERE ACTUAL LIKE 'S'";
    //     int wcont= jdbcTemplate.queryForObject(sql, Integer.class);
    //     if(wcont >= 1){

    //         String sql2 = " SELECT COUNT(*) FROM GUAY_CURSO";
    //         int primera_vez= jdbcTemplate.queryForObject(sql2, Integer.class);

    //         if(primera_vez > 1){

    //         }else{
    //             result.put("result", "El curso actual no puede ser dado de baja");
    //         }
    //     }

    //     result.put("count", wcont);
    //     return result;
    // }
}
