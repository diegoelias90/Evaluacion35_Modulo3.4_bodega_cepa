/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sv.org.arrupe.www.bodega_cepa.model;

import java.sql.SQLException;
import javax.naming.Context;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;
/**
 *
 * @author djelo
 */
public class Connection {
    
    protected DataSource dts;
    protected java.sql.Connection con;
    
    public Connection(){
        try {
            Context ctx = new InitialContext();
            dts = (DataSource) ctx.lookup("jdbc/bodega_cepa");
        } catch (NamingException e){
            e.printStackTrace();
        }
    }
    
    protected void connect() throws SQLException{
        if(dts == null){
            throw new SQLException("Can't get data source");
        }
        try {
            con = dts.getConnection();
            if(con == null) {
                throw new SQLException("Can't get database connection");
            }
        } catch (SQLException e ){
            e.printStackTrace();
            throw e;
        }
    }
    
    protected void close() throws SQLException{
        if(con != null && !con.isClosed()){
            con.close();
        }
    }
}
