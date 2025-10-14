import DAO.UsuarioDAO;
import java.util.Scanner;
import usuario.User;

public class App {
    public static void main(String[] args) throws Exception {

        Scanner ler = new Scanner(System.in);
        
        while (true) {
            System.out.println("1. entrar");
            System.out.println("2. cadastrar");

            String key = ler.nextLine().toLowerCase();
            User user1 = new User();


            switch (key) {
                case "1":

                System.out.println("usuário: ");
                String username = ler.nextLine();

                System.out.println("senha: ");
                String senha = ler.nextLine();
                
                if (new UsuarioDAO().ValidarUsuario(username, senha)) {

                    System.out.println("Login bem-sucedido!");
                    
                }else{

                    System.out.println("Usuário ou senha incorretos. Tente novamente");

                }

                    break;

                case "2":
                
                System.out.println("usuário: ");
                user1.setusername(ler.nextLine());

                System.out.println("senha: ");
                user1.setSenha(ler.nextLine());
                
                new UsuarioDAO().CadastrarUsuario(user1);

                    break;

            }
            
        }
        
    }
}
