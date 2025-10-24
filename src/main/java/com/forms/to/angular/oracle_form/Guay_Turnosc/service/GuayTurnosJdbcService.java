package com.forms.to.angular.oracle_form.Guay_Turnosc.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.forms.to.angular.oracle_form.Guay_Turnosc.entities.GuayTurnos;
import com.forms.to.angular.oracle_form.Guay_Turnosc.repositories.GuayTurnoRepository;
import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyuda;
import com.forms.to.angular.oracle_form.guay_tpayuda.repositories.GuayAyudaRepository;

@Service
public class GuayTurnosJdbcService {
    private final JdbcTemplate jdbcTemplate;
    private final GuayTurnoRepository guayTurnoRepository;
    private final GuayAyudaRepository guayAyudaRepository;

    @Autowired
    public GuayTurnosJdbcService(JdbcTemplate jdbcTemplate, GuayTurnoRepository guayTurnoRepository, GuayAyudaRepository guayAyudaRepository) {
        this.jdbcTemplate = jdbcTemplate;
        this.guayTurnoRepository = guayTurnoRepository;
        this.guayAyudaRepository = guayAyudaRepository;
    }

    

    public List<GuayAyuda> getLovCdAyuda() {
        return guayAyudaRepository.findByLovCdAyuda();
    }

    public List<GuayTurnos> getLovCdturnos() {
        return guayTurnoRepository.findAllTurnos();
    }


    public List<GuayTurnos> getGuayTurnoByCdTurnoAndCdAyuda(String cdTurno, String cdAyuda) {
        return guayTurnoRepository.findByCdTurnoAndCdAyuda(cdTurno, cdAyuda);
    }

    public List<GuayTurnos> findturnos(String cdTurno) {
        return guayTurnoRepository.findByCdTurno(cdTurno);
    }

    @SuppressWarnings("deprecation")
    public Map<String, Object> getCountByCdturno(String cdturno) {
        Map<String, Object> result = new HashMap<>();
        try {
            String sql = "SELECT COUNT(*) FROM GUAY_TURNOS WHERE CDTURNO = ?";
            long count = jdbcTemplate.queryForObject(sql, new Object[]{cdturno}, Long.class);
            
            result.put("count", count);
            result.put("status", "success");
        } catch (Exception e) {
            result.put("status", "error");
            result.put("message", "An error occurred while fetching the count: " + e.getMessage());
        }
        
        // Return the result map
        return result;
    }
    @SuppressWarnings("deprecation")
    public List<GuayTurnos> getDescripcionByCdturno(String cdturno) {
        
        try {
            String countSql = "SELECT NVL(COUNT(*), 0) FROM GUAY_TURNOS WHERE CDTURNO = ?";
            long count = jdbcTemplate.queryForObject(countSql, new Object[]{cdturno}, Long.class);
            
            if (count >= 1) {
               
                return guayTurnoRepository.findByCdTurno(cdturno); // Directly get the list of turnos
            } else {
                return null;
            }
        } catch (Exception e) {

            return null;            
        }
    }


       
    @SuppressWarnings("deprecation")
    public List<GuayTurnos> getDescripcionByCdayuda(String cdayuda) {    

        try {
            String countSql = "SELECT NVL(COUNT(*), 0) FROM GUAY_TURNOS WHERE CDAYUDA = ?";
            long count = jdbcTemplate.queryForObject(countSql, new Object[]{cdayuda}, Long.class);
            
            if (count >= 1) {
                return guayTurnoRepository.findByCdAyuda(cdayuda);
            } else {
                return null ; 
            }
        } catch (Exception e) {

            return null ;
        
    }
}

