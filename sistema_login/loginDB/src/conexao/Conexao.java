package conexao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
    private static final String url = "jdbc:mysql://nozomi.proxy.rlwy.net:11272/railway";
    private static final String user = "root";
    private static final String password = "hzYupDFgGQmKEmphULjVibEpcNuIaftG";

    private static Connection conn;

    public static Connection getconexao(){
    
        try {
            if (conn == null){
                
                    conn = DriverManager.getConnection(url, user, password);
                    return conn;
                }else{
                    return conn;
                }
        } catch (Exception e) {

            e.printStackTrace();

            return null;
        }
        
        
    }
}