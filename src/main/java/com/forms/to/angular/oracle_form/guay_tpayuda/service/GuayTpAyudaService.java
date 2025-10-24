package com.forms.to.angular.oracle_form.guay_tpayuda.service;

import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyuda;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyudaUpdate;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuaySubtipoDate;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuaySubtipoUpdate;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayTpAyudaDate;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;
import com.forms.to.angular.oracle_form.guay_curso.repositories.GuayCursoRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.entities.GuaySubtipo;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayTpDistribucion;
import com.forms.to.angular.oracle_form.guay_tpayuda.repositories.GuayAyudaRepository;
import com.forms.to.angular.oracle_form.guay_tpayuda.repositories.GuayTpDistribucionRepository;
import com.forms.to.angular.oracle_form.guay_manbeco.resositories.GuaySubtipoRepository;

import jakarta.transaction.Transactional;

@Service
public class GuayTpAyudaService {

    private final JdbcTemplate jdbcTemplate;
    private final GuayAyudaRepository guayAyudaRepository;
    private final GuayTpDistribucionRepository guayTpDistribucionRepository;
    private final GuaySubtipoRepository guaySubtipoRepository;
    private final GuayCursoRepository guayCursoRepository;

    @Autowired
    public GuayTpAyudaService(JdbcTemplate jdbcTemplate, GuayAyudaRepository guayAyudaRepository,
            GuayTpDistribucionRepository guayTpDistribucionRepository, GuaySubtipoRepository guaySubtipoRepository ,GuayCursoRepository guayCursoRepository) {
        this.jdbcTemplate = jdbcTemplate;
        this.guayAyudaRepository = guayAyudaRepository;
        this.guayTpDistribucionRepository = guayTpDistribucionRepository;
        this.guaySubtipoRepository=guaySubtipoRepository;
        this.guayCursoRepository=guayCursoRepository;

    }

    public List<GuayAyuda> getAllGuayAyudas() {
        return guayAyudaRepository.findAllAyudas();
    }

    public List<GuayCurso> getAllCursoLov() {
        return guayCursoRepository.findAllActiveCoursesOrderByDescription();
    }

    public GuayTpDistribucion getDistribucionByCdtpdis(String cdtpdis) {
        return guayTpDistribucionRepository.findDstpdisByCdtpdis(cdtpdis);
    }


    public List<GuayTpDistribucion> getAllDistribuciones() {
        return guayTpDistribucionRepository.findAll();
    }

    public List<GuayAyuda> getGuayTpayudasByCdAyuda(String cdAyuda) {
        return guayAyudaRepository.findByCdAyuda(cdAyuda);
    }


    

    public List<GuayCurso> getGuayCursosByCdCurso(Integer cdCurso) {
        return guayCursoRepository.findByCdCurso(cdCurso);
    }

    public Map<String , Object> deleteByCdayuda(String cdayuda) {
        Map<String , Object> result = new HashMap<>();
        try{
            int count=guayAyudaRepository.deleteByCdayuda(cdayuda);
            result.put("count", count);
            result.put("status", "success");
        }catch (Exception e) {
            e.printStackTrace();
            result.put("count", 0);
            result.put("status", "failed");

        }
        return result;
        
    }   

