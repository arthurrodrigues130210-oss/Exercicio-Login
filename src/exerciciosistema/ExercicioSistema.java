package exerciciosistema;

import javax.swing.JOptionPane;

public class ExercicioSistema {

    public static void main(String[] args) {

        String loginCorreto = "Arthur";
        String senhaCorreta = "1234";
        int tentativas = 3;

        while (tentativas > 0) {

            String login = JOptionPane.showInputDialog(null, "Digite o login: ");

            String senha = JOptionPane.showInputDialog(null, "Digite a senha: ");

            if (login.equals(loginCorreto) && senha.equals(senhaCorreta)) {
                JOptionPane.showMessageDialog(null, "Login realizado com sucesso! "); 
                tentativas =- 5;
            }else{
                JOptionPane.showMessageDialog(null, "Login ou senha inválida!");  
            }
        }

    }

}
