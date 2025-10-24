package com.forms.to.angular.oracle_form.guay_lespca_fp.service;

import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.forms.to.angular.oracle_form.guay_tpayuda.entities.GuayAyuda;
import com.forms.to.angular.oracle_form.Guay_Turnosc.entities.GuayTurnos;
import com.forms.to.angular.oracle_form.Guay_Turnosc.repositories.GuayTurnoRepository;
import com.forms.to.angular.oracle_form.guay_acf.entities.GuayResTurno;
import com.forms.to.angular.oracle_form.guay_acf.repositories.GuayResTurnoRepository;
import com.forms.to.angular.oracle_form.guay_curso.entities.GuayCurso;
import com.forms.to.angular.oracle_form.guay_curso.repositories.GuayCursoRepository;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.GuayDistCheque;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.GuayHFamilia;
import com.forms.to.angular.oracle_form.guay_lespca_fp.entities.GuayTRentaTemp;
import com.forms.to.angular.oracle_form.guay_lespca_fp.repositories.GuayDistChequeRepository;
import com.forms.to.angular.oracle_form.guay_lespca_fp.repositories.GuayTRentaTempRepository;
import com.forms.to.angular.oracle_form.guay_tpayuda.repositories.GuayAyudaRepository;


@Service
public class GuayLespcaService {

    private JdbcTemplate jdbcTemplate;
    private final GuayCursoRepository guayCursoRepository;
    private final GuayTurnoRepository guayTurnosRepository;
    private final GuayTRentaTempRepository guayTRentaTempRepository;
    private final GuayResTurnoRepository guayResTurnoRepository;
    private final GuayDistChequeRepository guayDistChequeRepository;

    
    @Autowired
    public GuayLespcaService(JdbcTemplate jdbcTemplate ,GuayCursoRepository guayCursoRepository ,GuayTurnoRepository guayTurnosRepository ,GuayTRentaTempRepository guayTRentaTempRepository,GuayResTurnoRepository guayResTurnoRepository,GuayDistChequeRepository guayDistChequeRepository){
        this.jdbcTemplate=jdbcTemplate;
        this.guayCursoRepository=guayCursoRepository;
        this.guayTurnosRepository=guayTurnosRepository;
        this.guayTRentaTempRepository=guayTRentaTempRepository;
        this.guayResTurnoRepository=guayResTurnoRepository;
        this.guayDistChequeRepository=guayDistChequeRepository;
    }

    public List<GuayCurso> getAllCurso() {
        return guayCursoRepository.findAllActiveCoursesOrderByDescription();
    }


    public List<GuayTurnos> getAllTurno(String cdAyuda) {
        return guayTurnosRepository.findByCdAyudaAndActiveTurnosOrderByCdTurno(cdAyuda);
    }

    public List<GuayResTurno> getCdtpres(String cdayuda, String cdcurso, String cdturno) {
        try{
            return guayResTurnoRepository.findCdtpresByFilters(cdayuda, cdcurso, cdturno);
        }catch (Exception e) {
            e.printStackTrace();
            GuayResTurno defaultTurno = new GuayResTurno();
            defaultTurno.setCdTPres("P");
    
            // Return the default object as a singleton list
            return List.of(defaultTurno);

        }
        
    }

    public List<GuayDistCheque> getDistinctRentaValues(String cdAyuda, Integer cdCurso) {
        return guayDistChequeRepository.findDistinctRentaDesdeAndRentaHasta(cdAyuda, cdCurso);
    }

    public Map<String , Object> getCountByCriteria(Long nmproceso, Integer cdCurso, String cdAyuda, String cdTurno,Double cdDesde, Double cdHasta, String itDesglose, String nmcurso_muestra ,String nmCursdo) {
        Map<String , Object> result = new HashMap<>();
        try{
            if(nmcurso_muestra == ""){
                nmcurso_muestra="N";
            }else{
                nmcurso_muestra=nmcurso_muestra;
            }
            int count= guayTRentaTempRepository.countByCriteria(nmproceso, cdCurso, cdAyuda, cdTurno, cdDesde, cdHasta, itDesglose, nmcurso_muestra,nmCursdo);
            result.put("count", count);
            result.put("status", "success");
            
        }catch (Exception e) {
            // Handle other unexpected exceptions
            e.printStackTrace();
            result.put("count", 0);
            result.put("status", "failed");

        }
        return result;
    }
    
    @SuppressWarnings("deprecation")
    public Map<String, Long> nmProceso() {
        String sql = "select NVL(to_number(max(nmproceso)),0)+ 1 from guay_t_renta_temp";
        Map<String, Long> result = new HashMap<>();
        try {
           
            Long value = jdbcTemplate.queryForObject(sql, Long.class);
            result.put("count", value);
            return result;
        } catch (Exception ex) {
           
            System.err.println("Error fetching next NMLINEA: " + ex.getMessage());
            return result; 
        }
    }