    public Map<String, Object> updateDateTpayuda(GuayTpAyudaDate guayTpAyudaDate) throws SQLException {
        try {
                String sql = "UPDATE GUAY_TPAYUDA SET IDMODI = ?, FCMODI = ?, FCBAJA = ? WHERE CDAYUDA = ?";
                int update = jdbcTemplate.update(sql, guayTpAyudaDate.getIdModi(), guayTpAyudaDate.getFcModi(), guayTpAyudaDate.getFcBaja(), guayTpAyudaDate.getCdAyuda());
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

    public Map<String, Object> restoreDateTpayuda(GuayTpAyudaDate guayTpAyudaDate) throws SQLException {
        try {
                String sql = "UPDATE GUAY_TPAYUDA SET IDMODI = ?, FCMODI = ?, FCBAJA = ? WHERE CDAYUDA = ?";
                int update = jdbcTemplate.update(sql, guayTpAyudaDate.getIdModi(), guayTpAyudaDate.getFcModi(), guayTpAyudaDate.getFcBaja(), guayTpAyudaDate.getCdAyuda());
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
    

    public List<Map<String, Object>> getAllGuayTPAyuda() {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<GuayAyuda> ayuda=guayAyudaRepository.findAllAyudas();
        
        Map<String, Object> map = new HashMap<>();
        for(GuayAyuda guayAyuda : ayuda ){
            try{
                Map<String, Object> map2 = new HashMap<>();
                String cdTpDis = guayAyuda.getCdTpDis();
                GuayTpDistribucion distribucion =guayTpDistribucionRepository.findDstpdisByCdtpdis(cdTpDis);
                map2.put("cdayuda", guayAyuda.getCdAyuda());
                map2.put("dsayuda", guayAyuda.getDsAyuda());
                map2.put("controlFase", guayAyuda.getTiControlFase());
                map2.put("cdcurso", guayAyuda.getCdCurso());
                map2.put("cdtpdistribucion", guayAyuda.getCdTpDis());
                map2.put("dstpdistribucion", distribucion.getDstpdis());
                map2.put("con_solicitud", distribucion.getConsoli());
                map2.put("fcbaja", guayAyuda.getfCbaja());
                map2.put("fCModi", guayAyuda.getfCModi());
                map2.put("idModi", guayAyuda.getIdModi());   

                resultList.add(map2);
        
            }catch (Exception e) {
                
                e.printStackTrace();
                continue;
            }
        }

        return resultList;
    }


    public List<Map<String, Object>> getByGuayTPAyuda(String cdayuda) {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<GuayAyuda> ayuda=guayAyudaRepository.findByCdAyuda(cdayuda);

        for(GuayAyuda guayAyuda : ayuda ){

            String cdTpDis = guayAyuda.getCdTpDis();
            Integer cdCurso = guayAyuda.getCdCurso();
            // List<GuayCurso> curso=guayCursoRepository.findByCdCurso(cdCurso);
            GuayTpDistribucion distribucion =guayTpDistribucionRepository.findDstpdisByCdtpdis(cdTpDis);
            Map<String, Object> map = new HashMap<>();
            map.put("cdayuda", guayAyuda.getCdAyuda());
            map.put("dsayuda", guayAyuda.getDsAyuda());
            map.put("controlFase", guayAyuda.getTiControlFase());
            map.put("cdcurso", guayAyuda.getCdCurso());
            map.put("cdtpdistribucion", guayAyuda.getCdTpDis());
            map.put("dstpdistribucion", distribucion.getDstpdis());
            map.put("con_solicitud", distribucion.getConsoli());
            map.put("fcbaja", guayAyuda.getfCbaja());
            map.put("fCModi", guayAyuda.getfCModi());
            map.put("idModi", guayAyuda.getIdModi());   

            resultList.add(map);
        
        }

        return resultList;
    }

    public Map<String, Object> updateTpayuda(GuayAyuda guayAyuda) throws SQLException {
        try {
                String sql = "UPDATE GUAY_TPAYUDA SET DSAYUDA =? ,TICONTROL_FASE=? ,CDTPDIS=?, CDCURSO=?, IDMODI = ?, FCMODI = ? , ITCONSULTA_WEB =? ,ITDESGLOSEINF =? WHERE CDAYUDA = ?";
                int update = jdbcTemplate.update(sql,guayAyuda.getDsAyuda() , guayAyuda.getTiControlFase() , guayAyuda.getCdTpDis(), guayAyuda.getCdCurso(), guayAyuda.getIdModi(), guayAyuda.getfCModi(),guayAyuda.getiTConsultaWeb() ,guayAyuda.getiTDesgloseInf(), guayAyuda.getCdAyuda());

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

    @SuppressWarnings("deprecation")
    public Map<String , Object> countCodigoAyuda(String cdayuda) {
        Map<String , Object> result = new HashMap<>();
        try{
            String sql = "SELECT COUNT(*) FROM GUAY_TPAYUDA WHERE CDAYUDA = ?";
            int count= jdbcTemplate.queryForObject(sql, new Object[]{cdayuda}, Integer.class);
            result.put("count", count);
            result.put("status", "success");
        }catch (Exception e) {
            e.printStackTrace();
            result.put("count", 0);
            result.put("status", "failed");

        }
        return result;
    }

    public Map<String, String> insertGuayTpAyuda(GuayAyuda GuayAyuda) {
        try{
            String sql = "INSERT INTO GUAY_TPAYUDA (CDAYUDA, TICONTROL_FASE, CDCURSO, CDTPDIS, DSAYUDA, FCALTA, IDALTA, ITCONSULTA_WEB , ITDESGLOSEINF) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
            int insert= jdbcTemplate.update(sql,GuayAyuda.getCdAyuda() , GuayAyuda.getTiControlFase(),GuayAyuda.getCdCurso(),GuayAyuda.getCdTpDis(),GuayAyuda.getDsAyuda(),GuayAyuda.getfCalta(),GuayAyuda.getIdAlta(),GuayAyuda.getiTConsultaWeb(),GuayAyuda.getiTDesgloseInf());
            
            System.out.println("***************************");
            System.out.println(insert);
            System.out.println("***************************");
            if (insert == 1) {
                return Map.of("message", "success");
            } else {
                return Map.of("message", "failure");
            }
        }catch (Exception e) {
            e.printStackTrace();
            return Map.of("message", "failure");
        }
    }


    public List<GuayAyuda> searchByAyuda(String cdayuda, String dsayuda) {
        return guayAyudaRepository.findByCdayudaAndDsayuda(cdayuda, dsayuda);
    }



    public List<Map<String, Object>> filterByGuayTPAyuda(String cdayuda , String dsayuda) {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<GuayAyuda> ayuda=guayAyudaRepository.findByCdayudaAndDsayuda(cdayuda, dsayuda);

        for(GuayAyuda guayAyuda : ayuda ){

            String cdTpDis = guayAyuda.getCdTpDis();
            Integer cdCurso = guayAyuda.getCdCurso();
            // List<GuayCurso> curso=guayCursoRepository.findByCdCurso(cdCurso);
            GuayTpDistribucion distribucion =guayTpDistribucionRepository.findDstpdisByCdtpdis(cdTpDis);
            Map<String, Object> map = new HashMap<>();
            map.put("cdayuda", guayAyuda.getCdAyuda());
            map.put("dsayuda", guayAyuda.getDsAyuda());
            map.put("controlFase", guayAyuda.getTiControlFase());
            map.put("cdcurso", guayAyuda.getCdCurso());
            map.put("cdtpdistribucion", guayAyuda.getCdTpDis());
            map.put("dstpdistribucion", distribucion.getDstpdis());
            map.put("con_solicitud", distribucion.getConsoli());
            map.put("fcbaja", guayAyuda.getfCbaja());
            map.put("fCModi", guayAyuda.getfCModi());
            map.put("idModi", guayAyuda.getIdModi());   


            resultList.add(map);
        
        }

        return resultList;
    }

    // **********************************************************************************************
    // **********************************************************************************************
    // **********************************************************************************************
    
    
    public List<GuaySubtipo> getAllSubtipo() {
        return guaySubtipoRepository.findAllOrderedByCdSubtipo();
    }


    @SuppressWarnings("deprecation")
    public Map<String , Object> countSubtipo(String codigo, String codTpayuda) {
        Map<String , Object> result = new HashMap<>();
        
        try{
            String sql = "SELECT COUNT(*) FROM GUAY_SUBTIPO WHERE CDSUBTIPO LIKE ? AND CDAYUDA = ?";
            int count= jdbcTemplate.queryForObject(sql, new Object[]{codigo, codTpayuda}, Integer.class);
            result.put("count", count);
            result.put("status", "success");
        }catch (Exception e) {
            e.printStackTrace();
            result.put("count", 0);
            result.put("status", "failed");

        }
        return result;
    }


    public Map<String, String> insertGuaySubtipo(GuaySubtipo guaySubtipo) {
        try{
            String sql = "INSERT INTO GUAY_SUBTIPO (CDAYUDA ,CDSUBTIPO, DSSUBTIPO,FCALTA,IDALTA,ITEXENCION ) VALUES (?, ?, ?, ?, ?, ?)";
            int insert= jdbcTemplate.update(sql,guaySubtipo.getCdAyuda(), guaySubtipo.getCdSubtipo(), guaySubtipo.getDsSubtipo(),guaySubtipo.getFcAlta() , guaySubtipo.getIdAlta() , "S");
            if (insert == 1) {
                return Map.of("message", "success");
            } else {
                return Map.of("message", "failure");
            }
        }catch (Exception e) {
            e.printStackTrace();
            return Map.of("message", "failure");
        }
    }

    @Transactional
    public Map<String , Object> deleteByCdsubtipo(String cdsubtipo) {
        Map<String , Object> result = new HashMap<>();
        
        try{
            int count= guaySubtipoRepository.deleteByCdsubtipo(cdsubtipo);
            result.put("count", count);
            result.put("status", "success");
        }catch (Exception e) {
            e.printStackTrace();
            result.put("count", 0);
            result.put("status", "failed");

        }
        return result;
    }

    public Map<String, Object> updateDateSubtipo(GuaySubtipoDate guaySubtipo) throws SQLException {
        try {
                String sql = "UPDATE GUAY_SUBTIPO SET IDMODI = ?, FCMODI = ?, FCBAJA = ? WHERE CDSUBTIPO = ?";
                int update = jdbcTemplate.update(sql, guaySubtipo.getIdModi(), guaySubtipo.getFcModi(), guaySubtipo.getFcBaja(), guaySubtipo.getCdSubtipo());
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

    public Map<String, Object> restoreDateSubtipo(GuaySubtipoDate guaySubtipo) throws SQLException {
        try {
                String sql = "UPDATE GUAY_SUBTIPO SET IDMODI = ?, FCMODI = ?, FCBAJA = ? WHERE CDSUBTIPO = ?";
                int update = jdbcTemplate.update(sql, guaySubtipo.getIdModi(), guaySubtipo.getFcModi(), guaySubtipo.getFcBaja(), guaySubtipo.getCdSubtipo());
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


    public Map<String, Object> updateSubtipo(GuaySubtipoUpdate guaySubtipo) throws SQLException {
        try {
                String sql = "UPDATE GUAY_SUBTIPO SET DSSUBTIPO = ? ,IDMODI = ?, FCMODI = ? WHERE CDSUBTIPO = ? AND CDAYUDA=?";
                int update = jdbcTemplate.update(sql, guaySubtipo.getDsSubtipo() , guaySubtipo.getIdModi() ,guaySubtipo.getFcModi(), guaySubtipo.getCdSubtipo() , guaySubtipo.getCdAyuda() );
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

    public List<GuaySubtipo> getGuaySubtiposByCdAyuda(String cdAyuda) {
        return guaySubtipoRepository.findByCdAyuda(cdAyuda);
    }


    public List<GuaySubtipo> getGuaySubtiposByCdSubtipo(String cdsubtipo) {
        return guaySubtipoRepository.findByCdsubtipo(cdsubtipo);
    }
}