    public List<Map<String, Object>> getAllGuayTurnos() {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<GuayTurnos> turnos = guayTurnoRepository.findAllGuayTurnos();
        Map<String, Object> map = new HashMap<>();
        for(GuayTurnos guayTurnos : turnos){
            try{
                    Map<String, Object> map2 = new HashMap<>();
                    String cdturnoAsoc = guayTurnos.getCdTurnoAsoc();
                    String cdAyuda = guayTurnos.getCdAyuda();
                    GuayTurnos TurnosTable = guayTurnoRepository.findByCdTurnoAsoc(cdturnoAsoc);
                    GuayAyuda TpayudaTable = guayAyudaRepository.findByAyuda(cdAyuda);
                    map2.put("cdturno", guayTurnos.getCdTurno());
                    map2.put("cdayuda", guayTurnos.getCdAyuda());
                    map2.put("cdturnoAsoc", guayTurnos.getCdTurnoAsoc());
                    map2.put("designation", guayTurnos.getDsTurno());
                    map2.put("fcalta", guayTurnos.getfCalta());
                    map2.put("fcbaja", guayTurnos.getfCbaja());
                    map2.put("fmodi", guayTurnos.getfCModi());
                    map2.put("iconultaWeb", guayTurnos.getiConsultaWeb());
                    map2.put("idalta", guayTurnos.getIdAlta());
                    map2.put("idmodi", guayTurnos.getIdModi());   
                    map2.put("dsayuda", TpayudaTable.getDsAyuda());   
                    map2.put("dsturnos", TurnosTable.getDsTurno());   
    

                    resultList.add(map2);
                
        
                }catch (Exception e) {
                    e.printStackTrace();
                    continue;
                }
            }
            return resultList;      

}   
public List<Map<String, Object>> getGuayTurnosByCdturno(String cdturno , String cdayuda) {
    List<Map<String, Object>> resultList = new ArrayList<>();
    
    // Fetch the GuayTurnos by cdturno
    List<GuayTurnos> turnos = guayTurnoRepository.findByCdTurnoAndCdAyuda(cdturno , cdayuda);
    
    for (GuayTurnos guayTurnos : turnos) {
        try {
            Map<String, Object> map2 = new HashMap<>();
            String cdturnoAsoc = guayTurnos.getCdTurnoAsoc();
            String cdAyuda = guayTurnos.getCdAyuda();
            
            // Fetch related entities based on cdturnoAsoc and cdayuda
            GuayTurnos TurnosTable = guayTurnoRepository.findByCdTurnoAsoc(cdturnoAsoc);
            GuayAyuda TpayudaTable = guayAyudaRepository.findByAyuda(cdAyuda);
            
            // Populate the map with GuayTurnos and related data
            map2.put("cdturno", guayTurnos.getCdTurno());
            map2.put("cdayuda", guayTurnos.getCdAyuda());
            map2.put("cdturnoAsoc", guayTurnos.getCdTurnoAsoc());
            map2.put("description", guayTurnos.getDsTurno());
            map2.put("fcalta", guayTurnos.getfCalta());
            map2.put("fcbaja", guayTurnos.getfCbaja());
            map2.put("fmodi", guayTurnos.getfCModi());
            map2.put("iconultaWeb", guayTurnos.getiConsultaWeb());
            map2.put("idalta", guayTurnos.getIdAlta());
            map2.put("idmodi", guayTurnos.getIdModi());
            map2.put("dsayuda", TpayudaTable.getDsAyuda());
            map2.put("dsturnoses", TurnosTable.getDsTurno());
            
            // Add the map to the result list
            resultList.add(map2);

        } catch (Exception e) {
            e.printStackTrace();
            continue; // Skip any iteration that fails
        }
    }
    
    return resultList;
}



public Map<String, String> insertGuayTurno(GuayTurnos guayTurnos) {
    try {
        // Corrected SQL query without trailing comma
        String sql = "INSERT INTO guay_turnos (cdturno, cdayuda, cdturno_asoc, dsturno, fcalta, iconsulta_web, idalta) " +
                     "VALUES (?, ?, ?, ?, ?, ?, ?)";
        
        // Execute the update and capture the result (number of rows affected)
        int insert = jdbcTemplate.update(sql, 
                                        guayTurnos.getCdTurno(),         // 1. cdturno
                                        guayTurnos.getCdAyuda(),         // 2. cdayuda
                                        guayTurnos.getCdTurnoAsoc(),     // 3. cdturno_asoc
                                        guayTurnos.getDsTurno(),         // 4. dsturno
                                        guayTurnos.getfCalta(),          // 5. fcalta
                                        guayTurnos.getiConsultaWeb(),     // 6. iconsulta_web
                                        guayTurnos.getIdAlta());         // 7. idalta

        // Return success if one row is inserted, otherwise failure
        if (insert == 1) {
            return Map.of("message", "Insert success");
        } else {
            return Map.of("message", "failure");
        }
    } catch (Exception e) {
        // If an error occurs, print the stack trace and return failure
        e.printStackTrace();
        return Map.of("message", "failure");
    }
}

public Map<String, Object> updateGuayTurno(GuayTurnos guayTurnos) {
    try {
        String sql = "UPDATE guay_turnos SET dsturno = ? , cdayuda = ? , idmodi = ?, fcmodi = ? WHERE cdturno = ?";
        int update = jdbcTemplate.update(sql, 
            guayTurnos.getDsTurno(), 
            guayTurnos.getCdAyuda(), 
            guayTurnos.getIdModi(), 
            guayTurnos.getfCModi(), 
            guayTurnos.getCdTurno());
        
        if (update == 1) {
            return Map.of("message", "update success");
        } else {
            return Map.of("message", "failure");
        }
    } catch (Exception e) {
        e.printStackTrace();
        return Map.of("message", "failure");
    }
}
public Map<String, Object> restoreDateTurno(GuayTurnos guayTurnos) {
    try {
            String sql = "UPDATE guay_turnos SET IDMODI = ?, FCMODI = ?, FCBAJA = ? WHERE cdturno = ?";
            int update = jdbcTemplate.update(sql, guayTurnos.getIdModi(), guayTurnos.getfCModi(), guayTurnos.getfCbaja(), guayTurnos.getCdTurno());
            if (update == 1) {
                return Map.of("message", "update Date success");
            } else {
                return Map.of("message", "failure");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("message", "failure");
        } 
}
public Map<String, Object> updateDateTurno(GuayTurnos guayTurnos) {
    try {


            System.out.println("***********************************");
            System.out.println(guayTurnos.getIdModi());
            System.out.println(guayTurnos.getfCModi());
            System.out.println(guayTurnos.getfCbaja());
            System.out.println(guayTurnos.getCdTurno());
            System.out.println("***********************************");
            String sql = "UPDATE guay_turnos SET IDMODI = ?, FCMODI = ?, FCBAJA = ? WHERE cdturno = ?";
            int update = jdbcTemplate.update(sql, guayTurnos.getIdModi(), guayTurnos.getfCModi(), guayTurnos.getfCbaja(), guayTurnos.getCdTurno());
            if (update == 1) {
                return Map.of("message", "update Date success");
            } else {
                return Map.of("message", "failure");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("message", "failure");
        } 
}
    public Map<String, Object> deleteByCdturno(String cdturno) {
        try {
            String sql = "DELETE FROM guay_turnos WHERE cdturno = ?";
            int delete = jdbcTemplate.update(sql, cdturno);
            if (delete == 1) {
                return Map.of("message", "success");
            } else {
                return Map.of("message", "failure");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return Map.of("message", "error");
        }
    }


}