    @SuppressWarnings("deprecation")
    public Map<String, Long> getacceptar(long nmProceso) {
        String sql = "SELECT NVL(MAX(NMLINEA), 0)+1 FROM GUAY_T_RENTA_TEMP WHERE TO_NUMBER(NMPROCESO) = TO_NUMBER(?)";
        Map<String, Long> result = new HashMap<>();
        try {
           
            long value= jdbcTemplate.queryForObject(sql, new Object[]{nmProceso}, Long.class);
            result.put("count", value);
            return result;
        } catch (Exception ex) {
           
            System.err.println("Error fetching next NMLINEA: " + ex.getMessage());
            return result; 
        }
    }





    public Map<String, Object> insertGuayTRentaTemp(String resolucion ,String dsresultado ,String itdesglose,Long nmproceso, Integer nmlinea, String cdayuda, Integer cdcurso, String cdturno, Double desde, Double hasta, String itambas) {
        Map<String , Object> result = new HashMap<>();
         try{
            // int count=guayTRentaTempRepository.insertGuayTRentaTemp(nmproceso, nmlinea, cdayuda, cdcurso, cdturno,  desde, hasta, numsol, cdtpresult, cdtpres, nmcurso, itambas);
            Map<String, Object> first=func_calc_numsol( itambas,  resolucion , dsresultado ,  cdayuda ,  cdcurso , cdturno,  desde ,  hasta , itdesglose,2);
            String sql1 = "INSERT INTO guay_t_renta_temp (nmproceso, nmlinea, cdayuda, cdcurso, cdturno, desde, hasta, numsol, cdtpresult, cdtpres, nmcurso, itambas) VALUES (?, ?, ?, ?, ?, ?, ?,?,?, ?, ?, ?)";
            Integer v_numsol=(Integer) first.get("count");
            int count1 = jdbcTemplate.update(sql1,nmproceso, nmlinea+1, cdayuda, cdcurso, cdturno,  desde, hasta, v_numsol,dsresultado, resolucion, 2, itambas);
            

            // Map<String, Object> second=func_calc_numsol( itambas,  resolucion , dsresultado ,  cdayuda ,  cdcurso , cdturno,  desde ,  hasta , itdesglose,null);
            // String sql2 = "INSERT INTO guay_t_renta_temp (nmproceso, nmlinea, cdayuda, cdcurso, cdturno, desde, hasta, numsol, cdtpresult, cdtpres, nmcurso, itambas) VALUES (?, ?, ?, ?, ?, ?, ?,?,?, ?, ?, ?)";
            // Integer s_numsol=(Integer) second.get("count");
            // int count2 = jdbcTemplate.update(sql2,nmproceso, nmlinea+2, cdayuda, cdcurso, cdturno,  desde, hasta, s_numsol, cdtpresult, cdtpres, 1, itambas);
            


            result.put("count", count1);
            result.put("status", "success");
        
        }catch (Exception e) {
            // Handle other unexpected exceptions
            e.printStackTrace();
            result.put("count", 0);
            result.put("status", "failed");

        }
        return result;
    }


    public Map<String, Object> updateDesdeGuayTRentaTemp(Long nmProceso, String cdAyuda, Integer cdCurso, Double vMinimo, Double rentaMin) {
        try {

            System.out.println("Okay");
            String sql = "UPDATE GUAY_T_RENTA_TEMP SET DESDE = ? WHERE NMPROCESO = ? AND DESDE = ? AND CDAYUDA = ? AND CDCURSO = ? ";
            int update= jdbcTemplate.update(sql, rentaMin, nmProceso, vMinimo, cdAyuda, cdCurso);
            System.out.println("update "+update);
            if (update == 1) {
                return Map.of("message", "success");
            } else {
                return Map.of("message", "failure" , "update", update);
            }
    } catch (Exception e) {
        e.printStackTrace();
        return Map.of("message", "failure");
    }

    }

    // public List<GuayTRentaTemp> getMinDesdeAndMaxHasta(Long nmProceso, String cdAyuda, Integer cdCurso){
    //     return guayTRentaTempRepository.findMinDesdeAndMaxHasta(nmProceso,  cdAyuda, cdCurso);
    // }

    @SuppressWarnings("deprecation")
    public Map<String, Object> countByAyuda(String cdAyuda) {
        Map<String, Object> result = new HashMap<>();
        String sql = "SELECT COUNT(0) AS total_count FROM GUAY_T_RENTA_TEMP WHERE cdayuda = ? AND CDTPRES IS NOT NULL";
        int count = jdbcTemplate.queryForObject(sql, new Object[]{cdAyuda}, Integer.class);
        result.put("count", count);
        result.put("status", "success");

        return result;

    }

