/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.data;

import java.sql.Connection;  //Conexion a BD
import java.sql.PreparedStatement; //Prepara la sentencia de sql, y ejecuta
import java.sql.ResultSet; //Guarda el resultado de la consulta
import java.sql.SQLException; //Captura las excepciones de tipo sql
import java.util.ArrayList; //Permite crear una lista con los datos de la consulta
import java.util.List; //Tipo de dato para la lista
import com.model.Personal; //Clase personal
import java.sql.Date;
//import java.util.Set;


/**
 *
 * @author MSI
 */
public class PersonalDAO {
    Conexion miConexion = new Conexion();
    
    public List<Personal> consulta(){
        List<Personal> lista = new ArrayList<>();
        String sql = "select * from personal ORDER BY idPersona;";
        
        try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()){
                Personal persona = new Personal();
                
                persona.setIdPersona(rs.getInt("idPersona"));
                persona.setNombre(rs.getString("nombre"));
                persona.setApellido(rs.getString("apellido"));
                persona.setCorreo(rs.getString("correo"));
                persona.setFecha(rs.getString("f_nac"));
                persona.setSexo(rs.getString("sexo"));
                
                lista.add(persona);
            }
            
            //miConexion.cerrarConexion();
            
        }catch(SQLException ex){
            System.out.println("Excepción: " + ex.toString());
        }       
       return lista; 
    }

public void guardar(Personal persona){
      
      String sql = "insert into personal(nombre, apellido, correo, f_nac, sexo)" +
                    "values(?,?,?,?,?);"; 
      
      try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getApellido());
            ps.setString(3, persona.getCorreo());
            ps.setDate(4, Date.valueOf(persona.getFecha()));
            ps.setString(5,persona.getSexo());
            
            ps.executeUpdate();
 
      }catch(SQLException ex){
          System.out.println("Exception: " + ex.toString());
      }
  }

public void eliminar(int id){
    
    String sql = "delete from personal where idPersona = ?";
    try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            
            ps.executeUpdate();
        
    }catch(SQLException ex){
          System.out.println("Exception: " + ex.toString());
    } 
}

public void actualizar(Personal persona){
    
    String sql = "update personal set nombre = ?, "
                + "apellido = ?,  correo = ?,  f_nac= ?, "
                + "sexo = ? where idPersona = ?;";
    
    try{
            Connection con = miConexion.conectar();
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, persona.getNombre());
            ps.setString(2, persona.getApellido());
            ps.setString(3, persona.getCorreo());
            ps.setDate(4, Date.valueOf(persona.getFecha()));
            ps.setString(5,persona.getSexo());
            ps.setInt(6, persona.getIdPersona());
            
            ps.executeUpdate();
 
      }catch(SQLException ex){
          System.out.println("Exception: " + ex.toString());
      }
 
}

    
}//FIN CLASE PERSONALDAO
