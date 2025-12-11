package forum_axios.controle.seguranca;

import org.mindrot.jbcrypt.BCrypt;

public class criptografia {

    // Gera o hash da senha
    public static String gerarHash(String senha) {
        // O número 12 é o "custo" (quanto maior, mais seguro, mas mais lento)
        return BCrypt.hashpw(senha, BCrypt.gensalt(12));
    }

    // Verifica se a senha informada confere com o hash armazenado
    public static boolean verificarSenha(String senha, String hash) {
        return BCrypt.checkpw(senha, hash);
    }
}