    public Map<String, Object> getAyuda(Boolean bool , String cdAyuda){

        Map<String, Object> ayudaMap = new HashMap<>();

        if(bool == true){

            try{
            String sql1 = """
                	select distinct A.cdayuda, A.dsayuda
			        FROM guay_tpayuda A
			        WHERE A.cdayuda=?
                """;

            String sql2 = """
                select C.CDTURNO, D.DSTURNO, C.CDTPRESULT, C.NMPROCESO, C.CDCURSO,B.DSCURSO,  C.CDTPRES, decode(C.NMCURSO,null,'N','S'), C.ITAMBAS 
	 			FROM guay_curso B, guay_t_renta_temp C, GUAY_TURNOS D
	 		    where C.CDTURNO=D.CDTURNO AND B.CDCURSO = C.CDCURSO  AND C.NMPROCESO = (select NVL(to_number(max(nmproceso)),0) from guay_t_renta_temp  WHERE CDAYUDA = ?) 
	 			 AND C.NMLINEA= 1
				 AND C.CDAYUDA = ?	 
                """;

                List<Map<String, Object>> cdcursoResult = jdbcTemplate.queryForList(sql2, cdAyuda);
                List<Map<String, Object>> ayudaResult = jdbcTemplate.queryForList(sql1, cdAyuda);
                ayudaMap.put("cdcurso", cdcursoResult);
                ayudaMap.put("ayuda", ayudaResult);

            }catch (Exception e) {
                e.printStackTrace();
                ayudaMap.put("cdcurso", null);
                ayudaMap.put("ayuda", null);
                
            }

        }else{

            try{
                String sql1 = """
                    select a.cdcurso ,b.dscurso,a.cdayuda,a.dsayuda
                    from guay_tpayuda a,  guay_curso b
                    where a.cdayuda=? AND a.cdcurso=b.cdcurso
                """;

                String sql2 = """
                    select distinct A.cdayuda, A.dsayuda
                    FROM guay_tpayuda A
                    WHERE A.cdayuda= ?
                    """;


                List<Map<String, Object>> cdcursoResult = jdbcTemplate.queryForList(sql1, cdAyuda);
                List<Map<String, Object>> ayudaResult = jdbcTemplate.queryForList(sql2, cdAyuda);

                ayudaMap.put("cdcurso", cdcursoResult);
                ayudaMap.put("ayuda", ayudaResult);

                
            }catch (Exception e) {
                e.printStackTrace();
                try{
                    String sql1 = """
                    select distinct A.DSCURSO,A.CDCURSO 
                    FROM GUAY_CURSO A
                    WHERE FCBAJA IS NULL  
                        AND ACTUAL='S' 
                        AND A.CDCURSO IN  (SELECT CDCURSO 
                        FROM GUAY_CONVOCATORIA 
                        WHERE CDAYUDA = ?)
                    """; 
                    List<Map<String, Object>> cdcursoResult = jdbcTemplate.queryForList(sql1, cdAyuda);
                    ayudaMap.put("cdcurso", cdcursoResult);
                    ayudaMap.put("ayuda", null);
                }catch (Exception ee) {
                    ayudaMap.put("cdcurso", null);
                    ayudaMap.put("ayuda", null);
                }

               
            }
        }

        return ayudaMap;
    }

    
    @SuppressWarnings("deprecation")
    public GuayTRentaTemp getfindMinDesde(Long nmProceso, String cdAyuda, Integer cdCurso){
        String sql = "SELECT MIN(r.DESDE) AS Desde, MAX(r.HASTA) AS Hasta " +
                 "FROM GUAY_T_RENTA_TEMP r " +
                 "WHERE r.NMPROCESO = ? AND r.CDAYUDA = ? AND r.CDCURSO = ? " +
                 "AND r.DESDE = (SELECT MIN(sub.DESDE) " +
                 "FROM GUAY_T_RENTA_TEMP sub " +
                 "WHERE sub.NMPROCESO = ? AND sub.CDAYUDA = ? AND sub.CDCURSO = ?)";

        try {
            return jdbcTemplate.queryForObject(sql, 
                new Object[] {nmProceso, cdAyuda, cdCurso, nmProceso, cdAyuda, cdCurso}, 
                (ResultSet rs, int rowNum) -> {
                    GuayTRentaTemp result = new GuayTRentaTemp();
                    result.setDesde(rs.getDouble("Desde")); 
                    result.setHasta(rs.getDouble("Hasta"));
                    return result;
                });
        } catch (EmptyResultDataAccessException e) {
            System.err.println("No data found for given parameters");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null; 
        }

    }   


    @SuppressWarnings("deprecation")
    public GuayTRentaTemp getfindMaxHasta(Long nmProceso, String cdAyuda, Integer cdCurso){
        String sql = "SELECT MIN(r.DESDE) AS Desde, MAX(r.HASTA) AS Hasta " +
                 "FROM GUAY_T_RENTA_TEMP r " +
                 "WHERE r.NMPROCESO = ? AND r.CDAYUDA = ? AND r.CDCURSO = ? " +
                 "AND r.HASTA = (SELECT MIN(sub.hasta) " +
                 "FROM GUAY_T_RENTA_TEMP sub " +
                 "WHERE sub.NMPROCESO = ? AND sub.CDAYUDA = ? AND sub.CDCURSO = ?)";

        try {
            return jdbcTemplate.queryForObject(sql, 
                new Object[] {nmProceso, cdAyuda, cdCurso, nmProceso, cdAyuda, cdCurso}, 
                (ResultSet rs, int rowNum) -> {
                    GuayTRentaTemp result = new GuayTRentaTemp();
                    result.setDesde(rs.getDouble("Desde")); 
                    result.setHasta(rs.getDouble("Hasta"));
                    return result;
                });
        } catch (EmptyResultDataAccessException e) {
            System.err.println("No data found for given parameters");
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null; 
        }

    }   


