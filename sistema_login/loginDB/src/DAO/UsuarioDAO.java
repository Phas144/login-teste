package DAO;

import java.sql.PreparedStatement;

import conexao.Conexao;
import java.sql.ResultSet;
import java.sql.SQLException;
import usuario.User;

public class UsuarioDAO {
    
    public void CadastrarUsuario(User user){
        String sql = "insert into usuario(username, senha) values (?, ?)";

        PreparedStatement ps = null;
        try{
        ps = Conexao.getconexao().prepareStatement(sql);
        ps.setString(1, user.getusername());
        ps.setString(2, user.getSenha());

        ps.execute();
        ps.close();

        }catch (SQLException e) {

            e.printStackTrace();
        }

    }


    public boolean ValidarUsuario(String username, String senha){
        String sql = "select * from usuario where username = ? and senha = ?";

        PreparedStatement ps = null;
        try{
        ps = Conexao.getconexao().prepareStatement(sql);
        ps.setString(1, username);
        ps.setString(2, senha);

        ResultSet rs = ps.executeQuery();

        if (rs.next()){
            return true;
        }else{
            return false;
        }

        }catch (SQLException e) {

            e.printStackTrace();
            return false;
        }

    }
}