    @SuppressWarnings("deprecation")
    public Map<String, Object> findMinDesdeRenta(String itambas, String resolucion ,String dsresultado ,Long nmProceso, String cdAyuda , Integer cdCurso ,String cdTurno ){
        Map<String, Object> result = new HashMap<>();

        try{
            
            // GuayTRentaTemp result =getfindMinDesde(nmProceso, cdAyuda, cdCurso);
            // Double v_minimo=result.getDesde();
            // Double tramo_min=result.getHasta();
            
            GuayTRentaTemp temp=getfindMinDesde( nmProceso,  cdAyuda,  cdCurso);
            Double v_minimo =temp.getDesde();
            Double tramo_min =temp.getHasta();
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>");
            System.out.println(temp);
            System.out.println(temp.getDesde());
            System.out.println(temp.getHasta());
            System.out.println(">>>>>>>>>>>>>>>>>>>>>>>>>>");

            String sql;
            

            if(itambas.equals("S")){
                    if(resolucion.equals("P")){
                        
                            if(dsresultado.equals("X")){
                                
                                sql = "select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+ cdCurso +" and s.cdtpresult in ('A','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;
                            
                            }else{
                            
                                sql = "select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+ cdCurso +" and s.cdtpresult = '"+ dsresultado +"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;
                            
                            }
                    }else if(resolucion.equals("D")){

                            if(dsresultado.equals("X")){

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso =  "+ cdCurso +" and s.cdtpresult in ('B','N','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }else if(dsresultado.equals("T")){

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+ cdCurso +"and s.cdtpresult in ('B','N') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }else{

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+ cdCurso +" and s.cdtpresult = '"+ dsresultado +"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }
                    }else{

                            if(dsresultado.equals("X")){

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+ cdCurso +"  and s.cdtpresult in ('B','N','E','R','A') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }else if(dsresultado.equals("T")){

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%'  and s.cdcurso = "+ cdCurso +" and s.cdtpresult in ('B','N') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }else{

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+ cdCurso +" and s.cdtpresult = '"+ dsresultado +"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso  and f.renta between "+ v_minimo +" and "+tramo_min;       

                            }
                    }
            }else {
                    if(resolucion.equals("P")){
                            if(dsresultado.equals("X")){
                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"'  and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('A','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;
                            
                            }else{

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult = '"+ dsresultado +"'  and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;
                            
                            }

                    }else if(resolucion.equals("D") ){

                            if(dsresultado.equals("X")){

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }else if(dsresultado.equals("T")){

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }else{

                                sql ="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult = '"+ dsresultado +"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }
                    }else{

                            if(dsresultado.equals("X")){

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N','E','R','A') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }else if(dsresultado.equals("T")){

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;

                            }else{

                                sql="select min(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult = '"+ dsresultado +"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+ v_minimo +" and "+tramo_min;
                            
                            }
                    }

            }
           

            GuayHFamilia familia= jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                GuayHFamilia guayHFamilia = new GuayHFamilia();
                guayHFamilia.setRenta(rs.getDouble("RENTA"));
                return guayHFamilia;
            });

            Double rentaMin=familia.getRenta();

            if(rentaMin !=null){
                System.out.println("yes");

                String update_sql = "UPDATE GUAY_T_RENTA_TEMP SET DESDE = ? WHERE NMPROCESO = ? AND DESDE = ? AND CDAYUDA = ? AND CDCURSO = ? ";
                System.out.println("*******************************");
                System.out.println("rentaMin "+rentaMin);
                System.out.println("nmProceso "+nmProceso);
                System.out.println("v_minimo "+v_minimo);
                System.out.println("cdAyuda "+cdAyuda);
                System.out.println("cdCurso "+cdCurso);
                System.out.println("*******************************");
                int update= jdbcTemplate.update(update_sql, rentaMin, nmProceso, v_minimo, cdAyuda, cdCurso);
                System.out.println("update "+update_sql);
                if (update == 1){
                     System.out.println("Success update");
                     result.put("count", update);
                     result.put("status", "success");
                }else {
                    result.put("count", update);
                    result.put("status", "failed");
                }
            }
          
            // Map<String, Object> updateResult = updateDesdeGuayTRentaTemp(nmProceso, cdAyuda, cdCurso, v_minimo, rentaMin);

            return result;
               
        }catch (Exception e) {
            e.printStackTrace();
            // GuayHFamilia guayHFamilia = new GuayHFamilia();
            // return guayHFamilia;
            result.put("count", 0);
            result.put("status", "failed");

            return result;
        }
 
    }



    @SuppressWarnings("deprecation")
    public Map<String, Object> findMaxHastaRenta(String itambas, String resolucion ,String dsresultado ,Long nmProceso, String cdAyuda , Integer cdCurso ,String cdTurno){
        Map<String, Object> result = new HashMap<>();

        GuayTRentaTemp temp=getfindMaxHasta( nmProceso,  cdAyuda,  cdCurso);
        Double tramo_max =temp.getDesde();
        Double v_maximo =temp.getHasta();
        System.out.println("+++++++++++++++++++++++++++");
        System.out.println(temp);
        System.out.println(temp.getCdAyuda());
        System.out.println(temp.getDesde());
        System.out.println(temp.getHasta());
        System.out.println("+++++++++++++++++++++++++++");

        try{
            String sql;
            

            if(itambas.equals("S") ){
                    if(resolucion.equals("P") ){

                            if(dsresultado.equals("X")){

                                sql="select max(f.renta) as RENTA  from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+"  and s.cdtpresult in ('A','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }else{
                            
                                sql="select max(f.renta) as RENTA from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+"  and s.cdtpresult = '"+dsresultado+"'  and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }

                    }else if(resolucion.equals("D")){

                            if(dsresultado.equals("X")){

                                sql = "select max(f.renta) as RENTA from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+"  and s.cdtpresult in ('B','N','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo ;
                            }else if(dsresultado.equals("T")){

                                sql = "select max(f.renta) as RENTA from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+"  and s.cdtpresult in ('B','N') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }else{

                                sql = "select max(f.renta) as RENTA   from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+"  and s.cdtpresult = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }
                    }else{

                            if(dsresultado.equals("X")){

                                sql = "select max(f.renta) as RENTA from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+"  and s.cdtpresult in ('B','N','E','R','A')  and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }else if(dsresultado.equals("T")){

                                sql = "select max(f.renta) as RENTA from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+"  and s.cdtpresult in ('B','N')  and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }else{

                                sql = "select max(f.renta) as RENTA  from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+"  and s.cdtpresult = '"+dsresultado+"'   and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }
                    }

            }else {
                    
                    if(resolucion.equals("P")){

                            if(dsresultado.equals("X")){

                                sql = "select max(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"'  and s.cdturno ='"+cdTurno+"'  and s.cdcurso = "+cdCurso+"  and s.cdtpresult in ('A','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo  ;
                            }else{

                                sql = "select max(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"'  and s.cdturno ='"+cdTurno+"'  and s.cdcurso = "+cdCurso+"  and s.cdtpresult = '"+dsresultado+"'  and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo ;
                            }

                    }else if(resolucion.equals("D")){

                            if(dsresultado.equals("X")){

                                sql = "select max(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"'  and s.cdturno ='"+cdTurno+"'   and s.cdcurso = "+cdCurso+"   and s.cdtpresult in ('B','N','E','R')   and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda  and f.cdcurso = s.cdcurso  and f.renta between "+tramo_max+" and "+v_maximo;
                            }else if(dsresultado.equals("T")){

                                sql = "select max(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"'  and s.cdturno ='"+cdTurno+"'  and s.cdcurso = "+cdCurso+"  and s.cdtpresult in ('B','N') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcursoand f.renta between "+tramo_max+" and "+v_maximo;
                            }else{

                                sql = "select max(f.renta) as RENTA  from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"'  and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+"  and s.cdtpresult = '"+dsresultado+"'   and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }
                    }else{

                            if(dsresultado.equals("X")){

                                sql = "select max(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"'  and s.cdturno ='"+cdTurno+"'  and s.cdcurso = "+cdCurso+"  and s.cdtpresult in ('B','N','E','R','A')  and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }else if(dsresultado.equals("T")){

                                sql = "select max(f.renta) as RENTA from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"'  and s.cdturno ='"+cdTurno+"'  and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N')  and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }else{

                                sql = "select max(f.renta) as RENTA  from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"'  and s.cdturno ='"+cdTurno+"'  and s.cdcurso = "+cdCurso+"  and s.cdtpresult = '"+dsresultado+"'   and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+tramo_max+" and "+v_maximo;
                            }
                    }

            }

            System.out.println("sql "+sql);
            GuayHFamilia familia= jdbcTemplate.queryForObject(sql, (rs, rowNum) -> {
                GuayHFamilia guayHFamilia = new GuayHFamilia();
                guayHFamilia.setRenta(rs.getDouble("RENTA"));
                return guayHFamilia;
            });

            if(familia != null){
                Double renta_min =familia.getRenta();
                System.out.println("**********************************");
                System.out.println("renta_min "+renta_min);
                System.out.println("nmProceso "+nmProceso);
                System.out.println("v_maximo "+v_maximo);
                System.out.println("cdAyuda "+cdAyuda);
                System.out.println("cdCurso "+cdCurso);
                System.out.println("**********************************");
                String update_sql = "UPDATE GUAY_T_RENTA_TEMP SET HASTA = ? WHERE NMPROCESO = ? AND HASTA = ? AND CDAYUDA =?  AND CDCURSO =?";
                int update = jdbcTemplate.update(update_sql, renta_min, nmProceso,v_maximo, cdAyuda ,cdCurso);

                if (update == 1) {
                    System.out.println("yes");
                    result.put("count", update);
                    result.put("status", "success");
                } else {
                    System.out.println("No");
                    result.put("count", update);
                    result.put("status", "failed");
                }
            }


            return result;
        
        }catch (Exception e) {
            e.printStackTrace();
            // GuayHFamilia guayHFamilia = new GuayHFamilia();
            // return guayHFamilia;
            result.put("count", 0);
            result.put("status", "failed");
            
            return result;
        }
 
    }
     


    @SuppressWarnings("deprecation")
    public Map<String, Object> func_calc_numsol(String itambas, String resolucion ,String dsresultado , String cdAyuda , Integer cdCurso ,String cdTurno, Double desde , Double hasta ,String itdesglose,Integer p_curso){

        Map<String, Object> result = new HashMap<>();
        String sql;
        // variable = (condition) ? expressionTrue :  expressionFalse;
        p_curso = (p_curso == null)?0:p_curso;
        dsresultado = (dsresultado == null)?"":dsresultado;

        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++");
        System.out.println("itambas "+itambas);
        System.out.println("resolucion "+resolucion);
        System.out.println("dsresultado "+dsresultado);
        System.out.println("cdAyuda "+cdAyuda);
        System.out.println("cdCurso "+cdCurso);
        System.out.println("cdTurno "+cdTurno);
        System.out.println("+++++++++++++++++++++++++++++++++++++++++++++++");
        try{
            
            if(itambas.equals("S")){
                    if(resolucion.equals("P") ){

                            if(dsresultado.equals("X")){

                                sql = "select count(0)  from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%'and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('A','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso;
                            
                            }else{
                            
                                sql = "select count(0) from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+" and s.cdtpresult = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+"  and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso;
                            
                            }
                    }else if(resolucion.equals("D")){

                            if(dsresultado.equals("X")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso;

                            }else if(dsresultado.equals("T")){

                                sql = "select count(0)  from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N')  and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso;

                            }else{

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = "+cdCurso+" and s.cdtpresult = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso;

                            }
                    }else{

                            if(dsresultado.equals("X")){

                                sql = "select count(0)  from guay_solicitud s,guay_h_familia f where s.cdayuda like 'FP%'and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N','E','R','A') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N'or nvl(s.nmcurso,0) = "+p_curso;

                            }else if(dsresultado.equals("T")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%'  and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N')   and f.cdfamilia = s.cdfamiliasol   and f.cdayuda = s.cdayuda   and f.cdcurso = s.cdcurso   and f.renta between "+desde+" and "+hasta+"   and '"+itdesglose+"' = 'N'    or nvl(s.nmcurso,0) = "+p_curso;

                            }else{

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%'and s.cdcurso = "+cdCurso+" and s.cdtpresult = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcursoand f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso;   

                            }
                    }
            }else {
                    if(resolucion.equals("P")){

                            if(dsresultado.equals("X")){

                                sql = "select count(0)  from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('A','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso;
                            
                            }else{

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso;
                            
                            }

                    }else if(resolucion.equals("D") ){

                            if(dsresultado.equals("X")){

                                sql = "select count(0)  from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso;

                            }else if(dsresultado.equals("T")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N')and f.cdfamilia = s.cdfamiliasol  and f.cdayuda = s.cdayuda  and f.cdcurso = s.cdcurso  and f.renta between "+desde+" and "+hasta+"  and '"+itdesglose+"' = 'N'   or nvl(s.nmcurso,0) = "+p_curso;

                            }else{

                                sql = "select count(0)   from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"'  and s.cdcurso = "+cdCurso+"  and s.cdtpresult = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso;

                            }
                    }else{

                            if(dsresultado.equals("X")){

                                sql = "select count(0)  from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"'  and s.cdcurso = "+cdCurso+"  and s.cdtpresult in ('B','N','E','R','A'  and f.cdfamilia = s.cdfamiliaso  and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta between "+desde+" and "+hasta+" and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso;

                            }else if(dsresultado.equals("T")){

                                sql = "select count(0)  from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = "+cdCurso+" and s.cdtpresult in ('B','N') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso  and f.renta between "+desde+" and "+hasta+"  and '"+itdesglose+"' = 'N'   or nvl(s.nmcurso,0) = "+p_curso;

                            }else{

                                sql = "select count(0)  from guay_solicitud s,  guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"'  and s.cdcurso = "+cdCurso+"  and s.cdtpresult = '"+dsresultado+"'  and f.cdfamilia = s.cdfamiliasol  and f.cdayuda = s.cdayuda  and f.cdcurso = s.cdcurso  and f.renta between "+desde+" and "+hasta+"  and ('"+itdesglose+"' = 'N'   or nvl(s.nmcurso,0) = "+p_curso;
                            
                            }
                    }

            }

            int count = jdbcTemplate.queryForObject(sql, Integer.class);

            // Create a map to return
            
            result.put("count", count);
            result.put("status", "succesful");
            return result;

        }catch (Exception e) {
            e.printStackTrace();
            result.put("count", 0);
            result.put("status", "failed");
            return result;
            
        }
 
    }




    @SuppressWarnings("deprecation")
    public Map<String, Object> func_calc_sin_renta(String itambas, String resolucion ,String dsresultado , String cdAyuda , Integer cdCurso ,String cdTurno,String itdesglose,String p_curso){

        Map<String, Object> result = new HashMap<>();
        String sql;
        try{
            
            if(itambas.equals("S")){
                    if(resolucion.equals("P") ){

                            if(dsresultado.equals("X")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_p in ('A','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";
                            
                            }else{
                            
                                sql = "select count(0)  from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_p = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";
                            
                            }
                    }else if(resolucion.equals("D")){

                            if(dsresultado.equals("X")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_d in ('B','N','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";

                            }else if(dsresultado.equals("T")){

                                sql = " select count(0) from guay_solicitud s,  guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_d in ('B','N') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";

                            }else{

                                sql = "select count(0) from guay_solicitud s,  guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_d = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda  and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso+")";

                            }
                    }else{

                            if(dsresultado.equals("X")){

                                sql = "select count(0)from guay_solicitud s,  guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = :"+cdCurso+" and s.cdtpresult in ('B','N','E','R','A') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";

                            }else if(dsresultado.equals("T")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = :"+cdCurso+" and s.cdtpresult in ('B','N') and f.cdfamilia = s.cdfamiliasol  and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";

                            }else{

                                sql = "select count(0)  from guay_solicitud s, guay_h_familia f where s.cdayuda like 'FP%' and s.cdcurso = :"+cdCurso+" and s.cdtpresult = '"+dsresultado+"'  and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";

                            }
                    }
            }else {
                    if(resolucion.equals("P")){

                            if(dsresultado.equals("X")){

                                sql = "select count(0) from guay_solicitud s,  guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_p in ('A','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso  and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";
                            
                            }else{

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_p = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";
                            
                            }

                    }else if(resolucion.equals("D") ){

                            if(dsresultado.equals("X")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_d in ('B','N','E','R') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";

                            }else if(dsresultado.equals("T")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_d in ('B','N') and f.cdfamilia = s.cdfamiliasol  and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";

                            }else{

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = :"+cdCurso+" and s.cdtpresult_d = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso+")";

                            }
                    }else{

                            if(dsresultado.equals("X")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f  where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = :"+cdCurso+" and s.cdtpresult in ('B','N','E','R','A') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso+")";

                            }else if(dsresultado.equals("T")){

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = :"+cdCurso+" and s.cdtpresult in ('B','N') and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda  and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N' or nvl(s.nmcurso,0) = "+p_curso+")";

                            }else{

                                sql = "select count(0) from guay_solicitud s, guay_h_familia f where s.cdayuda = '"+cdAyuda+"' and s.cdturno ='"+cdTurno+"' and s.cdcurso = :"+cdCurso+" and s.cdtpresult = '"+dsresultado+"' and f.cdfamilia = s.cdfamiliasol and f.cdayuda = s.cdayuda and f.cdcurso = s.cdcurso and f.renta is null and '"+itdesglose+"' = 'N'  or nvl(s.nmcurso,0) = "+p_curso+")";
                            
                            }
                    }

            }


            int count = jdbcTemplate.queryForObject(sql, Integer.class);

            // Create a map to return
            
            result.put("count", count);
            result.put("status", "succesful");
            return result;

        }catch (Exception e) {
            e.printStackTrace();
            result.put("count", 0);
            result.put("status", "failed");
            return result;
            
        }
 
    }
    public Map<String, String> deleteGuayTRentaTemp(Long nmProceso) {
        
        try {
            String sql = "DELETE FROM GUAY_T_RENTA_TEMP WHERE NMPROCESO = ?";
            int delete = jdbcTemplate.update(sql, nmProceso);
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

    @SuppressWarnings("deprecation")
    public List<Map<String, Object>> getAllGuayTRentaTemp() {
        List<Map<String, Object>> resultList = new ArrayList<>();
        List<GuayTRentaTemp> guayTRentaTempList = guayTRentaTempRepository.findAll();
        String range;
        String dsCurso;
        String sql;
        Long porcentaje;
        Long acumulado;
        int count =0 ;
        Long pcentacum = (long) 0;
        for (GuayTRentaTemp guayTRentaTemp : guayTRentaTempList) {
            Integer cdCurso = guayTRentaTemp.getCdCurso();
            String cdAyuda = guayTRentaTemp.getCdAyuda();
            Double desde = guayTRentaTemp.getDesde();
            Double hasta = guayTRentaTemp.getHasta();
            Integer numcurso = guayTRentaTemp.getNmCurso();
            Long numsol = guayTRentaTemp.getNumSol();
            String itambas = guayTRentaTemp.getItAmbas()== null ? "N" : guayTRentaTemp.getItAmbas();
           
            range = "De "+ desde +" a "+ hasta +" euros"  ;

            if(numcurso == null){
                dsCurso="SIN CURSO";
            }else if(numcurso == 1){
                dsCurso ="PRIMER CURSO";
            }else{
                dsCurso= "SEGUNDO CURSO";
            }

            if(itambas.equals("S")){
                sql = "	select * from GUAY_SOLICITUD WHERE CDAYUDA like 'FP%' AND CDCURSO = ?";
                // count = jdbcTemplate.queryForObject(sql,  new Object[]{cdCurso},Integer.class);
                count = jdbcTemplate.query(sql, new Object[]{cdCurso}, (ResultSet rs) -> {
                    int rowCount = 0;
                    if(rs.next()) {
                        rowCount++;
                    }
                    return rowCount; 
                });
               
            }else{

                sql = "	SELECT * FROM GUAY_SOLICITUD WHERE CDAYUDA = ? AND CDCURSO = ?";
                // count = jdbcTemplate.queryForObject(sql, new Object[]{cdAyuda, cdCurso}, Integer.class);
                count = jdbcTemplate.query(sql, new Object[]{cdAyuda, cdCurso}, (ResultSet rs) -> {
                    int rowCount = 0;
                    if(rs.next()) {
                        rowCount++;
                    }
                    return rowCount; 
                });
            }
            

            if (count != 0 ){
                porcentaje= (numsol / count) * 100 ;
            }else{
                porcentaje = (long) 0 ;
            } 

            acumulado =pcentacum + porcentaje;
            pcentacum = pcentacum + porcentaje;

            Map<String, Object> map = new HashMap<>();
            map.put("nmProceso", guayTRentaTemp.getNmProceso());
            map.put("range", range);
            map.put("dsCurso", dsCurso);
            map.put("numsol", numsol);
            map.put("porcentaje", porcentaje);
            map.put("acumulado", acumulado);


            resultList.add(map);
            
        }
        System.out.println("resultList "+resultList);


        return resultList;
    }





    // **********************************************************************************
    // **********************************************************************************
    // **********************************************************************************



    @SuppressWarnings("deprecation")
    public Map<String, Object> CF_TITU2Formula(String cdAyuda ,String itambas){
        String v_ayuda;

        Map<String, Object> ayudaMap = new HashMap<>();
        try{
            if(cdAyuda.equals("FB") && itambas.equals("S") ){
                v_ayuda = "BECAS DE FP GRADO SUPERIOR AMBAS CONVOCATORIAS";

            }else{
            String sql= "SELECT a.DSAYUDA as DSAYUDA from GUAY_TPAYUDA a where a.CDAYUDA = ?";
                GuayAyuda ayuda= jdbcTemplate.queryForObject(sql, new Object[]{cdAyuda}, (ResultSet rs, int rowNum) -> {
                    GuayAyuda guayAyuda = new GuayAyuda();
                    guayAyuda.setDsAyuda(rs.getString("DSAYUDA"));
                    return guayAyuda;
                });

                v_ayuda=ayuda.getDsAyuda();
            }
            ayudaMap.put("v_ayuda" , v_ayuda);
            
            return ayudaMap;
        } catch (Exception e) {
            ayudaMap.put("v_ayuda" , null);
            return ayudaMap; 
        }
    }

    @SuppressWarnings("deprecation")
    public Map<String, Object> findOrdenDetails(String cdAyuda, String cdCurso) {

        Map<String, Object> ayudaMap = new HashMap<>();
        String sql = """
            SELECT '(Orden '||NMORDEN||'/'||TO_CHAR(FCORDEN,'YYYY')||', de '||
                   TO_CHAR(FCORDEN,'DD "de" FMmonth')||', de la '||
                   REPLACE(REPLACE(INITCAP(uted_pack_utiles.func_consejeria_vigente('09', SYSDATE, 'N')),'De ','de '),'Y ','y ')||')' 
            FROM GUAY_CONVOCATORIA 
            WHERE CDAYUDA = ? AND CDCURSO = TO_NUMBER(?)
        """;

        try {
            String value= jdbcTemplate.queryForObject(sql, new Object[]{cdAyuda, cdCurso}, String.class);
            ayudaMap.put("value" , value);

            return ayudaMap;
        } catch (Exception e) {
            ayudaMap.put("value" , null);
            return ayudaMap; 
        }
    }
    
    @SuppressWarnings("deprecation")
    public Map<String, Object> CF_CURSO_ACADEMICOFormula(String cdCurso) {

        Map<String, Object> ayudaMap = new HashMap<>();
        String sql = """
            	SELECT 'CURSO - '||c.dscurso
		        FROM guay_curso c
		        WHERE c.cdcurso = ?
        """;

        try {
            String curso= jdbcTemplate.queryForObject(sql, new Object[]{cdCurso}, String.class);
            ayudaMap.put("curso" , curso);

            return ayudaMap;
        } catch (Exception e) {
            ayudaMap.put("curso" , null);
            return ayudaMap; 
        }
    }



   
}